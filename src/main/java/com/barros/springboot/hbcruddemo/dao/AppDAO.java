package com.barros.springboot.hbcruddemo.dao;

import com.barros.springboot.hbcruddemo.entity.Course;
import com.barros.springboot.hbcruddemo.entity.Instructor;
import com.barros.springboot.hbcruddemo.entity.InstructorDetail;
import com.barros.springboot.hbcruddemo.entity.Student;

import java.util.List;

public interface AppDAO {

    void save(Instructor instructor);

    Instructor findInstructorById(int theId);

    void deleteInstructorById(int theId);

    InstructorDetail findInstructorDetailById(int theId);

    void deleteInstructorDetailById(int theId);

    List<Course> findCourseByInstructorId(int theId);

    Instructor findInstructorByJoinFetch(int theId);

    Course findCourseById(int theId);

    void update(Instructor tempInstructor);

    void update(Course tempCourse);

    void update(Student student);

    void deleteCourseById(int theId);

    void save(Course course);

    Course findCourseAndReviewsByCourseId(int theId);

    Course findCourseAndStudentsByCourseId(int theId);

    Student findStudentAndCourseByStudentId(int theId);

    void deleteStudentById(int theId);

}
