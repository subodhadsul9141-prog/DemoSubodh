package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.InvalidRollNoException;
import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

	
	@Autowired
	private StudentRepository sr;

	@Override
	public void add(Student s) {
		if(s.getRollno()<=0)
			throw new InvalidRollNoException("rollno must be greater than zero");
		sr.save(s);
	}

	@Override
	public List<Student> display() {
		// TODO Auto-generated method stub
		return sr.findAll();
	}

	@Override
	public void delete(int rollno) {
		sr.deleteById(rollno);
		
	}

	@Override
	public Student Updte(int rollno, Student s) {
		// TODO Auto-generated method stub
	
		s.setRollno(rollno);
		return sr.save(s);
	}

}
