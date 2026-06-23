package com.advanced.jpahibernate.cruddemo.dao;

import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.advanced.jpahibernate.cruddemo.entity.Course;
import com.advanced.jpahibernate.cruddemo.entity.Instructor;
import com.advanced.jpahibernate.cruddemo.entity.InstructorDetail;
import com.advanced.jpahibernate.cruddemo.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class AppDAOImpl implements AppDAO{

    // define and inject entity manager
    private EntityManager theEntityManager;

    // @Autowired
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
        // Before deleting, first remove this instr. from all courses to avoid error (constraint violation)
        List<Course> courses = theInstructor.getCourses();
        for(Course tempCourse : courses) {
            tempCourse.setInstructor(null);
        }
        theEntityManager.remove(theInstructor);
    }

    @Override
    public InstructorDetail findInstructorDetailById(int theId) {
        InstructorDetail theDetails = theEntityManager.find(InstructorDetail.class, theId);
        return theDetails;
    }

    @Override
    @Transactional
    public void deleteInstructorDetailById(int theId) {
        InstructorDetail theInstructorDetail = theEntityManager.find(InstructorDetail.class, theId);
        // to remove link between both, as delete is not cascaded, so instructor for this have null
        theInstructorDetail.getInstructor().setInstructorDetail(null);
        theEntityManager.remove(theInstructorDetail);
    }

    @Override
    public List<Course> findCoursesByInstructorId(int theId) {
    
        // create query for finding 
        TypedQuery<Course> query = theEntityManager.createQuery(
            "FROM Course WHERE instructor.id=:data", Course.class
        );

        query.setParameter("data", theId);

        // execute the query
        List<Course> courses = query.getResultList();

        return courses;
    }

    @Override
    public Instructor findInstructorByIdJoinFetch(int theId) {
        TypedQuery<Instructor> query = theEntityManager.createQuery(
            "SELECT i FROM Instructor i " + 
            "JOIN FETCH i.courses " + 
            "JOIN FETCH i.instructorDetail " +
            "WHERE i.id=:data", Instructor.class
        );

        query.setParameter("data", theId);

        Instructor tempInstructor = query.getSingleResult();
        return tempInstructor;
    }

    @Override
    @Transactional
    public void update(Instructor tempInstructor) {
        theEntityManager.merge(tempInstructor);
    }

    @Override
    public Course findCourseById(int theId) {
        return theEntityManager.find(Course.class, theId);
    }

    @Override
    @Transactional
    public void update(Course tempCourse) {
        theEntityManager.merge(tempCourse);
    }

    @Override
    @Transactional
    public void deleteCourseById(int theId) {
        // find course
        Course tempCourse = theEntityManager.find(Course.class, theId);
        theEntityManager.remove(tempCourse);
    }

    @Override
    @Transactional
    public void save(Course theCourse) {
        theEntityManager.persist(theCourse);
    }

    @Override
    public Course findCourseAndReviewsByCourseId(int theId) {
        // create query
        TypedQuery<Course> query = theEntityManager.createQuery(
            "select c from Course c " +
            "JOIN FETCH c.reviews " +
            "where c.id=:data", Course.class);

        query.setParameter("data", theId);
        // execute query
        Course tempCourse = query.getSingleResult();

        return tempCourse;
    }

    @Override
    public Course findCourseAndStudentsByCourseId(int theId) {
        // create query
        TypedQuery<Course> query = theEntityManager.createQuery(
            "select c from Course c " +
            "JOIN FETCH c.students " +
            "where c.id=:data", Course.class);

        query.setParameter("data", theId);
        // execute query
        Course tempCourse = query.getSingleResult();

        return tempCourse;
    }

    @Override
    public Student findStudentAndCoursesByStudentId(int theId) {
        // create query
        TypedQuery<Student> query = theEntityManager.createQuery(
            "select s from Student s " +
            "JOIN FETCH s.courses " +
            "where s.id=:data", Student.class);

        query.setParameter("data", theId);
        // execute query
        Student tempStudent = query.getSingleResult();

        return tempStudent;
    }

    @Override
    @Transactional
    public void update(Student tempStudent) {
        theEntityManager.merge(tempStudent);
    }

    @Override
    @Transactional
    public void deleteStudentById(int theId) {
        Student tempStudent = theEntityManager.find(Student.class, theId);
        if(tempStudent != null) {
            // get list of courses
            List<Course> courses = tempStudent.getCourses();

            // break association between each course and that student
            for(Course tempCourse : courses) {
                tempCourse.getStudents().remove(tempStudent);
            }

            // delete the student
            theEntityManager.remove(tempStudent);
        }
    }
}
