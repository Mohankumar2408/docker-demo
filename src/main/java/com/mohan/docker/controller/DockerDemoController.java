package com.mohan.docker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mohan.docker.entity.DemoEntity;
import com.mohan.docker.repository.DemoRepo;

@RestController
@RequestMapping("/docker")
public class DockerDemoController {

	@Autowired
	DemoRepo demoRepo;

	@GetMapping("testAPI")
	public String testMethod() {
		return "Docker Test API is Working Fine!";
	}

	@PostMapping("/add")
	public ResponseEntity<DemoEntity> add(@RequestBody DemoEntity entity) {

		DemoEntity savedEntity = demoRepo.save(entity);
		return new ResponseEntity<>(savedEntity, HttpStatus.OK);
	}

	@GetMapping("/all")
	public ResponseEntity<List<DemoEntity>> getAll() {
		List<DemoEntity> entityList = demoRepo.findAll();
		return new ResponseEntity<>(entityList, HttpStatus.OK);
	}

}
