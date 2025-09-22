package com.example.kpritcurd.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.kpritcurd.entity.Student;
import com.example.kpritcurd.service.StudentService;

//controller class communicates with postman
//execution flow
//postman->controller->service->repository->database
@RestController
//@CrossOrigin(allowedHeaders="*",origins="*")
@CrossOrigin(origins = "http://localhost:4200")


public class StudController {

	@Autowired
	public StudentService Sser;
	
	//insert
	@PostMapping("/addStud")
	public Student addStud(@RequestBody Student Stud) {
		return Sser.addStudent(Stud);
	}
	
	
	//Get
		@GetMapping("/getStud")
		public List<Student> getStud() {
			return Sser.getStudent();
		}
	
		//delete
				@DeleteMapping("/deleteStud/{sid}")
				public void deleteStud(@PathVariable int sid) {
					 Sser.deleteStud(sid);
				}
				
				@PutMapping("/updateStud")
				  public Student updateStudent(@RequestBody Student Stud) {
					
					return Sser.updateStud(Stud);
	
}
				
}
