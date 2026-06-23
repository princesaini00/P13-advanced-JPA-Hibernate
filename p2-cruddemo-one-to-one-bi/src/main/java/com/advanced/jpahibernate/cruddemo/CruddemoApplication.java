package com.advanced.jpahibernate.cruddemo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.advanced.jpahibernate.cruddemo.dao.AppDAO;
import com.advanced.jpahibernate.cruddemo.entity.Instructor;
import com.advanced.jpahibernate.cruddemo.entity.InstructorDetail;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO theAppDAO) {
		return runner -> {
			// createInstructor(theAppDAO);
			// findInstructor(theAppDAO);
			// deleteInstructor(theAppDAO);
			// findInstructorDetail(theAppDAO);
			deleteInstructorDetail(theAppDAO);
		};
	}

	private void deleteInstructorDetail(AppDAO theAppDAO) {
		int theId = 3;
		System.out.println("Deleting Instructor Detail Id: " + theId);
		theAppDAO.deleteInstructorDetailById(theId);
		System.out.println("Instructor Detail Deleted Successfully!!");
	}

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

	private void createInstructor(AppDAO theAppDAO) {
		// create instructor
		Instructor tempInstructor = 
		new Instructor("Toe", "Maid", "toe@gmail.com");

		// create the instructor details
		InstructorDetail tempInstructorDetail = 
		new InstructorDetail("http://www.mylearning.com/youtube", "calisthenics");

		// Associate the objects
		tempInstructor.setInstructorDetail(tempInstructorDetail);

		// save the instructor
		System.out.println("Saving Instructor: " + tempInstructor);
		theAppDAO.save(tempInstructor);

		System.out.println("Done...");
	}

}
