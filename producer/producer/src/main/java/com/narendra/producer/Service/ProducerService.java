package com.narendra.producer.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.narendra.producer.model.Course;

@Service
public class ProducerService {
	
	@Autowired
	private KafkaTemplate<String, Course> kafkaTemplate;


public String sendMessage(Course course)
{
	// send message to kafka server .send(topicName, key, value)
	kafkaTemplate.send("narendra", "course",course);
	
	return " message sent successfully to kafkaSerer";
}
}