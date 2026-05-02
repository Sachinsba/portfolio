package com.learnSphere.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.learnSphere.entity.Comments;
import com.learnSphere.entity.Users;
import com.learnSphere.services.CommentService;
import com.learnSphere.services.UserService;

@Controller
public class ServiceController 
{
	@Autowired
	UserService uService;
	
	@Autowired
	CommentService cService;
	
	@PostMapping("/addUser")
	public String addUser(@RequestParam("firstName")String firstName,
			@RequestParam("lastName")String lastName,
			@RequestParam("email")String email,
			@RequestParam("password")String password,
			@RequestParam("Role")String Role,
			@RequestParam("mobile")String mobile)
	{
		boolean emailExists=uService.checkEmail(email);
		if(emailExists==false)
		{
			Users user = new Users();
			user.setFirstName(firstName);
			user.setLastName(lastName);
			user.setEmail(email);
			user.setPassword(password);
			user.setRole(Role);
			user.setMobile(mobile);
			
			uService.addUser(user);
			
			System.out.println("user registered successfully!");
			return "redirect:/login";
		}
		else
		{
			System.out.println("user already exists!");
			return "redirect:/register";
		}
	}
	
	@PostMapping("/validate")
	public String validate(@RequestParam("email")String email,
			@RequestParam("password")String password) 
	{
		if(uService.checkEmail(email)) {
			boolean val=uService.validate(email, password);
			//if user is valid
			if(val==true)
			{
				if(uService.getUserRole(email).equals("trainer")) {
					return "trainerHome";
				}
				else {
					return "studentHome";
				}
			}
			else{
				System.out.println("incorrect credentials, try again!");
				return "login";
			}
		}
		else {
			return "login";
		}
	}
	
	@PostMapping("/addComment")
	public String addComment(@RequestParam("comment")String comment,
							Model model)
	{
		Comments c = new Comments();
		c.setComment(comment);
		cService.addComment(c);
		
		List<Comments> commentList = cService.commentList();
		model.addAttribute("comments",commentList);
		
		return "redirect:/";
	}
}
