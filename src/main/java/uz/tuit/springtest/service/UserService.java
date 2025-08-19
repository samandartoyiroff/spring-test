package uz.tuit.springtest.service;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.tuit.springtest.entity.User;
import uz.tuit.springtest.repository.UserRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public User save( User user) {

        if(user==null) {
            throw new IllegalArgumentException("User can not be null");
        }

        Optional<User> optionalUser = userRepository.findByEmail(user.getEmail());
        if (optionalUser.isPresent()) {
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
        }

        Optional<User> optionalUser1 = userRepository.findByUsername(user.getUsername());

        if (optionalUser1.isPresent()) {
            throw new RuntimeException("User with username " + user.getUsername() + " already exists");
        }
        return userRepository.save(user);


    }
}
