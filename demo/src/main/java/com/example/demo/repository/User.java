package com.example.demo.repository;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id генерируется базой
    private Long id;

    @Column(nullable = false) // имя обязательно
    private String name;

    @Column(nullable = false, unique = true) // email обязательно и уникально
    private String email;

    @Column(nullable = false)
    private LocalDate birth;

    private Integer age;

    // Дефолтный конструктор для Hibernate
    public User() { }

    // Конструктор для создания новых пользователей (без id)
    public User(String name, String email, LocalDate birth) {
        this.name = name;
        this.email = email;
        this.birth = birth;
        this.age = calculateAge(birth);
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirth() {
        return birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
        this.age = calculateAge(birth);
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    // Метод для автоматического вычисления возраста
    private Integer calculateAge(LocalDate birth) {
        if (birth == null) return null;
        return java.time.Period.between(birth, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", birth=" + birth +
                ", age=" + age +
                '}';
    }
}
