package com.Event.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Event.Entities.Admins;

@Repository
public interface AdminRepo extends JpaRepository<Admins, Long> {

    public Admins findByEmail(String email);
}
