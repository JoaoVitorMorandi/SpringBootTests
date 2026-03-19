package com.joaovitor.codechallenge.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.joaovitor.codechallenge.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
