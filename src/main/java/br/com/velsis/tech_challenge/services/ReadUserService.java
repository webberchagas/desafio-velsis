package br.com.velsis.tech_challenge.services;

import br.com.velsis.tech_challenge.controllers.dtos.UserResponseDTO;
import br.com.velsis.tech_challenge.entities.UserEntity;
import br.com.velsis.tech_challenge.mappers.MapperUser;
import br.com.velsis.tech_challenge.repositories.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ReadUserService {

    private final UserRepository userRepository;

    public ReadUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Page<UserResponseDTO> findAllUsers(final Integer page, final Integer size, final String sort) {
        Pageable pageable = buildPageable(page, size, sort);
        return userRepository.findAll(pageable).map(MapperUser::fromUserResponseDTO);
    }

    private Pageable buildPageable(int page, int size, String sort) {
        if (sort == null || sort.isEmpty()) {
            return PageRequest.of(page, size);
        }
        String[] sortParts = sort.split(",");
        String property = sortParts[0].trim();
        Sort.Direction direction = (sortParts.length > 1 && sortParts[1].trim().equalsIgnoreCase("desc"))
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        return PageRequest.of(page, size, Sort.by(new Sort.Order(direction, property)));
    }
}
