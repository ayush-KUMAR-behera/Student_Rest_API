package com.ayush.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "students")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer sid;
	@Column(nullable = false)
	private String name;
	@Column(nullable = false)
	private Integer age;
	@Column(nullable = false,unique = true)
	private String email;
	@Column(nullable = false)
	private String collegeName;
	
	@Column(nullable = false)
	private boolean isActive;
	
	@Column(updatable = false)
	private LocalDateTime createAt;
	
	private LocalDateTime updateAt;
	
	@PrePersist
	public void onCreate() {
		this.isActive=true;
		this.createAt=LocalDateTime.now();
	}
	
	@PreUpdate
	public void onUpdate() {
		this.updateAt=LocalDateTime.now();
	}
	
	
}
