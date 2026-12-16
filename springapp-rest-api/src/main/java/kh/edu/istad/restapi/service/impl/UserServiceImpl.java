package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.UserAddDto;
import kh.edu.istad.restapi.dto.UserDto;
import kh.edu.istad.restapi.dto.UserUpdateDto;
import kh.edu.istad.restapi.exception.handler.GlobalExceptionHandler;
import kh.edu.istad.restapi.mapper.UserMapper;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

// User Service Implementation
@Service // refer to business logic and transaction
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto updateById(UUID id, UserUpdateDto userUpdateDto) {
        User user = userRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
        user.setFullName(userUpdateDto.fullName());
        userRepository.save(user);
        return userMapper.userToUserDto(user);
    }

    @Override
    public void deleteById(UUID id) {
        if (!userRepository.existsById(id)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserDto addNew(UserAddDto userAddDto) {
        // validate if username existed
        if (userRepository.existsByUsername(userAddDto.username())){
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists"
            );
        }
        User user = userMapper.userAddDtoUser((userAddDto));
        user.setId(UUID.randomUUID());
        User saveUser = userRepository.save(user);
        return new UserDto(saveUser.getId(), saveUser.getFullName());
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::userToUserDto)
                .toList();
    }

    @Override
    public UserDto getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::userToUserDto)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
    }
}