package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Customer;
import com.example.services.CustomerService;

@RestController

@RequestMapping("/constructor")

public class ConstructorInjectionCustomercontroller {
	private CustomerService customerService;
	@Autowired
	public ConstructorInjectionCustomercontroller(CustomerService customerService) {
		this.customerService=customerService;
	}
	@GetMapping("/{id}")
	public String getCustomerById(@PathVariable Long id) {
		Customer cust= customerService.getCustomerById(id);
		return " Constructor Injection: id:"+cust.getId() + " ,Name:"+ cust.getName();
	}
	@GetMapping("/customer/{id}/{name}")
	public String getCustomerByIdName(@PathVariable Long id, @PathVariable String name) {
		Customer cust= customerService.getCustomerByIdName(id,name);
		return " Constructor Injection: id:"+cust.getId() + " ,Name:"+ cust.getName();
	}
	@GetMapping("/customerlist")
	public List<Customer>getCustomerlist(){
		return customerService.getCustomerList();
		}
}
