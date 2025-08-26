package com.example.MyFirstProject.entity_pack;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="smtpdata")

public class Entity_Smtp {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@Column(name="receiver")
	private String receiver;
	@Column(name="subject")
	private String subject;
	@Column(name="body")
	private String body;
	

}
