package org.demo.applyuni.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PasswordService {
    BCryptPasswordEncoder enc = new BCryptPasswordEncoder();
    public String encode(String password){
        return enc.encode(password);
    }
    public boolean matches(String password, String dbPassword){
        return enc.matches(password, dbPassword);
    }
}
