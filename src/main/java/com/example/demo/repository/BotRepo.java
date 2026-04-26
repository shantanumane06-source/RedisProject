package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.BotEntity;

public interface BotRepo extends JpaRepository<BotEntity, Long> {

}
