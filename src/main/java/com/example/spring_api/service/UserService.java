package com.example.spring_api.service;

import com.example.spring_api.dto.UserDTO;
import com.example.spring_api.entity.UserEntity;
import com.example.spring_api.exception.EmailAlreadyExists;
import com.example.spring_api.exception.UserNotFoundException;
import com.example.spring_api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<UserEntity> getAllUsers(){
        return userRepository.findAll();
    }

    public UserEntity getUserById(Long id){
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
    }

    public UserEntity createUser(UserDTO userDto){
        if(userRepository.existsByEmail(userDto.email())){
            throw new EmailAlreadyExists();
        }
        UserEntity user = new UserEntity(
                userDto.nome(),
                userDto.email(),
                userDto.idade()
        );

        return userRepository.save(user);
    }

    public UserEntity updateUser(Long id, UserDTO userDto){
        UserEntity existingUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));

        if (userDto.nome() != null) {
            existingUser.setNome(userDto.nome());
        }
        if (userDto.email() != null) {
            existingUser.setEmail(userDto.email());
        }
        if (userDto.idade() != null) {
            existingUser.setIdade(userDto.idade());
        }

        return userRepository.save(existingUser);
    }

    public void deleteUser(Long id){
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }
}
