package com.luv2code.cruddemo;

import com.luv2code.cruddemo.dao.AppDAO;
import com.luv2code.cruddemo.entity.Course;
import com.luv2code.cruddemo.entity.Instructor;
import com.luv2code.cruddemo.entity.InstructorDetail;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(AppDAO appDAO) {
		return runner -> {
			 //createInstructor(appDAO);
			// findInstructor(appDAO);
			// deleteInstructorById(appDAO);
			// findInstructorDetailById(appDAO);
			// deleteInstructorDetail(appDAO);
			//createInstructorWithCouses(appDAO);
			//findInstructorWithCourses(appDAO);
			findCoursesForInstructor(appDAO);
		};
	}

	private void findCoursesForInstructor(AppDAO appDAO) {
		int theId = 3;
		System.out.println("Finding instructor id:"+theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);

		System.out.println("tempInstructor: "+tempInstructor);

		//find courses for instructor
		System.out.println("Finding course for instructor id: "+ theId);

		List<Course> courses = appDAO.findCoursesByInstructorId(theId);

		// associate the objects
		tempInstructor.setCourses(courses);

		System.out.println("the associated courses: "+tempInstructor.getCourses());

		System.out.println("Done!");
	}

	private void findInstructorWithCourses(AppDAO appDAO) {

		int theId = 2;
		System.out.println("Finding instructor id:"+theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);

		System.out.println("tempInstructor: "+tempInstructor);
		System.out.println("the associated courses: "+tempInstructor.getCourses());


	}

	private void createInstructorWithCouses(AppDAO appDAO) {
		Instructor tempInstructor = new Instructor("quang","hung","quanghung03@gmail.com");

		InstructorDetail tempInstructorDetail = new InstructorDetail("http://www.quanghung.com/youtube","bia");

		tempInstructor.setInstructorDetail(tempInstructorDetail);


		//create some courses
		Course tempCouse1 = new Course("lap trinh huong doi tuong");
		Course tempCouse2 = new Course("lap trinh python");
		Course tempCouse3 = new Course("lap trinh php");

		tempInstructor.add(tempCouse1);
		tempInstructor.add(tempCouse2);
		tempInstructor.add(tempCouse3);

		//save the instructor
		System.out.println("Saving instructor: "+ tempInstructor);
		System.out.println("the courses "+tempInstructor.getCourses());
		appDAO.save(tempInstructor);
		System.out.println("done!");


	}

	private void deleteInstructorDetail(AppDAO appDAO) {
		int theId = 4;
		System.out.println("Deleting instructor detail id: "+theId);

		appDAO.deleteInstructorDetailById(theId);
		System.out.println("Done!");
	}

	private void findInstructorDetailById(AppDAO appDAO) {
		int theId = 2;
		InstructorDetail tempInstructorDetail = appDAO.findInstructorDetailById(theId);

		System.out.println("tempInstructorDetail: "+tempInstructorDetail);

		System.out.println("the associated instructor: "+tempInstructorDetail.getInstructor());

		System.out.println("Done!");
	}

	private void deleteInstructorById(AppDAO appDAO) {
		int theId = 1;
		System.out.println("Deleting instructor id: "+theId);
		appDAO.deleteInstructorById(theId);
		System.out.println("Done!");
	}

	private void findInstructor(AppDAO appDAO) {
		int theId = 2;
		System.out.println("Finding instructor id: "+theId);

		Instructor tempInstructor = appDAO.findInstructorById(theId);
		System.out.println("tempInstructor: "+tempInstructor);
		System.out.println("the associated instructorDetail only: "+ tempInstructor.getInstructorDetail());
	}

	private void createInstructor(AppDAO appDAO) {
		/*Instructor tempInstructor = new Instructor("Hoai","Nam","hnam197003@gmail.com");

		InstructorDetail tempInstructorDetail = new InstructorDetail("http://www.hnam.com/youtube","game");

		*/
		Instructor tempInstructor = new Instructor("Ba","Luong","baluong03@gmail.com");

		InstructorDetail tempInstructorDetail = new InstructorDetail("http://www.baluong.com/youtube","tiktok");

		tempInstructor.setInstructorDetail(tempInstructorDetail);

		System.out.println("Saving instructor: "+tempInstructor);
		appDAO.save(tempInstructor);

		System.out.println("Done");

	}
}
