package com.jts.rest_clinet_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(group = "external-api", types = {UserClient.class})
public class SpringBoot4RestClinetConfig {

	@Bean
	RestClientHttpServiceGroupConfigurer groupConfigure() {
		return groups -> groups.filterByName("external-api")
				.forEachClient((group, builder) -> { builder
					.baseUrl("https://jsonplaceholder.typicode.com/")
					.defaultHeader("Accept", "application/json");
		});
	}
}
