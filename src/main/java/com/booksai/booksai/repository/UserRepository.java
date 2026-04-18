package com.booksai.booksai.repository;

import com.booksai.booksai.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository <User,Long> {
}
