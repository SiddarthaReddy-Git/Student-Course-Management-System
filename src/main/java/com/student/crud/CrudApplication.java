package com.student.crud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudApplication.class, args);
	}

}

/**Student signup form →
http://localhost:8086/students/signup

Student list →
http://localhost:8086/students

Add course form →
http://localhost:8086/courses/add

Courses list →
http://localhost:8086/courses
**/