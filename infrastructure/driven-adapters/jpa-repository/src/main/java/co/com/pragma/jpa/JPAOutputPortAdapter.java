package co.com.pragma.jpa;

import co.com.pragma.jpa.entity.UserEntity;
import co.com.pragma.jpa.helper.AdapterOperations;
import co.com.pragma.model.user.User;
import co.com.pragma.model.user.gateways.UserOutputPort;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Repository
public class JPAOutputPortAdapter extends AdapterOperations<User, UserEntity, Long, JPARepository> implements UserOutputPort
{

    public JPAOutputPortAdapter(JPARepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, User.class));
    }

    @Transactional
    @Override
    public Mono<User> saveUser(User user) {
        //TODO: Implementar el mapeo con Mappers
        UserEntity entity = mapper.map(user, UserEntity.class);
        UserEntity saved = repository.save(entity);
        User domain = mapper.map(saved, User.class);
        return Mono.just(domain);
    }

    @Override
    public Mono<Boolean> existByEmail(String email) {
        if(repository.findByEmail(email).isPresent()){
            return Mono.just(true);
        }
        return Mono.just(false);
    }
}
