package com.lms.alex.service.implementedService;


import com.lms.alex.Model.User;
import com.lms.alex.forms.RegistrationForm;
import com.lms.alex.repository.UserRepository;
import com.lms.alex.service.UserService;
import com.lms.alex.states.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
public class UserImpleService implements UserService {

    @Autowired
    private UserRepository userRepository ;


    @Override
    @Transactional
    public User registerUser(RegistrationForm user) {
        if(user == null ) throw new RuntimeException("Please Fill in registration form ") ;
        user.setRole(Role.STUDENT) ;
        User saving = new User() ;
        saving.setUsername(user.getUsername());
        saving.setSurname(user.getSurname());
        saving.setEmail(user.getEmail());
        saving.setPassword(user.getPassword()) ;
        saving.setRole(user.getRole());
        saving.setCreatedAt(new Date());
        saving.setGender(user.getGender());
        saving.setDateOfBirth(user.getDateOfBirth());
        saving.setContactNumber(user.getContactNumber());
        if(user.getAddress() != null ) saving.setAddress(user.getAddress());
        saving.setCreatedAt(new Date());
        User saved = userRepository.save(saving) ;
        return saved ;

    }

    @Override
    @Transactional
    public User updateUser(Long userID, RegistrationForm form) {
        if(form == null) throw new RuntimeException("Fill in form ");
        User saving = userRepository.findById(userID)
                .orElseThrow(()-> new RuntimeException("User ID: "+userID+ "not found")) ;
        saving.setUsername(form.getUsername());
        saving.setSurname(form.getSurname());
        saving.setEmail(form.getEmail());
        saving.setGender(form.getGender());
        saving.setDateOfBirth(form.getDateOfBirth());
        saving.setContactNumber(form.getContactNumber());
        if(form.getAddress() != null) saving.setAddress(form.getAddress());
        return saving ;

    }
}
