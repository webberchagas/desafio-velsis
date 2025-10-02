package br.com.velsis.tech_challenge.services;

import br.com.velsis.tech_challenge.controllers.dtos.UserResponseDTO;
import br.com.velsis.tech_challenge.domain.UserDomain;
import br.com.velsis.tech_challenge.entities.UserEntity;
import br.com.velsis.tech_challenge.exception.AlreadyRegisteredException;
import br.com.velsis.tech_challenge.exception.NotFoundException;
import br.com.velsis.tech_challenge.mappers.MapperUser;
import br.com.velsis.tech_challenge.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class UpdateUserService {

    private final UserRepository userRepository;

    public UpdateUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponseDTO update(String id, UserDomain userDomain) {
        // Busca o usuário existente no banco de dados
        UserEntity userEntity = findUserEntity(id);

        // Valida se o número dos documentos são diferentes e se o novo documento já está cadastrado
        validateUserDocumentNumberIsNotAlreadyRegistered(userDomain,userEntity);

        UserDomain userNewDomain = MapperUser.fromEntityToDomain(userEntity);
        userNewDomain.updateUserSave(userDomain);
        UserEntity updatedUser = userRepository.save(MapperUser.toEntity(userNewDomain));
        return MapperUser.fromUserResponseDTO(updatedUser);
    }

    public UserResponseDTO findUserById(String id) {
        UserEntity userEntity = findUserEntity(id);
        return MapperUser.fromUserResponseDTO(userEntity);
    }

    private UserEntity findUserEntity(String id) {
        return userRepository.findById(Long.valueOf(id))
                .orElseThrow(() -> new NotFoundException("User not found with ID: " + id));
    }

    private void validateUserDocumentNumberIsNotAlreadyRegistered(UserDomain userDomain, UserEntity userEntity) {
        if (!userDomain.getDocument().equals(userEntity.getDocument())) {
            userRepository.findByDocument(userDomain.getDocument())
                    .ifPresent(existingUser -> {
                        throw new AlreadyRegisteredException("Document already registered: " + userDomain.getDocument());
                    });
        }
    }
}
