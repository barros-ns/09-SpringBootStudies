package com.barros.springboot.hbcruddemo.dao;

import com.barros.springboot.hbcruddemo.entity.Instructor;

public interface AppDAO {

    void save(Instructor instructor);

    Instructor findInstructorById(int theId);

    void deleteInstructorById(int theId);
}
