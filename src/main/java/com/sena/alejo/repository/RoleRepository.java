/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.sena.alejo.repository;

import org.springframework.data.repository.ListPagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.sena.alejo.entity.Role;

import io.hypersistence.utils.spring.repository.BaseJpaRepository;

/**
 *
 */
@Repository
public interface RoleRepository extends ListPagingAndSortingRepository<Role, Long>,  BaseJpaRepository<Role, Long>{

}

