package com.Event.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Event.Entities.UsersMessage;

@Repository
public interface UsersMessagesRepo extends JpaRepository<UsersMessage, Long> {

}
