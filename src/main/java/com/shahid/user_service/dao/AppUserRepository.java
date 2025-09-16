package com.shahid.user_service.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shahid.user_service.Entity.AppUser;
@Repository
public interface AppUserRepository extends JpaRepository<AppUser, String> {
}

