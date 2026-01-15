package com.milan.Oauth.controller;

import com.milan.Oauth.dto.LoginDto;
import com.milan.Oauth.dto.LoginResponseDto;
import com.milan.Oauth.dto.SignUpDto;
import com.milan.Oauth.dto.UserDto;
import com.milan.Oauth.service.LoginService;
import com.milan.Oauth.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AuthController {

    private final UserService userService;
    private final LoginService loginService;
    private final LoginResponseDto loginResponseDto;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@RequestBody SignUpDto signUpDto){
        UserDto userDto = userService.SignUp(signUpDto);

        return ResponseEntity.ok(userDto);


    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto loginDto, HttpServletRequest request, HttpServletResponse response){
        LoginResponseDto loginResponseDto = loginService.login(loginDto);
        Cookie cookie = new Cookie("refreshToken ",loginResponseDto.getRefreshToken());
        cookie.setHttpOnly(true);
        response.addCookie(cookie);
        return ResponseEntity.ok(loginResponseDto);
    }

}
