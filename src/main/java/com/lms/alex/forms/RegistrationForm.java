package com.lms.alex.forms;

import com.lms.alex.states.Address;
import com.lms.alex.states.Gender;
import com.lms.alex.states.Role;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RegistrationForm {


    @NotNull(message = "Enter username ")
    private String username ;

    private Date createdAt ;

    @NotNull(message = "Enter surname ")
    private String surname ;

    @NotNull(message = "Enter email ")
    private String email ;

    @NotNull(message = "Enter password ")
    private String password ;


    private Role role ;

    @NotNull(message = "Enter username ")
    private Gender gender ;

    @NotNull(message = "Enter dateOfBirth ")
    private Date dateOfBirth ;

    @NotNull(message = "Enter your number ")
    private String contactNumber ;


    private Address address ;



}
