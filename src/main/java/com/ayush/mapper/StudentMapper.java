package com.ayush.mapper;

import org.springframework.stereotype.Component;

import com.ayush.dto.StudentDTO;
import com.ayush.entity.Student;

@Component
public class StudentMapper {


	public static Student dtoToEntity(StudentDTO dto) {
		return Student.builder().name(dto.getName()).
				age(dto.getAge())
				.email(dto.getEmail())
				.collegeName(dto.getCollegeName())
				.build();
	}
	
	public static StudentDTO entityToDto(Student s) {
		StudentDTO dto=new StudentDTO();
		dto.setName(s.getName());
		dto.setAge(s.getAge());
		dto.setEmail(s.getEmail());
		dto.setCollegeName(s.getCollegeName());
		return dto;
	}

}
