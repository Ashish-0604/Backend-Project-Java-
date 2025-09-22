package com.example.kpritcurd.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.kpritcurd.entity.Student;
import com.example.kpritcurd.repository.StudentRepo;

@Service
public class StudentService {

	//insert,delete,retrieve,update
	@Autowired
	public StudentRepo srepo;
	
	//inserting data
	public Student addStudent(Student Stud) {
		return srepo.save(Stud);
		
	}
	
	//getting the data from database
	public List<Student> getStudent() {
		return srepo.findAll();
	}
	
	//delete the data from database
	public void deleteStud(int sid) {
		srepo.deleteById(sid);
	}
	
	//update data
		//update Student set edept="HR" where sid=101;
		public Student updateStud(Student Stud) {
			
			Integer sid=Stud.getsid();
			//getsid-->userinput
			//findbyid-->db input
			Student Stud1=srepo.findById(sid).get();
			Stud1.setsname(Stud.getsname());
			Stud1.setsrollno(Stud.getsrollno());
			Stud1.setscollegename(Stud.getscollegename());
			Stud1.setscourse(Stud.getscourse());
			return srepo.save(Stud1);
	
}
}
