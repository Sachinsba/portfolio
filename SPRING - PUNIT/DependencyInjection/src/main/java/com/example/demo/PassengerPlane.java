package com.example.demo;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class PassengerPlane implements Plane{

	public PassengerPlane() {
		System.out.println("PassengerPlane Created");
	}
	
	@Override
	public String takeoff() {
		// TODO Auto-generated method stub
		return "PassengerPlane is taking off on Medium sized Runway:-):-)";
	}

}
