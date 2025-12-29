package com.mohan.docker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mohan.docker.entity.DemoEntity;

@Repository
public interface DemoRepo extends JpaRepository<DemoEntity, Integer> {

}
