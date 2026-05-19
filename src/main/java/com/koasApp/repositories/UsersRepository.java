package com.koasApp.repositories;

import com.koasApp.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends
        JpaRepository<Users, Long> {
}
