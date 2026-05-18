package org.demo.applyuni.entity;

import jakarta.persistence.*;
import lombok.*;
import org.demo.applyuni.config.Role;

import java.time.LocalDateTime;

@Entity
@Table(name = "ankette")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RegisterAnkette {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "surname", nullable = false)
    private String surname;
    @Column(name = "fathername", nullable = true)
    private String fathername;
    @Column(name = "email", nullable = false)
    private String email;
    @Column(name = "passw", nullable = false)
    private String password;
    @Column(name = "phoneNumber", nullable = false)
    private String phoneNumber;
    @Column(name = "iin", nullable = false)
    private String iin;
    @Column
    @Enumerated(EnumType.STRING)
    private Role role;
    @Column(name = "timeOfRegister", nullable = false)
    private LocalDateTime timeOfRegister;
}
