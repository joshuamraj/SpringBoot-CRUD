package com.springboot.springbootCRUD.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.springbootCRUD.model.Student;
import com.springboot.springbootCRUD.repository.StudentRepository;


@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student insertStudent(Student st) {
        return repo.save(st);
    }

    public Student getStudentById(int id) {
        Optional<Student> opt = repo.findById(id);
        return opt.orElse(null);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public void deleteById(int id) {
        repo.deleteById(id);
    }

    public void deleteAll() {
        repo.deleteAll();
    }

    public Student updateStudent(int id, String name, String place) {
        Optional<Student> opt = repo.findById(id);

        if (opt.isPresent()) {
            Student st = opt.get();
            st.setName(name);
            st.setPlace(place);
            return repo.save(st);
        }
        return null;
    }
    
    public List<Student> viewByPlace(String place){
    	return repo.findByPlace(place);
    }
}