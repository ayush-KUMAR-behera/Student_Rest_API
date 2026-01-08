package com.ayush.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ayush.dto.StudentDTO;
import com.ayush.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/std")
@RequiredArgsConstructor
@Tag( name = "Student Controller",description = "All Students CRUD API")
public class StudentController {

   
	private final StudentService imp;

    
	@Operation(summary = "Create new Student")
	@PostMapping
	public ResponseEntity<String> createStudent(@Valid @RequestBody StudentDTO dto){
		String msg=imp.createStudent(dto);
		return new ResponseEntity<>(msg,HttpStatus.CREATED);
	}
	
	@Operation(summary = "Update Student")
	@PutMapping("/{id}")
	public ResponseEntity<String> updateStudent(@PathVariable Integer id,@Valid @RequestBody StudentDTO dto){
		String msg=imp.updateStudent(id, dto);
		return new ResponseEntity<>(msg,HttpStatus.OK);
	}
	
	@Operation(summary = "Get Student by Id")
	@GetMapping("/{id}")
	public ResponseEntity<StudentDTO> getStudentById(@PathVariable Integer id){
		StudentDTO dto=imp.getStudentById(id);
		return new ResponseEntity<>(dto,HttpStatus.OK);
	}

	
	@Operation(summary = "Get All Students")
	@GetMapping
	public ResponseEntity<List<StudentDTO>> getAllStudents(){
		List<StudentDTO> dto=imp.getAllStudents();
		return new ResponseEntity<>(dto,HttpStatus.OK);
	}
	
	@Operation(summary = "Delete Student by id")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable Integer id){
		imp.deleteStudentById(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		
	}
	
	@Operation(summary = "Delete Student by email")
	@DeleteMapping
	public ResponseEntity<Void> getStudentByEmail(@RequestParam String email){
		imp.deleteStudentByEmail(email);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
	
}
