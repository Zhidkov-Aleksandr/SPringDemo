package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.Optional;

@Repository // в новых версиях спринга можно без этой аннотации
public interface UserRepository extends JpaRepository<User, Long> {

@Query(value = "select * from users where email = :email", nativeQuery = true)
Optional <User> findByEmail(@Param(value = "email") String email);




}
