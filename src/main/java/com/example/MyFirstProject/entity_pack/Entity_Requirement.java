package com.example.MyFirstProject.entity_pack;

import jakarta.persistence.CascadeType;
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
@Table(name="requirement")
@Data
public class Entity_Requirement {
			@Id
			@GeneratedValue(strategy = GenerationType.IDENTITY)
			@Column(name="id")
			private int id;
			@Column(name="charitycode")
			private String charitycode;
			@Column(name="charityname")
			private String charityname;
			@Column(name="fundrequired")
			private long fundrequired;
			@Column(name="requirementitem")
			private String requirementitem;
			@ManyToOne(cascade = CascadeType.ALL)
			@JoinColumn(name="charityid")
			private Entity_Charity charity;
			
			
}
