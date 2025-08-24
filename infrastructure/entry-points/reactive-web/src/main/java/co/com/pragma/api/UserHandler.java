package co.com.pragma.api;

import co.com.pragma.api.dtos.UserRequestDTO;
import co.com.pragma.api.dtos.UserResponseDTO;
import co.com.pragma.model.user.User;
import co.com.pragma.usecase.user.RegisterUserInputPort;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class UserHandler {

private final RegisterUserInputPort registerUser;
private final Validator validator;

    //TODO: Aca se debe validar que el objeto no sea null y que tenga en cuenta las validaciones del dto.
    public Mono<ServerResponse> registerUser(ServerRequest request) {
        return request.bodyToMono(UserRequestDTO.class)
                .map(this::toDomain)
                .flatMap(registerUser::saveUser)
                .map(this::toResponse)
                .flatMap(dto -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(dto))
                .onErrorResume(e -> ServerResponse.badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(Map.of("error", e.getMessage())));
    }

    //TODO: Esto se debe pasar a un mapper para no hacerlo aca y que sea reutilizable.

    private User toDomain(UserRequestDTO dto) {
        return User.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .bornDate(dto.getBornDate())
                .address(dto.getAddress())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .baseSalary(dto.getBaseSalary())
                .build();
    }

    private UserResponseDTO toResponse(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .build();
    }
}
