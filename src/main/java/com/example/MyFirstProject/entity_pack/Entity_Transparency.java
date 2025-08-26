package com.example.MyFirstProject.entity_pack;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="transparency")
@Data
public class Entity_Transparency {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="charityId")
	private Long charityId;
	@Column(name="charityname")
	private String charityname;
	@Column(name="FundReceived")
	private String FundReceived;
	@Column(name="CommodityReceived")
	private String CommodityReceived;
	@Column(name="totalbeneficiary")
	private String totalbeneficiary;
	@Column(name="balanceamount")
	private String balanceamount;
	@Column(name="fundsutilized")
	private String fundsutilized;
	@CreationTimestamp
	@Column(updatable = false,nullable = false)
	private LocalDateTime day;
	
//	@Column(name="")

}
