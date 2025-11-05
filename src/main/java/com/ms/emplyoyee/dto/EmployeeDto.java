package com.ms.emplyoyee.dto;

public class EmployeeDto {
	
	private int id;
	
	private String name;
	
	private String email;
	
	private String bloodGroup;
	
	private AddressDto addressdto;

	public AddressDto getAddressdto() {
		return addressdto;
	}

	public void setAddressdto(AddressDto addressdto) {
		this.addressdto = addressdto;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", bloodGroup=" + bloodGroup + "]";
	}


}
