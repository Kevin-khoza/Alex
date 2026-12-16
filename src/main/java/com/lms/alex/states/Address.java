package com.lms.alex.states;


import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;

@Embeddable
public class Address {

    @NotNull(message = "Fill in Street location ")
    private String street ;

    @NotNull(message = "Fill in zipCode  ")
    private String postalCode ;

    @NotNull(message = "Fill in Street location ")
    private String province ;

    @NotNull(message = "Fill in suburb/locality ")
    private String suburb ;


}
