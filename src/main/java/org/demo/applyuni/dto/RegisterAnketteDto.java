package org.demo.applyuni.dto;

import lombok.*;
import org.demo.applyuni.config.Role;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.time.LocalDateTime;
@Setter @Getter @AllArgsConstructor @NoArgsConstructor @Builder
public class RegisterAnketteDto {
    private Long id;
    private String name;
    private String surname;
    private String fathername;
    private String email;
    private String password;
    private String phoneNumber;
    private String iin;
    private Role role;
    private LocalDateTime timeOfRegister;

}
