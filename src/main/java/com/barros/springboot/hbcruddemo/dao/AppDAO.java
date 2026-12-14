package com.barros.springboot.hbcruddemo.dao;

import com.barros.springboot.hbcruddemo.entity.Instructor;
import com.barros.springboot.hbcruddemo.entity.InstructorDetail;

public interface AppDAO {

    void save(Instructor instructor);

    Instructor findInstructorById(int theId);

    void deleteInstructorById(int theId);

    InstructorDetail findInstructorDetailById(int theId);

    void deleteInstructorDetailById(int theId);
}
