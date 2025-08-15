package com.asif.cse.doctor_prescription;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan("com.asif.cse.doctor_prescription")
@SpringBootApplication
public class DoctorPrescriptionApplication {

	public static void main(String[] args) {
		SpringApplication.run(DoctorPrescriptionApplication.class, args);
	}

}

