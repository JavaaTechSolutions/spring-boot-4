package com.jts.rest_clinet_demo.config;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange("/users")
public interface UserClient {

	@GetExchange
	List<User> getAllUsers();
	
	@GetExchange("/{id}")
	User getUserById(@PathVariable("id") Long id);
}
