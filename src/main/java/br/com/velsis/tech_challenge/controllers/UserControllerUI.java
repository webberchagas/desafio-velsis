package br.com.velsis.tech_challenge.controllers;

import br.com.velsis.tech_challenge.controllers.dtos.UserRequestDTO;
import br.com.velsis.tech_challenge.controllers.dtos.UserResponseDTO;
import br.com.velsis.tech_challenge.domain.UserDomain;
import br.com.velsis.tech_challenge.entities.UserEntity;
import br.com.velsis.tech_challenge.mappers.MapperUser;
import br.com.velsis.tech_challenge.services.CreateUserService;
import br.com.velsis.tech_challenge.services.ReadUserService;
import br.com.velsis.tech_challenge.services.UpdateUserService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/users/ui")
public class UserControllerUI {

    private final CreateUserService createUserService;
    private final ReadUserService readUserService;
    private final UpdateUserService updateUserService;

    public UserControllerUI(CreateUserService createUserService, ReadUserService readUserService, UpdateUserService updateUserService) {
        this.createUserService = createUserService;
        this.readUserService = readUserService;
        this.updateUserService = updateUserService;
    }

    @GetMapping("/register")
    public String showUserForm(Model model) {
        model.addAttribute("user", new UserEntity());
        return "userForm";
    }

    @PostMapping
    public String createUser(@ModelAttribute UserRequestDTO user, RedirectAttributes redirectAttributes) {
        UserDomain userDomain = MapperUser.toDomain(user);
        UserResponseDTO createdUser = createUserService.create(userDomain);
        redirectAttributes.addFlashAttribute("mensagem", "Ninja cadastrado com sucesso!");
        return "redirect:/users/ui";
    }

    @GetMapping
    public String getAllUsers(
            @RequestParam(defaultValue = "0") @Min(0) Integer page,
            @RequestParam(defaultValue = "10") @Min(1) Integer size,
            @RequestParam(defaultValue = "name,asc") String sort, Model model
    ) {
        Page<UserResponseDTO> allUsers = readUserService.findAllUsers(page, size, sort);
        List<UserResponseDTO> users = allUsers.getContent();
        model.addAttribute("users", users);
        return "listUsers";
    }

    @GetMapping("/listar/{id}")
    public String updateUser(@PathVariable String id, @ModelAttribute("user") UserEntity user, Model model) {
        UserResponseDTO findUser = updateUserService.findUserById(id);
        if (findUser != null) {
            model.addAttribute("user", findUser);
            //UserDomain userDomain = MapperUser.toDomain(user);
            //UserResponseDTO updatedUser = updateUserService.update(id,userDomain);
            return "userUpdateForm";
        } else {
            return "listUsers";
        }
    }
}
