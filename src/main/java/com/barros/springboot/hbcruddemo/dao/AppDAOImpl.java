package com.barros.springboot.hbcruddemo.dao;

import com.barros.springboot.hbcruddemo.entity.Course;
import com.barros.springboot.hbcruddemo.entity.Instructor;
import com.barros.springboot.hbcruddemo.entity.InstructorDetail;
import com.barros.springboot.hbcruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class AppDAOImpl implements AppDAO {

    // define field for entity manager

    private EntityManager entityManager;

    // inject entity manager
    // automatically autowires
    public AppDAOImpl(EntityManager entityManager){
        this.entityManager = entityManager;
    }

    @Override
    @Transactional
    public void save(Instructor instructor) {
        entityManager.persist(instructor);
    }

    @Override
    public Instructor findInstructorById(int theId) {
        return entityManager.find(Instructor.class, theId);
    }

    @Override
    @Transactional
    public void deleteInstructorById(int theId) {
        //find instructor
        Instructor tempInstructor = entityManager.find(Instructor.class, theId);

       //get the courses
        List<Course> courses = tempInstructor.getCourses();

        //break associations
        for(Course course : courses){
            course.setInstructor(null);
        }

        //delete it
        entityManager.remove(tempInstructor);
    }

    @Override
    public InstructorDetail findInstructorDetailById(int theId) {

        return entityManager.find(InstructorDetail.class,theId);
    }

    @Override
    @Transactional
    public void deleteInstructorDetailById(int theId) {
        //retrieve instructor
        InstructorDetail tempInstructorDetail = entityManager.find(InstructorDetail.class, theId);

        //remove the associated object reference
        //break bi-directional link
        tempInstructorDetail.getInstructor().setInstructorDetail(null);


        //delete the instructor detail
        entityManager.remove(tempInstructorDetail);
    }

    @Override
    public List<Course> findCourseByInstructorId(int theId) {
        //create query
        TypedQuery<Course> query = entityManager.createQuery
                ("from Course where instructor.id= :data", Course.class);
        query.setParameter("data", theId);

        //execute query
        return query.getResultList();
    }

    @Override
    public Instructor findInstructorByJoinFetch(int theId) {
        TypedQuery<Instructor> query = entityManager.createQuery(
                "select i from Instructor i " +
                        "JOIN FETCH i.courses " +
                        "JOIN FETCH i.instructorDetail " +
                        "where i.id = :data",
                Instructor.class
        );
        query.setParameter("data",theId);


        return query.getSingleResult();
    }

    @Override
    @Transactional
    public Course findCourseById(int theId) {
        return entityManager.find(Course.class,theId);
    }

    @Override
    @Transactional
    public void update(Instructor tempInstructor) {
        entityManager.merge(tempInstructor);
    }

    @Override
    @Transactional
    public void update(Course tempCourse) {
        entityManager.merge(tempCourse);
    }

    @Override
    @Transactional
    public void update(Student student) {
        entityManager.merge(student);
    }

    @Override
    @Transactional
    public void deleteCourseById(int theId) {
        Course course = entityManager.find(Course.class, theId);
        entityManager.remove(course);
    }

    @Override
    @Transactional
    public void save(Course course) {
        entityManager.persist(course);
    }

    @Override
    public Course findCourseAndReviewsByCourseId(int theId) {
        //Create query
        TypedQuery<Course> query = entityManager.createQuery(
                "select c from Course c " +
                        "JOIN FETCH c.reviews " +
                        "where c.id=:data", Course.class);
        query.setParameter("data", theId);
        //execute query

        return query.getSingleResult();
    }

    @Override
    public Course findCourseAndStudentsByCourseId(int theId) {
        //create query
        TypedQuery<Course> query = entityManager.createQuery(
                "select c from Course c " +
                        "JOIN FETCH c.students " +
                        "where c.id = :data", Course.class
        );
        query.setParameter("data", theId);

        //execute query
        return query.getSingleResult();
    }

    @Override
    public Student findStudentAndCourseByStudentId(int theId) {
        TypedQuery<Student> query = entityManager.createQuery(
                "select s from Student s " +
                        "JOIN FETCH s.courses " +
                        "where s.id=:data", Student.class
        );
        query.setParameter("data",theId);

        return query.getSingleResult();
    }

    @Override
    @Transactional
    public void deleteStudentById(int theId) {
        //retrieve student
        Student student = entityManager.find(Student.class, theId);

        if(student != null){
            //get courses
            List<Course> courses = student.getCourses();

            //Break association of all courses for the student
            for(Course course : courses){
                course.getStudents().remove(student);
            }
        }
        //delete stdudent
        entityManager.remove(student);
    }

}
