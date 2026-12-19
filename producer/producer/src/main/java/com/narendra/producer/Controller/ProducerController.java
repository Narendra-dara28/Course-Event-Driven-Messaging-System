package com.narendra.producer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.narendra.producer.Service.ProducerService;
import com.narendra.producer.model.Course;

@RequestMapping("/producer")
@RestController
public class ProducerController {
	
	@Autowired
	private ProducerService producerService;
	
	@PostMapping("/add-course")
	public ResponseEntity<String> addCourse(@RequestBody Course course)
	{
		String response = producerService.sendMessage(course);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
