package com.ms.emplyoyee.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ms.emplyoyee.dto.AddressDto;
import com.ms.emplyoyee.dto.EmployeeDto;
import com.ms.emplyoyee.entity.Employee;
import com.ms.emplyoyee.feignclient.AddressFeign;
import com.ms.emplyoyee.repo.EmployeeRepo;

@Service
public class EmployeeServices {
	
	@Autowired
	private EmployeeRepo emprepo;
	@Autowired
	private ModelMapper modelMapper;
	
//	@Autowired
//	private RestTemplate restTemplate;
	
//	@Value("${addressservice.base.url}")
//	private String addressBaseUrl;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private DiscoveryClient discoveryClient;
	
	@Autowired
	private LoadBalancerClient loadbalancerClient;
	
	@Autowired
	private AddressFeign addressClient;
	
//	public EmployeeServices(@Value("${addressservice.base.url}") String addressbaseUrl,RestTemplateBuilder builder) {
//		this.restTemplate = builder.rootUri(addressbaseUrl).build();
//	
//	}
	
	
	public EmployeeDto getEmployeeById(int id)
	{
//		Employee employee = emprepo.findById(id).get();// this get method will extract the employee object and return it 
			                                           // if we didn't get value it will throw exception NoSuchElemntException
		
		Employee employee =	emprepo.findById(id).orElse(null);
		EmployeeDto empdto = modelMapper.map(employee, EmployeeDto.class);
//		AddressDto addressDto= restTemplate.getForObject("/address/{id}", AddressDto.class,id);
		AddressDto addressDto= getAddressWithRestTemplate(id);
		
		empdto.setAddressdto(addressDto);
		
		return empdto;
	}
	
	public AddressDto getAddressWithRestTemplate(int id)
	{
//method 1 not load  balanced		
//		List<ServiceInstance> instanceList = discoveryClient.getInstances("MS-2-ADDRESSSERVICE");
//		ServiceInstance instance = instanceList.get(0);
//		String uri= instance.getUri().toString();
		
//load balanced
//		ServiceInstance instance = loadbalancerClient.choose("MS-2-ADDRESSSERVICE");
//		String uri = instance.getUri().toString();
//		String rootpath=instance.getMetadata().get("rootpath")	;	
		
//		System.out.println("uri>>>>>>>>>>>>>"+uri);
		
//		AddressDto addressDto= restTemplate.getForObject("http://MS-2-ADDRESSSERVICE/address-app/api/address/{id}", AddressDto.class,id);
		AddressDto addressDto = getAddressDetailswithFign(id);
		return addressDto;
	}
	
	
	public AddressDto getAddressDetailswithFign(int id)
	{
		ResponseEntity<AddressDto> addressbyEmpId = addressClient.getAddressbyEmpId(id);
		return addressbyEmpId.getBody();
	}

	

}
