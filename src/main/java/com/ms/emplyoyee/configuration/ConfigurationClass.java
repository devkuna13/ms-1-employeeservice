package com.ms.emplyoyee.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
//import org.springframework.web.client.RestTemplate;

@Configuration
public class ConfigurationClass {


    @Bean 
    ModelMapper getModelMapper()
	{
		return new ModelMapper();
	}
    
    @Bean
    @LoadBalanced
    RestTemplate getResttemplate()
    {
    	return new RestTemplate();
    }

}
