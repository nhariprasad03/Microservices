package com.vcube.employeeservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.employeeservice.entity.Employee;

@Repository
public interface Employeerepo extends JpaRepository<Employee, Integer> {
	


}
