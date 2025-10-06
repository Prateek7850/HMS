package com.hms.profileMs.dto;

import java.time.LocalDate;
import com.hms.profileMs.entity.Patient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Data
public class PatientDto {

	private Long id;
	private String name;
	private String email;
	private LocalDate dob;
	private String phone;
	private String address;
	private String aadharNo;
	private BloodGroup bloodGroup;
	private String allergies;
	private String chronicDisease;

	public PatientDto(Long id, String name, String email, LocalDate dob, String phone, String address,
			String aadharNo, BloodGroup bloodGroup) {
			this.id=id;
			this.name=name;
			this.email=email;
			this.dob=dob;
			this.phone=phone;
			this.address=address;
			this.aadharNo=aadharNo;
			this.bloodGroup=bloodGroup;
	 }

	
	public PatientDto(Long id, String name, String email, LocalDate dob, String phone, String address, String aadharNo,
			BloodGroup bloodGroup, String allergies, String chronicDisease) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.dob = dob;
		this.phone = phone;
		this.address = address;
		this.aadharNo = aadharNo;
		this.bloodGroup = bloodGroup;
		this.allergies = allergies;
		this.chronicDisease = chronicDisease;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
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

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAadharNo() {
		return aadharNo;
	}

	public void setAadharNo(String aadharNo) {
		this.aadharNo = aadharNo;
	}

	public BloodGroup getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(BloodGroup bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	
	public String getAllergies() {
		return allergies;
	}

	public void setAllergies(String allergies) {
		this.allergies = allergies;
	}

	public String getChronicDisease() {
		return chronicDisease;
	}

	public void setChronicDisease(String chronicDisease) {
		this.chronicDisease = chronicDisease;
	}

	public Patient toPatientEntity() {
		return new Patient(this.id,this.name,this.email,this.dob,this.phone,this.address,this.aadharNo,
				this.bloodGroup,this.allergies,this.chronicDisease); 
	}
	
}
