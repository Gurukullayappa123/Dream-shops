package com.DailyCodWork.Dream_shops.Auth;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long Id;

	@Column(name = "user_name", unique = true)
	private String username;

	private String Password;

	private String Role;

}
