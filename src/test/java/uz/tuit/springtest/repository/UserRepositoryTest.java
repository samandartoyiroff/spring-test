package uz.tuit.springtest.repository;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import uz.tuit.springtest.entity.User;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
    }

    @Test
    void save() {
        User entity = new User(
                "JBC", "UVB", "samandar"
        );
        User saved = userRepository.save(entity);
        Optional<User> optionalUser = userRepository.findById(saved.getId());
        Assertions.assertTrue(optionalUser.isPresent());
    }


    @Test
    void findByEmail() {
        User entity = new User(
                "JBC", "UVB", "samandar"
        );
        User saved = userRepository.save(entity);
        Optional<User> optionalUser = userRepository.findById(saved.getId());
        Optional<User> optionalUser1 = userRepository.findByEmail(optionalUser.get().getEmail());
        Assertions.assertTrue(optionalUser1.isPresent());


    }

    @Test
    void findByUsername() {
        User entity = new User(
                "JBC", "UVB", "samandar"
        );
        User saved = userRepository.save(entity);
        Optional<User> optionalUser = userRepository.findById(saved.getId());
        Optional<User> optionalUser1 = userRepository.findByUsername(optionalUser.get().getUsername());
        Assertions.assertTrue(optionalUser1.isPresent());

    }
}