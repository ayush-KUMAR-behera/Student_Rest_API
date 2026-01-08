package com.ayush.service;

import java.util.List;

import com.ayush.dto.StudentDTO;

public interface StudentService {

	public String createStudent(StudentDTO dto);
	public String updateStudent(Integer id,StudentDTO dto);
	public void deleteStudentById(Integer id);
	public void deleteStudentByEmail(String email);
	public StudentDTO getStudentById(Integer id);
	public List<StudentDTO> getAllStudents();
}
