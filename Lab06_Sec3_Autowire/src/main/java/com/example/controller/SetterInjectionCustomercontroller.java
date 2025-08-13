package com.example.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Customer;
import com.example.services.CustomerService;

@RestController

@RequestMapping("/setter")

public class SetterInjectionCustomercontroller {
	private CustomerService customerService;
	@Autowired
	public void setterInjectionCustomerService(CustomerService customerService) {
		this.customerService=customerService;
	}
	@GetMapping("/{id}") //http://localhost:8080/setter/15
	public String getCustomerById(@PathVariable Long id) {
		Customer cust= customerService.getCustomerById(id);
		return " Setter Injection: id:"+cust.getId() + " ,Name:"+ cust.getName();
	}
	@GetMapping("/search") //http://localhost:8080/setter/search?id=15
	public String searchCustomerById(@RequestParam Long id) {
		Customer cust= customerService.getCustomerById(id);
		return " Setter Injection: id:"+cust.getId() + " ,Name:"+ cust.getName();
	}
	@GetMapping("/byidname") //http://localhost:8080/setter/search?id=15
	public String searchCustomerByIdName(@RequestParam Long id,@RequestParam String name) {
		Customer cust= customerService.getCustomerByIdName(id,name);
		return " Setter Injection: id:"+cust.getId() + " ,Name:"+ cust.getName();
	}
	@GetMapping("/customer/{id}/{name}")
	public String getCustomerByIdName(@PathVariable Long id, @PathVariable String name) {
		Customer cust= customerService.getCustomerByIdName(id,name);
		return " Setter Injection: id:"+cust.getId() + " ,Name:"+ cust.getName();
	}
	@GetMapping("/customerlist")
	public List<Customer>getCustomerlist(){
		return customerService.getCustomerList();
		}
}