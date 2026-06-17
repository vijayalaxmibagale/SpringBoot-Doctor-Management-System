package com.nit.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "DOCTOR_DETAILS")
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DOCTORID")
	private long doctorId;
	@Column(name = "DOCTORNAME")
	private String doctorName;
	@Column(name = "SPECIALIZATION")
	private String specialization;
	@Column(name = "HOSPITAL_NAME")
	private String hospitalName;
	@Column(name = "CITY")
	private String city;
	@Column(name = "CONSULTATION_FEE")
	private double consultationFee;
	@Column(name = "EXPERIENCE")
	private int experience;
	@Column(name = "EMAIL")
	private String email;
	@Version
	private Integer version;
	@CreationTimestamp
	private LocalDate createdAt;
	@UpdateTimestamp
	private LocalDate updatedAt;

	
	

}
