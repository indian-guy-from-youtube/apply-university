package org.demo.applyuni.controller;

import lombok.RequiredArgsConstructor;
import org.demo.applyuni.dto.Login;
import org.demo.applyuni.dto.RegisterAnketteDto;
import org.demo.applyuni.service.AuthorisationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authorisation")
@RequiredArgsConstructor
public class AuthorisationController {
    private final AuthorisationService authorisationService;

    @PostMapping("/input-email")
    public ResponseEntity<String> inputEmail(@RequestParam String email){
        String result = authorisationService.getEmail(email);
        return ResponseEntity.ok(result);
    }
    @PostMapping("/check-code")
    public ResponseEntity<Boolean> codeCheck(@RequestParam String code){
        boolean result = authorisationService.checkCode(code);
        return ResponseEntity.ok(result);
    }
    @PostMapping("/login")
    public  ResponseEntity<String> login(@RequestBody Login dto){
        String token = authorisationService.login(dto);
        if (token == null) {
            return ResponseEntity.status(401).body("Неверный email или пароль");
        }
        return ResponseEntity.ok(token);
    }
    @PostMapping("/register")
    public ResponseEntity<RegisterAnketteDto> register(@RequestBody RegisterAnketteDto dto){
        return ResponseEntity.ok(authorisationService.createAnkette(dto));
    }
}
