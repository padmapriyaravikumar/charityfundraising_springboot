package com.example.MyFirstProject.entity_pack;

import java.util.List;

import org.hibernate.annotations.Formula;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="donor_register")
@Data
public class Entityclass_DonorRegistration {
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long donarId;
		@Column(name = "usercode")
		private String usercode;
		@Column(name="DonorName")
		private String donorName;
		@Column(name="Email")
		private String email;
		@Column(name="Address")
		private String address;
		@Column(name="phone")
		private String phone;
		@Column(name="Occupation")
		private String occupation;
		@Column(name="password")
		private String password;
		
		@OneToMany(mappedBy = "donor",cascade  = CascadeType.ALL)
		private List<Entity_Donation> donation;
		
		
		
		
		
		

		 @PostPersist
		    public void generateUserCode() {
		        this.usercode = "D-25-" + this.donarId;
		    }

}
