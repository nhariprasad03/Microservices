  package com.vcube.employeeservice.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.vcube.employeeservice.entity.Employee;
import com.vcube.employeeservice.openfeignservice.Openfeign;
import com.vcube.employeeservice.repo.Employeerepo;
import com.vcube.employeeservice.response.AddressResponse;
import com.vcube.employeeservice.response.EmployeeResponse;

@Service
public class EmployeeService {
	
	@Autowired
	Openfeign openfeign;
//@Autowired
//  private RestTemplate restTemplate;
	
//	@Autowired
//	private WebClient webClient;
	@Autowired
	private Employeerepo employeerepo;
	
	@Autowired
	private ModelMapper mapper;
	
	public EmployeeResponse getEmployeeById(Integer id){
		Employee employee=employeerepo.findById(id).get();
		
		AddressResponse addressresponse=openfeign.getAddressById(id);
		
		EmployeeResponse employeeResponse=mapper.map(employee, EmployeeResponse.class);
		employeeResponse.setAddressResponse(addressresponse);
		
	return employeeResponse;	
	}
//	>>>>>WEB CLIENT 
//	public EmployeeResponse getEmployeeById(Integer id){
//		Employee employee= employeerepo.findById(id).get();
//		AddressResponse addressresponse=webClient.get()
//				                                 .uri("/address/{id}",id)
//				                                 .retrieve()
//				                                 .bodyToMono(AddressResponse.class)
//				                                 .block();
//		EmployeeResponse employeeResponse	=mapper.map(employee, EmployeeResponse.class);
//		employeeResponse.setAddressResponse(addressresponse);
//	return employeeResponse ;	
//	}
	
//	>>>>>REST TEMPLATE 
//	public EmployeeResponse getEmployeeById(Integer id){
//		
//		Employee employee=employeerepo.findById(id).get();
//		
////		send ADDRESS MICROSERVICE GET REQUEST 
//		AddressResponse addResponse =
//				restTemplate.getForObject      
//				("http://localhost:7070/address/{id}",
//						AddressResponse.class,id);
////		EMPLOYEE ENTITY  NI EMPRESPONSE DTO GA CONVERTING
//   EmployeeResponse empresponse=mapper.map(employee, EmployeeResponse.class);    
////   ADDRESS DETAILS NI EMPLOYEE RESPONSE LO ADDING 
//		empresponse.setAddressResponse(addResponse);
//		return empresponse;
//	}
}
