package din.me.b01e1rest.init;

import din.me.b01e1rest.model.User;
import din.me.b01e1rest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserInitialize implements CommandLineRunner {
    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            User userEntity = new User();
            userEntity.setId(UUID.randomUUID());
            userEntity.setFullname("Administrator");
            userEntity.setUsername("admin");
            userEntity.setPassword("qwer");
            userRepository.save(userEntity);

            User userEntity2 = new User();
            userEntity2.setId(UUID.randomUUID());
            userEntity2.setFullname("Editor");
            userEntity2.setUsername("editor");
            userEntity2.setPassword("qwer");
            userRepository.save(userEntity2);
        }
    }
}
