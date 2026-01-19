package com.jta.rest_clinet_demo.config;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/proxy/users")
public class UserProxyController {

	private final UserClient userClient;

	public UserProxyController(UserClient userClient) {
		this.userClient = userClient;
	}

	@GetMapping
	public List<User> listUsers() {
		// Calls https://jsonplaceholder.typicode.com/users
		return userClient.getAllUsers();
	}

	@GetMapping("/{id}")
	public User userDetails(@PathVariable Long id) {
		// Calls https://jsonplaceholder.typicode.com{id}
		return userClient.getUserById(id);
	}
}
