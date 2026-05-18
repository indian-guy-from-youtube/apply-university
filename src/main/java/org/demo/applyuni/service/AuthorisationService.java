package org.demo.applyuni.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.demo.applyuni.config.JwtService;
import org.demo.applyuni.dto.Login;
import org.demo.applyuni.dto.RegisterAnketteDto;
import org.demo.applyuni.entity.RegisterAnkette;
import org.demo.applyuni.repository.RegisterRepository;
import org.springframework.stereotype.Service;
import redis.clients.jedis.*;

import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class AuthorisationService {
    private final EmailService emailService;
    private final RegisterRepository registerRepository;
    private final PasswordService passwordService;
    private final JwtService jwtService;
    private final JedisPool jedisPool = new JedisPool(new JedisPoolConfig(), "localhost", 6379);

    public String getEmail(String email ){
        boolean exists = registerRepository.existsByEmail(email);
        if(exists){
            return "EXISTS";
        }else{
            try(Jedis j = jedisPool.getResource()){
                j.setex("mail:"+email, 700, email);
            }catch (Exception e) {
                e.printStackTrace();
            }
            emailService.sendEmail(email);
            return "NEW";
        }

    }
    public boolean checkCode(String inputCode){
        String savedCode = emailService.code;
        return inputCode.equals(savedCode);
    }
    public String getMailFromRedis(String email){
        try(Jedis j = jedisPool.getResource()){
            return j.get("mail:"+email);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public String login(Login dto){
        RegisterAnkette user = registerRepository.findByEmail(dto.getEmail());
        if(user == null){
            return null;
        }
        if(!passwordService.matches(dto.getPassword(), user.getPassword())){
            return null;
        }
        String dbPassw = user.getPassword();
        return jwtService.generateToken(user.getEmail(), user.getRole().name());
    }
    @Transactional
    public RegisterAnketteDto createAnkette(RegisterAnketteDto dto){
        String mailFromRedis = getMailFromRedis(dto.getEmail());
        String hashPassw = passwordService.encode(dto.getPassword());
        if(mailFromRedis == null){
            throw new RuntimeException("Email not verified or not found in Redis");
        }
        RegisterAnkette ankette = RegisterAnkette.builder()
                .name(dto.getName())
                .surname(dto.getSurname())
                .fathername(dto.getFathername())
                .email(mailFromRedis)
                .password(hashPassw)
                .phoneNumber(dto.getPhoneNumber())
                .iin(dto.getIin())
                .role(dto.getRole())
                .timeOfRegister(LocalDateTime.now())
                .build();
        return toDto(registerRepository.save(ankette));
    }
    private RegisterAnketteDto toDto(RegisterAnkette ankette){
        return RegisterAnketteDto.builder()
                .id(ankette.getId())
                .name(ankette.getName())
                .surname(ankette.getSurname())
                .fathername(ankette.getFathername())
                .email(ankette.getEmail())
                .phoneNumber(ankette.getPhoneNumber())
                .iin(ankette.getIin())
                .role(ankette.getRole())
                .timeOfRegister(ankette.getTimeOfRegister())
                .build();
    }
}
