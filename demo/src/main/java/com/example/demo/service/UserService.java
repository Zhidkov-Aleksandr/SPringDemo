package com.example.demo.service;

import com.example.demo.repository.User;
import com.example.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.beans.Transient;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    // Внедрение зависимости через конструктор
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Получение всех пользователей
    public List<User> findAll() {
        return userRepository.findAll();
    }

    // Создание нового пользователя
    public User create(User user) {
        // Игнорируем id, если клиент прислал его в JSON
        user.setId(null);

        // Проверка уникальности email
        userRepository.findByEmail(user.getEmail())
                .ifPresent(existing -> {
                    throw new IllegalArgumentException("Email already exists");
                });

        // Проверка корректности даты рождения
        if (user.getBirth() == null || user.getBirth().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid birth date");
        }

        // Автоматический расчет возраста
        user.setAge(Period.between(user.getBirth(), LocalDate.now()).getYears());

        // Сохранение пользователя
        return userRepository.save(user);
    }

    public void delete(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            throw new IllegalStateException("User not found");
        }
        userRepository.deleteById(id);
    }

    @Transactional
    public void update(Long id, String email, String name) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isEmpty()) {
            throw new IllegalStateException("User not found");
        }
        User user = optionalUser.get();
        if (email != null && !email.equals(user.getEmail())) {
            Optional<User> foundByEmail = userRepository.findByEmail(email);
            if (foundByEmail.isPresent()) {
                throw new IllegalStateException("Email already exists");
            }
            user.setEmail(email);
        }
        if (name != null && !name.equals(user.getName())) {
            user.setName(name);

        }

            userRepository.save(user);


    }
}
