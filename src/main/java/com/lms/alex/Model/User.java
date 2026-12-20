package com.lms.alex.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.lms.alex.states.Address;
import com.lms.alex.states.Gender;
import com.lms.alex.states.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.util.*;
import java.util.Date;
import java.util.List;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @Column(nullable = false)
    private String username ;

    private Date createdAt ;

    @Column(nullable = false)
    private String surname ;

    @Column(nullable = false)
    @Email
    private String email ;

    @Column(nullable = false)
    @JsonIgnore
    private String password ;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role ;

    @Column(nullable = false)
    private Gender gender ;

    @Column(nullable = false)
    private Date dateOfBirth ;

    @Column(nullable = false)
    private String contactNumber ;

    @Column(nullable = true)
    @Embedded
    private Address address ;

    @ManyToMany()
    @JoinTable(name = "enrolled_modules",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "module_id")
    )
    private List<Module> modules = new ArrayList<>() ;








}
