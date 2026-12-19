package com.narendra.Consumer.Service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.narendra.Consumer.Model.Course;

@Service
public class ConsumerService {
	
	private String response;
	@KafkaListener(topics = "narendra", groupId = "Consumer-group5")
	public void getCourse(Course course)
	{
		System.out.println(">>> CONSUMER RECEIVED MESSAGE FROM KAFKA: " + course);
		response = course + " get the data from the kafka server";
	}
	
	public String getResponse() {
		return response;
	}

}
