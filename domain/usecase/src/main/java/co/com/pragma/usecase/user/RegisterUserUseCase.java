package co.com.pragma.usecase.user;

import co.com.pragma.model.user.User;
import co.com.pragma.model.user.gateways.UserOutputPort;
import co.com.pragma.usecase.exception.InvalidUserDataException;
import reactor.core.publisher.Mono;

public class RegisterUserUseCase implements RegisterUserInputPort {
    private static final Long MAX_BASE_SALARY = 15000000L;
    private static final Long MIN_BASE_SALARY = 0L;

    private final UserOutputPort userOutputPort;

    public RegisterUserUseCase(UserOutputPort userOutputPort) {
        this.userOutputPort = userOutputPort;
    }

    public Mono <User> saveUser(User user) {
        Mono<User> error = validateUserSalary(user);
        if (error != null) return error;

        return userOutputPort.existByEmail(user.getEmail())
                .flatMap(exist -> {
                    if(exist) {
                        return Mono.error(new InvalidUserDataException("The email is already in use"));
                    } else {
                        return userOutputPort.saveUser(user);
                    }
                });
    }

    private static Mono<User> validateUserSalary(User user) {
        if(user.getBaseSalary() < MIN_BASE_SALARY || user.getBaseSalary() > MAX_BASE_SALARY) {
            return Mono.error(new InvalidUserDataException("The base salary must be between 0 and 15000000"));
        }
        return null;
    }
}
