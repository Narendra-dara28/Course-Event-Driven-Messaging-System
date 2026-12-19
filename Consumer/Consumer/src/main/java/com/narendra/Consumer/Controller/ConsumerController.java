package com.narendra.Consumer.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.narendra.Consumer.Service.ConsumerService;

@RestController
@RequestMapping("/consumer")
public class ConsumerController {
	
	@Autowired
	private ConsumerService consumerService;
	
	@GetMapping("/getCourse")
	public ResponseEntity<String> getCourse()
	{
		String repsone = consumerService.getResponse();
		
		return new ResponseEntity<>(repsone, HttpStatus.OK);
		}

}
