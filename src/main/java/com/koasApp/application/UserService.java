package com.koasApp.application;

import com.koasApp.domain.model.Users;
import com.koasApp.domain.repositories.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UsersRepository usersRepository;

    public UserService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public Users save(Users users) {
        return usersRepository.save(users);
    }

    public Optional<Users> findById(Long id) {
        return usersRepository.findById(id);
    }

    public List<Users> findAll() {
        return usersRepository.findAll();
    }

    public Users update(Users user, Long id) {
        Optional<Users> usersOptional = usersRepository.findById(id);
        if( usersOptional.isEmpty() ) {
            return null;
        }
        usersOptional.get().setName(user.getName());
        usersOptional.get().setEmail(user.getEmail());
        usersOptional.get().setPassword(user.getPassword());
        usersOptional.get().setTelephone(user.getTelephone());

        return usersRepository.save(usersOptional.get());
    }

    public Boolean delete(Long id) {
        Optional<Users> usersOptional = usersRepository.findById(id);
        if( usersOptional.isEmpty() ) {
            return false;
        }
        usersRepository.delete(usersOptional.get());
        return true;
    }

}
