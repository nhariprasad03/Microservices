package com.vcube.employeeservice.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.employeeservice.response.EmployeeResponse;
import com.vcube.employeeservice.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/getemp/{id}")
	public EmployeeResponse getEmployee(@PathVariable Integer id){
		//start getEmploye 
		return employeeService.getEmployeeById(id);
	}
}
