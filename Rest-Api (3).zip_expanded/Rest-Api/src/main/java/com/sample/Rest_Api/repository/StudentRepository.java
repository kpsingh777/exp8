package com.sample.Rest_Api.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.sample.Rest_Api.model.Student;



public interface StudentRepository extends JpaRepository<Student, Integer> {

}