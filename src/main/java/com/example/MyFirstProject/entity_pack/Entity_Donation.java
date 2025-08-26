package com.example.MyFirstProject.entity_pack;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="donation")
@Data
public class Entity_Donation {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	@Column(name="transactiondate")
	private Date transactiondate;
	@Column(name="donation")
	private long donation;
	@Column(name="commodity")
	private String commodity;
//	bidirectional
	@ManyToOne
	@JoinColumn(name="donar_id",referencedColumnName = "donarId",nullable = false)
	private Entityclass_DonorRegistration donor;
	
	@ManyToOne
	@JoinColumn(name = "charity_id",referencedColumnName = "charityid",nullable = false)
	@JsonIgnoreProperties("password")
	private Entity_Charity charity;
	
	

	
	 
	
	
	

}
