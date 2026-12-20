package com.vcube.employeeservice.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class EmployeeResponse {

	private Integer eid;
	private String fname;
	private String lname;
	private Double salary;
	
	private AddressResponse AddressResponse;
}
                      