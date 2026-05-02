package com.example.demo;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class CargoPlane implements Plane{

	public CargoPlane() {
		System.out.println("CargoPlane Created");
	}
	
	@Override
	public String takeoff()
	{
		return "CargoPlane is taking off on Huge Runway:-):-)";
	}
}
