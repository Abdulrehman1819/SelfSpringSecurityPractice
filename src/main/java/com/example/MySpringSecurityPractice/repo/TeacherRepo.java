package com.example.MySpringSecurityPractice.repo;

import com.example.MySpringSecurityPractice.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepo extends JpaRepository<Teacher,Integer> {
    Teacher findUserByName(String name);
}
