package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PlaneController {

	Plane ref;
	
	//DI through setter
	/*
	 * @Autowired 
	 * public void set(Plane ref) {
	 *  this.ref=ref; 
	 *  }
	 */
	
	//DI through Constructor
	/*
	 * @Autowired 
	 * public PlaneController(Plane ref) { 
	 * // TODO Auto-generated constructor stub 
	 * this.ref=ref; }
	 */
	
	@Autowired
	public PlaneController(@Qualifier("passengerPlane") Plane ref)
	{
		this.ref=ref;
	}
	
	@GetMapping("/getPlane")
	public String getPlaneGoing()
	{
		return ref.takeoff();
	}
}
