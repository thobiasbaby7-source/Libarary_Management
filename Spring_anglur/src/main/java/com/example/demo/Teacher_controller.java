package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin(origins = "http://localhost:4200")
public class Teacher_controller{
	@Autowired
	private Teacher_repo repo;
	
	@GetMapping
	public List<Teacher> getAll(){
		return repo.findAll();
		
	}
	@PostMapping
	public Teacher addTeacher(@RequestBody Teacher teacher) {
		return repo.save(teacher);
		
	}
	
	@PutMapping("/{id}")
	public Teacher updateTeacher(@PathVariable Long id,@RequestBody Teacher teacher) {
		teacher.setId(id);
		return repo.save(teacher);
		
	}
	
	@DeleteMapping("/{id}")
	public void deleteTeacher(@PathVariable Long id) {
		repo.deleteById(id);
		
	}
}
	
	
