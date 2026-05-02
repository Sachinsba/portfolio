package com.example.demo;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class FighterPlane implements Plane {

	public FighterPlane() {
		System.out.println("FighterPlane Created");
	}
	
	@Override
	public String takeoff() {
		// TODO Auto-generated method stub
		return "FighterPlane is taking off on Small Runway:-):-)";
	}

}
