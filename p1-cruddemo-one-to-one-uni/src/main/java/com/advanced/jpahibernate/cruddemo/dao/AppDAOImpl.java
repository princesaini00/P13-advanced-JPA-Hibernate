package com.advanced.jpahibernate.cruddemo.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.advanced.jpahibernate.cruddemo.entity.Instructor;

import jakarta.persistence.EntityManager;

@Repository
public class AppDAOImpl implements AppDAO{

    // define and inject entity manager
    private EntityManager theEntityManager;

    @Autowired
    public AppDAOImpl(EntityManager theEntityManager) {
        this.theEntityManager = theEntityManager;
    }

    @Override
    @Transactional
    public void save(Instructor theInstructor) {
        theEntityManager.persist(theInstructor);
    }

    @Override
    public Instructor findInstructorById(int theId) {
        Instructor theInstructor = theEntityManager.find(Instructor.class, theId);
        return theInstructor;
    }

    @Override
    @Transactional 
    public void deleteInstructorById(int theId) {
        Instructor theInstructor = theEntityManager.find(Instructor.class, theId);
        theEntityManager.remove(theInstructor);
    }

}
