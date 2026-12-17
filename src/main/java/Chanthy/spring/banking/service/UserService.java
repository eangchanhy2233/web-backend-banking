package Chanthy.spring.banking.service;

import Chanthy.spring.banking.dto.UserRequest;
import Chanthy.spring.banking.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest userRequest);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

    UserResponse updateUser(Long id, UserRequest userRequest);

    void deleteUser(Long id);
}