/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.sena.alejo.configuration;

import io.hypersistence.utils.spring.repository.BaseJpaRepositoryImpl;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
/**
 *
 * @author 
 */
@EnableJpaRepositories(
    basePackages = "com.sena.alejo.repository",
    value = {"io.hypersistence.utils.spring.repository", "com.sena.alejo.repository"},
    repositoryBaseClass = BaseJpaRepositoryImpl.class
)
@Configuration
public class JpaConfiguration {


}

