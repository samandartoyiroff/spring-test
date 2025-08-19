package uz.tuit.springtest.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import uz.tuit.springtest.entity.User;
import uz.tuit.springtest.repository.UserRepository;

import java.util.Optional;

public class UserServiceTest {

    private UserService userService;
    private UserRepository userRepository;


    @BeforeEach
    void before() {

        this.userRepository = Mockito.mock(UserRepository.class);
        this.userService = new UserService(userRepository);

    }

    @Test
    void userNullOnCreateTest(){
        User user = null;
        Assertions.assertThrows(IllegalArgumentException.class,() -> userService.save(user));
    }


    @Test
    void saveUserTest(){

        User user = new User("username", "password", "email");
        Mockito.when(userRepository.save(Mockito.any(User.class))).thenReturn(
                new User("username", "password", "email")
        );
        User saved = userService.save(user);
        System.out.println(saved);
        Assertions.assertEquals(user.getEmail(),saved.getEmail());
    }

    @Test
    void findUserByEmailTest(){

        User user = new User("username", "password", "email");
        Mockito.when(userRepository.findByEmail(user.getEmail())).thenReturn(
                Optional.of(new User())
        );

        Assertions.assertThrows(RuntimeException.class, ()->userService.save(user));
    }

    @Test
    void findUserByUsernamelTest(){

        User user = new User("username", "password", "email");
        Mockito.when(userRepository.findByUsername(user.getUsername())).thenReturn(
                Optional.of(new User())
        );

        Assertions.assertThrows(RuntimeException.class, ()->userService.save(user));
    }



}
