package com.project.snowflake.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.snowflake.entity.Student;


@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

	
}
