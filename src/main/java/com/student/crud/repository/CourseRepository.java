package com.student.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.student.crud.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
