package com.example.Spring_security_with_JWT.Service;

import com.example.Spring_security_with_JWT.Entity.User;
import com.example.Spring_security_with_JWT.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtService jwtService;

    public User addUser(User user){

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    public String login(User user) {
       Optional<User> user1= userRepository.findByUsername(user.getUsername());
       if(user1.isEmpty()) throw new RuntimeException("Invalid User");
       else{
          User newuser= user1.get();
          if(!passwordEncoder.matches(user.getPassword(),newuser.getPassword()))
               throw new RuntimeException("Password did not match");
          return jwtService.generateToken(newuser.getUsername());
       }
    }
}