package br.com.velsis.tech_challenge.services;

import br.com.velsis.tech_challenge.controllers.dtos.UserRequestDTO;
import br.com.velsis.tech_challenge.controllers.dtos.UserResponseDTO;
import br.com.velsis.tech_challenge.domain.UserDomain;
import br.com.velsis.tech_challenge.entities.UserEntity;
import br.com.velsis.tech_challenge.exception.AlreadyRegisteredException;
import br.com.velsis.tech_challenge.mappers.MapperUser;
import br.com.velsis.tech_challenge.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CreateUserService {

    private final UserRepository userRepository;

    public CreateUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponseDTO create(UserDomain user) {
        // Valida se o documento já está cadastrado
        validateUserDocumentNumberIsNotAlreadyRegistered(user);

        // Define as datas de criação e atualização
        user.createUserSave();

        // Salva o usuário no banco de dados e fecha a conexão
        UserEntity savedUser = userRepository.saveAndFlush(MapperUser.toEntity(user));
        return MapperUser.fromUserResponseDTO(savedUser);
    }

    private void validateUserDocumentNumberIsNotAlreadyRegistered(UserDomain user) {
        if (user.getDocument() != null){
            userRepository.findByDocument(user.getDocument())
                    .ifPresent(existingUser -> {
                throw new AlreadyRegisteredException("Document already registered: " + user.getDocument());
            });
        }
    }

}
