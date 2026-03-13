package io.github.vslucas.quarkussocial.service;

import io.github.vslucas.quarkussocial.domain.model.User;
import io.github.vslucas.quarkussocial.rest.dto.user.CreateUserRequest;
import io.github.vslucas.quarkussocial.rest.dto.user.UserResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class UserService {

    @Transactional
    public UserResponse createUser(CreateUserRequest createUserRequest) {
        User user = new User();

        user.setName(createUserRequest.getName());
        user.setAge(createUserRequest.getAge());

        user.persist();

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .age(user.getAge())
                .build();
    }

    public List<UserResponse> findAllUsers() {
        return User.<User>listAll()
                .stream()
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .name(user.getName())
                        .age(user.getAge())
                        .build())
                .toList();
    }
}
