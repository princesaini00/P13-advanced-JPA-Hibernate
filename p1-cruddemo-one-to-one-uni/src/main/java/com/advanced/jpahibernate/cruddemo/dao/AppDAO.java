package com.advanced.jpahibernate.cruddemo.dao;

import com.advanced.jpahibernate.cruddemo.entity.Instructor;

public interface AppDAO {

    void save(Instructor theInstructor);

    Instructor findInstructorById(int theId);

    void deleteInstructorById(int theId);
}
