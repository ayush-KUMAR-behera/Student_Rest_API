package com.ayush.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ayush.dto.StudentDTO;
import com.ayush.entity.Student;
import com.ayush.exception.StudentAlreadyExistException;
import com.ayush.exception.StudentNotFoundException;
import com.ayush.mapper.StudentMapper;
import com.ayush.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentImplemention implements StudentService {
	
	private final StudentRepository repo;
	private final StudentMapper mapper;

	@Override
	public String createStudent(StudentDTO dto) {
		if(repo.existsByEmail(dto.getEmail())) {
			throw new StudentAlreadyExistException("Student Already exist with this email:"+dto.getEmail());
		}
		
		Student student=mapper.dtoToEntity(dto);
		repo.save(student);
		return "SudentCreated with eamil:"+dto.getEmail();
	}

	@Override
	public String updateStudent(Integer id, StudentDTO dto) {
		
		Student student=repo.findById(id).orElseThrow(()-> new StudentNotFoundException("Student not found with id:"+id));
		student.setCollegeName(dto.getCollegeName());
		student.setAge(dto.getAge());
		student.setEmail(dto.getEmail());
		student.setName(dto.getName());
		repo.save(student);
		
		return "StudentUpdate Successfully with email:"+dto.getEmail();
	}

	@Override
	public void deleteStudentById(Integer id) {
		Optional<Student> opt=repo.findById(id);
		if(opt.isEmpty()) {
			throw new StudentNotFoundException("Student Not found with id:"+id);
		}
		Student student=opt.get();
		student.setActive(false);
		repo.save(student);
	}

	@Override
	public void deleteStudentByEmail(String email) {
		if(repo.existsByEmail(email)) {
			Student s=repo.findByEmail(email);
			s.setActive(false);
			repo.save(s);
		}
		
	}

	@Override
	public StudentDTO getStudentById(Integer id) {
		Optional<Student> opt=repo.findById(id);
		if(opt.isEmpty()) {
			throw new StudentNotFoundException("Student not found with this id:"+id);
		}
		Student std=opt.get();
		StudentDTO dto=mapper.entityToDto(std);
		return dto;
	}

	@Override
	public List<StudentDTO> getAllStudents() {
			List<Student> student=repo.findByIsActiveTrue();
			List<StudentDTO> dtolist=new ArrayList<StudentDTO>();
			for(Student s:student) {
				dtolist.add(mapper.entityToDto(s));
			}
		return dtolist;	
	}
	
}


