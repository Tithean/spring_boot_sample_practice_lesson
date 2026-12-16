package kh.edu.istad.ecommerce.init;

import kh.edu.istad.ecommerce.model.User;
import kh.edu.istad.ecommerce.repository.UserRepository;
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
            userEntity.setFullName("Administrator");
            userEntity.setUsername("admin");
            userEntity.setPassword("qwer");
            userRepository.save(userEntity);

            User userEntity2 = new User();
            userEntity2.setId(UUID.randomUUID());
            userEntity2.setFullName("Editor");
            userEntity2.setUsername("editor");
            userEntity2.setPassword("qwer");
            userRepository.save(userEntity2);
        }
    }
}
