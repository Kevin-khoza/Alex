package com.lms.alex.service;

import com.lms.alex.Model.User;
import com.lms.alex.forms.RegistrationForm;

public interface UserService {

    public User registerUser(RegistrationForm user) ;
    public User updateUser(Long userID , RegistrationForm form) ;
}
