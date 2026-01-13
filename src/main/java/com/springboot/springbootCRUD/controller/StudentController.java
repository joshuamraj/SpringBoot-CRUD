package com.springboot.springbootCRUD.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.springboot.springbootCRUD.model.Student;
import com.springboot.springbootCRUD.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/insert")
    public Student insert(@RequestBody Student st) {
        return service.insertStudent(st);
    }

    @GetMapping("/viewById/{id}")
    public Student viewById(@PathVariable int id) {
        return service.getStudentById(id);
    }

    @GetMapping("/viewAll")
    public List<Student> viewAll() {
        return service.getAllStudents();
    }

    @PutMapping("/update")
    public Student updateStudent(
            @RequestParam int id,
            @RequestParam String name,
            @RequestParam String place) {

        return service.updateStudent(id, name, place);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable int id) {
        service.deleteById(id);
        return "Student deleted with id: " + id;
    }

    @DeleteMapping("/deleteAll")
    public String deleteAll() {
        service.deleteAll();
        return "All students deleted";
    }
//    @GetMapping("/viewplace/{place}")
//    @ResponseBody
//    public List<Student> viewpl(@PathVariable String place){
//    	return service.viewByPlace(place);
//    }
    	
    @GetMapping("/viewplace/{place}")
    @ResponseBody
    public ResponseEntity<List<Student>> viewpl(@PathVariable String place){
    	List<Student> st1=service.viewByPlace(place);
    	if(st1!=null) {
    		return ResponseEntity.ok(st1);
    	}
    	else {
    		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    	}
    		
    		
    		
    		
    	
    	
    }
    
    }
