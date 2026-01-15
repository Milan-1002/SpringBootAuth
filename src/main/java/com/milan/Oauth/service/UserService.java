package com.milan.Oauth.service;

import com.milan.Oauth.dto.LoginDto;
import com.milan.Oauth.dto.SignUpDto;
import com.milan.Oauth.dto.UserDto;
import com.milan.Oauth.entity.User;
import com.milan.Oauth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow();
    }

    public User getUserById(Long userId){
        return userRepository.findById(userId).orElseThrow();
    }

    public UserDto SignUp(SignUpDto signUpDto) {
       Optional<User> user =  userRepository.findByEmail(signUpDto.getEmail());
       if(user.isPresent()){
           throw new BadCredentialsException("User with this email address already exits");
       }

       User toBeCreated = modelMapper.map(signUpDto, User.class);
       //encode the password
        toBeCreated.setPassword(passwordEncoder.encode(toBeCreated.getPassword()));

       User savedUser = userRepository.save(toBeCreated);

       return modelMapper.map(savedUser,UserDto.class );

    }


}
