package br.com.velsis.tech_challenge.controllers;

import br.com.velsis.tech_challenge.controllers.dtos.UserRequestDTO;
import br.com.velsis.tech_challenge.controllers.dtos.UserResponseDTO;
import br.com.velsis.tech_challenge.domain.UserDomain;
import br.com.velsis.tech_challenge.mappers.MapperUser;
import br.com.velsis.tech_challenge.services.CreateUserService;
import br.com.velsis.tech_challenge.services.ReadUserService;
import br.com.velsis.tech_challenge.services.UpdateUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {

    private final CreateUserService createUserService;
    private final ReadUserService readUserService;
    private final UpdateUserService updateUserService;

    @Override
    public UserResponseDTO createUser(UserRequestDTO user) {
        UserDomain userDomain = MapperUser.toDomain(user);
        UserResponseDTO createdUser = createUserService.create(userDomain);
        return createdUser;
    }

    @Override
    public Page<UserResponseDTO> getAllUsers(Integer page, Integer size, String sort) {
        return readUserService.findAllUsers(page, size, sort);
    }

    @Override
    public UserResponseDTO updateUser(String id, UserRequestDTO user) {
        UserDomain userDomain = MapperUser.toDomain(user);
        UserResponseDTO updatedUser = updateUserService.update(id,userDomain);
        return updatedUser;
    }
}
