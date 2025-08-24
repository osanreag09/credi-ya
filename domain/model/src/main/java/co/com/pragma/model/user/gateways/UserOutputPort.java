package co.com.pragma.model.user.gateways;

import co.com.pragma.model.user.User;
import reactor.core.publisher.Mono;

public interface UserOutputPort {
    Mono<User> saveUser(User user);

    //Flux<User> getAllUsers();

    //Mono <User> getUserById(Long userId);

    Mono<Boolean> existByEmail(String email);
}
