package io.github.vslucas.quarkussocial.rest.dto.user;

import lombok.*;

@Getter
@Setter
@Builder
public class UserResponse {
    private Long id;
    private String name;
    private Integer age;
}
