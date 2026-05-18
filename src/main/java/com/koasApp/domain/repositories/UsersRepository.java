package com.koasApp.domain.repositories;

import com.koasApp.domain.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsersRepository extends
        JpaRepository<Users, Long> {
}
