package com.smarthire.ai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smarthire.ai.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume,Long> {

}
