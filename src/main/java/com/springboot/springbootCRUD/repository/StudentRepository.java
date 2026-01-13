package com.springboot.springbootCRUD.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.springbootCRUD.model.Student;


@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
	List<Student> findByPlace(String place);

}