package com.ms.emplyoyee.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ms.emplyoyee.dto.AddressDto;



@FeignClient(name="MS-2-ADDRESSSERVICE",path="/address-app/api")
public interface AddressFeign {
	
	@GetMapping("/address/{empID}")
	public ResponseEntity<AddressDto> getAddressbyEmpId( @PathVariable int empID);
	
	
}
