package com.vcube.employeeservice.openfeignservice;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.employeeservice.response.AddressResponse;

@FeignClient(name="ADDRESS-SERVICE", url="http://localhost:7070")
public interface Openfeign {
	
	@GetMapping("/address/{id}")
	AddressResponse getAddressById(@PathVariable ("id")Integer id);

}
