package br.com.velsis.tech_challenge.mappers;

import br.com.velsis.tech_challenge.controllers.dtos.UserRequestDTO;
import br.com.velsis.tech_challenge.controllers.dtos.UserResponseDTO;
import br.com.velsis.tech_challenge.domain.UserDomain;
import br.com.velsis.tech_challenge.entities.UserEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class MapperUser {

    public static UserDomain toDomain(UserRequestDTO userRequestDTO) {
        return new UserDomain(
                null,
                userRequestDTO.name(),
                userRequestDTO.birthDate(),
                userRequestDTO.document(),
                userRequestDTO.addressLine(),
                userRequestDTO.addressNumber(),
                userRequestDTO.city(),
                userRequestDTO.state(),
                userRequestDTO.zipCode(),
                null,
                null
        );
    }

    public  static UserEntity toEntity(UserDomain userDomain) {
        return new UserEntity(
                userDomain.getId() != null ? userDomain.getId() : null,
                userDomain.getName(),
                userDomain.getBirthDate(),
                userDomain.getDocument(),
                userDomain.getAddressLine(),
                userDomain.getAddressNumber(),
                userDomain.getCity(),
                userDomain.getState(),
                userDomain.getZipCode(),
                userDomain.getCreatedAt(),
                userDomain.getUpdatedAt()
        );
    }

    public static UserResponseDTO fromUserResponseDTO(UserEntity userEntity) {
        return new UserResponseDTO(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getBirthDate(),
                userEntity.getDocument(),
                userEntity.getAddressLine(),
                userEntity.getAddressNumber(),
                userEntity.getCity(),
                userEntity.getState(),
                userEntity.getZipCode(),
                userEntity.getCreatedAt(),
                userEntity.getUpdatedAt()
        );
    }

    public static UserDomain fromEntityToDomain(UserEntity userEntity) {
        return new UserDomain(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getBirthDate(),
                userEntity.getDocument(),
                userEntity.getAddressLine(),
                userEntity.getAddressNumber(),
                userEntity.getCity(),
                userEntity.getState(),
                userEntity.getZipCode(),
                userEntity.getCreatedAt(),
                userEntity.getUpdatedAt()
        );
    }
}
