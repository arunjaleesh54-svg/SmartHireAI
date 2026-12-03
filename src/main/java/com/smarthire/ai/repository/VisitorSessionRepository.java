package com.smarthire.ai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smarthire.ai.entity.VisitorSession;

public interface VisitorSessionRepository extends JpaRepository<VisitorSession,Long> {

}

