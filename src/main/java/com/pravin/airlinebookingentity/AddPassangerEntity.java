package com.pravin.airlinebookingentity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
public class AddPassangerEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer sn;
	private String name;
	private Integer age;
	private String dob;
	private String address;
	private String phone;
	private String email;
	private String nationality;
	private String gender;
	private String passport;
	private String password;
	public Integer getSn() {
		return sn;
	}
	public void setSn(Integer sn) {
		this.sn = sn;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getNationality() {
		return nationality;
	}
	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getPassport() {
		return passport;
	}
	public void setPassport(String passport) {
		this.passport = passport;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public AddPassangerEntity(Integer sn, String name, Integer age, String dob, String address, String phone,
			String email, String nationality, String gender, String passport, String password) {
		super();
		this.sn = sn;
		this.name = name;
		this.age = age;
		this.dob = dob;
		this.address = address;
		this.phone = phone;
		this.email = email;
		this.nationality = nationality;
		this.gender = gender;
		this.passport = passport;
		this.password = password;
	}
	public AddPassangerEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "AddPassangerEntity [sn=" + sn + ", name=" + name + ", age=" + age + ", dob=" + dob + ", address="
				+ address + ", phone=" + phone + ", email=" + email + ", nationality=" + nationality + ", gender="
				+ gender + ", passport=" + passport + ", password=" + password + "]";
	}
	

}
