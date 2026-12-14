package com.barros.springboot.hbcruddemo;

import com.barros.springboot.hbcruddemo.dao.AppDAO;
import com.barros.springboot.hbcruddemo.entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class HbCruddemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(HbCruddemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO){

        return runner ->{
//            createCourseAndStudents(appDAO);

//            findCoursesAndStudents(appDAO);

//            findStudentsAndCourses(appDAO);

//            addMoreCoursesToStudent(appDAO);

//            deleteCourse(appDAO);

            deleteStudent(appDAO);
        };


    }

    private void deleteStudent(AppDAO appDAO) {
        int theId = 1;

        System.out.println("Deleting student: " + theId);
        appDAO.deleteStudentById(theId);

        System.out.println("Done!!");
    }

    private void addMoreCoursesToStudent(AppDAO appDAO) {
        //Retrieve
        int theId = 2;
        Student student = appDAO.findStudentAndCourseByStudentId(theId);

        //Create Courses
        Course course1 = new Course("How to become a vscode pro player in 1 hour");
        Course course2 = new Course("How to become a visonary in 1 second!!");
        Course course3 = new Course("How to become a billionaire in 30 days");

        //Set courses
        student.addCourse(course1);
        student.addCourse(course2);
        student.addCourse(course3);

        System.out.println("Updating student: " + student);
        System.out.println("Associated Courses " + student.getCourses());

        appDAO.update(student);

        System.out.println("Done!");
    }

    private void findStudentsAndCourses(AppDAO appDAO) {
        int theId = 2;

        Student student = appDAO.findStudentAndCourseByStudentId(theId);

        System.out.println(student);
        System.out.println(student.getCourses());
    }

    private void findCoursesAndStudents(AppDAO appDAO) {
        int theId = 10;

        Course course = appDAO.findCourseAndStudentsByCourseId(theId);

        System.out.println(course);
        System.out.println(course.getStudents());
    }

    private void createCourseAndStudents(AppDAO appDAO) {
        //create course
        Course tempCourse = new Course("How to Java in 30 minutes");

        //create the students
        Student tempStudent1 = new Student("Nicolas", "B", "b@gmail");
        Student tempStudent2 = new Student("Pedro", "H", "b@gmail");
        Student tempStudent3 = new Student("Nas", "n", "b@gmail");


        //add student to the course
        tempCourse.addStudent(tempStudent1);
        tempCourse.addStudent(tempStudent2);
        tempCourse.addStudent(tempStudent3);

        //save the course and associated students
        System.out.println("Saving course: " + tempCourse);
        System.out.println("Saving students: " + tempCourse.getStudents());

        appDAO.save(tempCourse);

        System.out.println("Done!");
    }

    private void deleteCourseAndReviews(AppDAO appDAO) {
        int theId = 11;

        System.out.println("Deleting course id: " + theId);

        appDAO.deleteCourseById(theId);

        System.out.println("Done!");
    }

    private void retrieveCourseAndReviews(AppDAO appDAO) {
        int theId = 11;

        Course course = appDAO.findCourseAndReviewsByCourseId(theId);

        System.out.println(course);
        System.out.println(course.getReviews());
    }

    private void createCourseAndReviews(AppDAO appDAO) {
        //create a course
        Course tempCourse = new Course("How to skate 4 like a pro");

        //add reviews
        tempCourse.addReview(new Review("Love it"));
        tempCourse.addReview(new Review("Great"));
        tempCourse.addReview(new Review("Horrible"));


        //save course
        System.out.println("Saving the course");
        System.out.println(tempCourse);
        System.out.println(tempCourse.getReviews());

        appDAO.save(tempCourse);

        System.out.println("Done!");
    }

    private void deleteCourse(AppDAO appDAO) {
        int theId = 10;

        System.out.println("Deleting course id: " + theId);

        appDAO.deleteCourseById(theId);

        System.out.println("Done!");
    }

    private void updateCourse(AppDAO appDAO) {
        int theId = 10;

        System.out.println("Finding course id: " + theId);
        Course course = appDAO.findCourseById(theId);

        course.setTitle("Master Yoyo Class in 4.5 hours");

        System.out.println("Updating course...");
        appDAO.update(course);

        System.out.println("Done!");
    }

    private void updateInstructor(AppDAO appDAO) {
        int theId = 1;

        System.out.println("Finding instructor id: " + theId);
        Instructor tempInstructor = appDAO.findInstructorById(theId);

        tempInstructor.setLastName("TESTER");

        appDAO.update(tempInstructor);

        System.out.println("Done!");

    }

    private void findInstructorWithCoursesJoinFetch(AppDAO appDAO) {
        int theId = 1;

        //find the instructor
        System.out.println("Finding instructor id: " + theId);

        Instructor tempInstructor = appDAO.findInstructorByJoinFetch(theId);

        //show Instructor
        System.out.println("Instructor: " + tempInstructor);
        System.out.println("Courses: " + tempInstructor.getCourses());
    }

    private void findCoursesForInstructor(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Finding instructor id: " + theId);

        Instructor tempInstructor = appDAO.findInstructorById(theId);

        System.out.println("Instructor: " + tempInstructor);

        //finding courses for instructor
        System.out.println("finding courses for instructor id: " + theId);
        List<Course> courses = appDAO.findCourseByInstructorId(theId);

        //Setting courses to instructor
        tempInstructor.setCourses(courses);
        System.out.println("the associated courses: " + tempInstructor.getCourses());

        System.out.println("Done!!");

    }

    private void findInstructorWithCourses(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Finding instructor id: " + theId);

        Instructor tempInstructor = appDAO.findInstructorById(theId);

        System.out.println("tempInstructor: " + tempInstructor);
        System.out.println("associated courses: " + tempInstructor.getCourses());

        System.out.println("Done!");
    }

    private void createInstructorWithCourses(AppDAO appDAO) {
        // create instructor
        Instructor tempInstructor =
                new Instructor("Bk", "Tklapa", "bicolas@gmail.com");

        // create the instructor details
        InstructorDetail tempInstructorDetail =
                new InstructorDetail
                        ("https://www.youtube.com/channel/UCLkAepWjdylmXSltofFvsYQ",
                        "Music");

        tempInstructor.setInstructorDetail(tempInstructorDetail);

        Course tempCourse1 = new Course("Air guitar - the ultimate guide");
        Course tempCourse2 = new Course("The pinball - the ultimate guide");

        //add courses to instructor
        tempInstructor.add(tempCourse1);
        tempInstructor.add(tempCourse2);

        //save instructor
        //This will also save the courses (because of CascadeType Persist
        System.out.println("Saving instructor: " + tempInstructor);
        System.out.println("The courses: " + tempInstructor.getCourses());
        appDAO.save(tempInstructor);
        System.out.println("Done!!");

    }

    private void deleteInstructorDetail(AppDAO appDAO) {
        int theId =4;

        System.out.println("Deleting instructor detail id: " + theId);

        appDAO.deleteInstructorDetailById(theId);

        System.out.println("Done!");
    }

    private void findInstructorDetail(AppDAO appDAO) {
        int theId = 2;
        System.out.println("Finding InstructorDetail: " + theId + "...");

        InstructorDetail tempInstructorDetail = appDAO.findInstructorDetailById(theId);

        System.out.println("Instructor detail: \n" + tempInstructorDetail);

        System.out.println("Instructor referenced bi-directionally: \n" + tempInstructorDetail.getInstructor());
    }

    private void deleteInstructor(AppDAO appDAO) {
        int theId = 1;
        System.out.println("Deleting instructor: " + theId + "...");
        appDAO.deleteInstructorById(theId);
        System.out.println("Instructor Deleted!");
    }

    private void findInstructor(AppDAO appDAO) {
        int theId = 2;
        System.out.println("Finding isntructor id: " + theId);

        Instructor tempInstructor = appDAO.findInstructorById(theId);

        System.out.println("---------\ntempInstructor: "
                            + tempInstructor
                            + "\n---------");
        System.out.println("the associate instructorDetail only: "
                            + tempInstructor.getInstructorDetail()
                + "\n---------"
        );
    }

    private void createInstructor(AppDAO appDAO) {
        // create instructor
//        Instructor tempInstructor =
//                new Instructor("Nicolas", "Barros", "nisantos@gmail.com");
//
//        // create the instructor details
//        InstructorDetail tempInstructorDetail =
//                new InstructorDetail("https://www.youtube.com/@BKttlapa",
//                                             "Listen to musics");

        // create instructor
        Instructor tempInstructor =
                new Instructor("Nicolas", "Barros", "bicolas@gmail.com");

        // create the instructor details
        InstructorDetail tempInstructorDetail =
                new InstructorDetail("https://www.youtube.com/channel/UCLkAepWjdylmXSltofFvsYQ",
                        "Music");

        tempInstructor.setInstructorDetail(tempInstructorDetail);

        // save the instructor
        //
        // NOTE: this will ALSO save the details object
        // because of CascadeType.ALL
        System.out.println("Saving instructor " + tempInstructor);
        appDAO.save(tempInstructor);
        System.out.println("Done!!");
    }


}
