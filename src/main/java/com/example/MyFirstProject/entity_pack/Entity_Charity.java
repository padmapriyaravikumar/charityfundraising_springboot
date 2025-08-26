package com.example.MyFirstProject.entity_pack;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PostPersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="charity")
@Data
public class Entity_Charity {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long charityid; 
//	@Column(name="charityid")
//	private int charityid;
	@Column(name="charityname")
	private String charityname;
	@Column(name="charitycode")
	private String charitycode;
	@Column(name="charityemail")
	private String charityemail;
	@Column(name="location")
	private String location;
	@Column(name="phoneno")
	private long phoneno;
	@Column(name="charityaccountid")
	private long charityaccountid;
	@Column(name="password")
	private String password;
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="addressid")
	private Entity_charity_Address address;
	
	
	
	
	
	@PostPersist
	public void generatePassword()
	{
		this.charitycode="C-25-"+this.charityid;
	}
	
	
	
	
	
	
		
}
