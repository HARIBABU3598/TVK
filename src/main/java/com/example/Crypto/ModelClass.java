package com.example.Crypto;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="crud")
@Data
public class ModelClass {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	private int age;
	private String location;
	
}
