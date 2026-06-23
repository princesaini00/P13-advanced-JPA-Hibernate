package com.advanced.jpahibernate.cruddemo;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.advanced.jpahibernate.cruddemo.dao.AppDAO;
import com.advanced.jpahibernate.cruddemo.entity.Course;
import com.advanced.jpahibernate.cruddemo.entity.Student;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO theAppDAO) {
		return runner -> {
			// createCourseAndStudents(theAppDAO);
			// findCourseAndStudents(theAppDAO);
			// findStudentAndCourses(theAppDAO);
			// addMoreCoursesForStudent(theAppDAO);
			// deleteCourse(theAppDAO);
			deleteStudent(theAppDAO);
		};
	
	}

	private void deleteStudent(AppDAO theAppDAO) {
		int theId = 3;
		System.out.println("Deleting Student Id: " + theId);
		theAppDAO.deleteStudentById(theId);
		System.out.println("Deleted Successfully...");
	}

	// private void deleteCourse(AppDAO theAppDAO) {
	// 	int theId = 12;
	// 	System.out.println("Deleting Course Id: " + theId);
	// 	theAppDAO.deleteCourseById(theId);
	// 	System.out.println("Deleted Successfully...");
	// }

	// private void addMoreCoursesForStudent(AppDAO theAppDAO) {
	// 	int theId = 2;

	// 	System.out.println("Looking for Student Id: " + theId);
	// 	Student tempStudent = theAppDAO.findStudentAndCoursesByStudentId(theId);
		
	// 	tempStudent.addCourse(new Course("How to have Fun"));
	// 	tempStudent.addCourse(new Course("How not to Learn"));

	// 	System.out.println("Updating student: " + tempStudent);
	// 	System.out.println("Asso. courses: " + tempStudent.getCourses());

	// 	theAppDAO.update(tempStudent);
		
	// 	System.out.println("Done..");
	// }

	

	// private void findStudentAndCourses(AppDAO theAppDAO) {
	// 	int theId = 2;

	// 	System.out.println("Retrieving Student Id: " + theId);

	// 	Student tempStudent = theAppDAO.findStudentAndCoursesByStudentId(theId);

	// 	System.out.println("Student retrieved: " + tempStudent);
	// 	System.out.println("Associated Courses: " + tempStudent.getCourses());
	// 	System.out.println("Done...");
	// }

	// private void findCourseAndStudents(AppDAO theAppDAO) {
	// 	int theId = 10;

	// 	System.out.println("Retrieving Course Id: " + theId);

	// 	Course tempCourse = theAppDAO.findCourseAndStudentsByCourseId(theId);

	// 	System.out.println("Course retrieved: " + tempCourse);
	// 	System.out.println("Associated Students: " + tempCourse.getStudents());
	// 	System.out.println("Done...");
	// }

	// private void createCourseAndStudents(AppDAO theAppDAO) {
	// 	// create the course
	// 	Course tempCourse = new Course("Time to Rise Again");

	// 	// create the students
	// 	Student s1 = new Student("Hem", "Burger", "hem@gmail.com");
	// 	Student s2 = new Student("Vue", "Tom", "vue@gmail.com");
	// 	Student s3 = new Student("Lemmy", "Mens", "lemmy@gmail.com");

	// 	// add students to course
	// 	tempCourse.addStudent(s1);
	// 	tempCourse.addStudent(s2);
	// 	tempCourse.addStudent(s3);

	// 	System.out.println("New Course: " + tempCourse);
	// 	System.out.println("Associated students: " + tempCourse.getStudents());

	// 	theAppDAO.save(tempCourse);
	// 	System.out.println("Done...");
	// }

	// private void deleteCourseAndReview(AppDAO theAppDAO) {
	// 	int theId = 10;
	// 	System.out.println("Deleting Course Id: " + theId);
	// 	theAppDAO.deleteCourseById(theId);
	// 	System.out.println("Done...");
	// }

	// private void retrieveCourseAndReviews(AppDAO theAppDAO) {
	// 	int theId = 10;

	// 	System.out.println("Retrieving Course Id: " + theId);

	// 	Course tempCourse = theAppDAO.findCourseAndReviewsByCourseId(theId);

	// 	System.out.println("Course retrieved: " + tempCourse);
	// 	System.out.println("Associated Reviews: " + tempCourse.getReviews());
	// 	System.out.println("Done...");
	// }

	// private void createCourseAndReviews(AppDAO theAppDAO) {
	// 	// Create a course
	// 	Course course = new Course("Master All");

	// 	// Add reviews
	// 	course.addReview(new Review("Brillant Man."));
	// 	course.addReview(new Review("Wasted money..."));
	// 	course.addReview(new Review("I'm happy, i took it."));

	// 	System.out.println("Saving the course...");
	// 	System.out.println(course);
	// 	System.err.println(course.getReviews());

	// 	theAppDAO.save(course);

	// 	System.out.println("Done...");
	// }


	// private void updateCourse(AppDAO theAppDAO) {
	// 	int theId = 11;
	// 	System.out.println("Looking for Course Id: " + theId);
	// 	Course theCourse = theAppDAO.findCourseById(theId);

	// 	System.out.println("Updating Course Id: " + theId);
	// 	theCourse.setTitle("Have Fun");
	// 	theAppDAO.update(theCourse);
	// 	System.out.println("Done..");
	// }

	// private void updateInstructor(AppDAO theAppDAO) {
	// 	int theId = 1;
	// 	System.out.println("Looking for Instructor Id: " + theId);
	// 	Instructor theInstructor = theAppDAO.findInstructorById(theId);

	// 	System.out.println("Updating Instructor Id: " + theId);
	// 	theInstructor.setLastName("Megha");
	// 	theAppDAO.update(theInstructor);
	// 	System.out.println("Done..");
	// }

	// private void findInstructorWithCoursesJoinFetch(AppDAO theAppDAO) {
	// 	int theId = 1;
	// 	System.out.println("Looking for Instructor Id: " + theId);
	// 	Instructor instructor = theAppDAO.findInstructorByIdJoinFetch(theId);
	// 	System.out.println("Instructor Found: " + instructor);
	// 	System.out.println("Associated Courses: " + instructor.getCourses());
	// 	System.out.println("Done...");
	// }

	// private void findCoursesForInstructor(AppDAO theAppDAO) {
	// 	int theId = 1;
	// 	System.out.println("Looking for Instructor Id: " + theId);
	// 	Instructor theInstructor = theAppDAO.findInstructorById(theId);
	// 	System.out.println("Instructor Found: " + theInstructor);
	// 	// find courses using id
	// 	List<Course> courses = theAppDAO.findCoursesByInstructorId(theId);
	// 	theInstructor.setCourses(courses);
	// 	System.out.println("List of Courses: " + theInstructor.getCourses());
	// 	System.out.println("Done...");
	// }

	// private void findInstructorWithCourses(AppDAO theAppDAO) {
	// 	int theId = 1;
	// 	System.out.println("Looking for Instructor Id: " + theId);
	// 	Instructor theInstructor = theAppDAO.findInstructorById(theId);
	// 	System.out.println("Instructor Found: " + theInstructor);
	// 	System.out.println("Associated Courses: " + theInstructor.getCourses());
	// 	System.out.println("Done...");
	// }

	// private void createInstructorWithCourses(AppDAO theAppDAO) {
	// 	// create instructor
	// 	Instructor tempInstructor = 
	// 	new Instructor("Lucifer", "King", "king@gmail.com");

	// 	// create the instructor details
	// 	InstructorDetail tempInstructorDetail = 
	// 	new InstructorDetail("http://www.kingofhell.com/youtube", "Play Kill");

	// 	// Associate the objects
	// 	tempInstructor.setInstructorDetail(tempInstructorDetail);

	// 	// create some courses
	// 	Course tempCourse1 = new Course("Master Play");
	// 	Course tempCourse2 = new Course("Master Kill");

	// 	// add courses to instructor
	// 	tempInstructor.add(tempCourse1);
	// 	tempInstructor.add(tempCourse2);

	// 	// save the instructor, will save courses and details both due to cascading
	// 	System.out.println("Saving Instructor: " + tempInstructor);
	// 	System.out.println("The Courses: " + tempInstructor.getCourses());
	// 	theAppDAO.save(tempInstructor);

	// 	System.out.println("Done...");
	// }

	// private void deleteInstructorDetail(AppDAO theAppDAO) {
	// 	int theId = 3;
	// 	System.out.println("Deleting Instructor Detail Id: " + theId);
	// 	theAppDAO.deleteInstructorDetailById(theId);
	// 	System.out.println("Instructor Detail Deleted Successfully!!");
	// }

	// private void findInstructorDetail(AppDAO theAppDAO) {
	// 	int theId = 2;
	// 	System.out.println("Looking for Instructor Detail Id: " + theId);
	// 	InstructorDetail tempInstructorDetail = theAppDAO.findInstructorDetailById(theId);
	// 	System.out.println("Instructor Detail found: " + tempInstructorDetail);
	// 	System.out.println("Associated Instructor: " + tempInstructorDetail.getInstructorn());
	// }

	// private void deleteInstructor(AppDAO theAppDAO) {
	// 	int theId = 1;
	// 	System.out.println("Deleting Instructor Id: " + theId);
	// 	theAppDAO.deleteInstructorById(theId);
	// 	System.out.println("Deleted Successfully!!");
	// }

	// private void findInstructor(AppDAO theAppDAO) {
	// 	int theId = 2;

	// 	System.out.println("Finding the instructor with Id: " + theId);
	// 	Instructor theInstructor = theAppDAO.findInstructorById(theId);

	// 	System.out.println("Instructor Found: " + theInstructor);
	// 	System.out.println("Associated Instructor Details: " + theInstructor.getInstructorDetail());
	// }

	// private void createInstructor(AppDAO theAppDAO) {
	// 	// create instructor
	// 	Instructor tempInstructor = 
	// 	new Instructor("Toe", "Maid", "toe@gmail.com");

	// 	// create the instructor details
	// 	InstructorDetail tempInstructorDetail = 
	// 	new InstructorDetail("http://www.mylearning.com/youtube", "calisthenics");

	// 	// Associate the objects
	// 	tempInstructor.setInstructorDetail(tempInstructorDetail);

	// 	// save the instructor
	// 	System.out.println("Saving Instructor: " + tempInstructor);
	// 	theAppDAO.save(tempInstructor);

	// 	System.out.println("Done...");
	// }

}
