/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.sena.alejo.service;

import com.sena.alejo.dto.Login;
import com.sena.alejo.dto.Register;


/**
 *
 */
public interface AuthenticationService {
    void login(Login login);
    void register(Register register);
    
    


}

