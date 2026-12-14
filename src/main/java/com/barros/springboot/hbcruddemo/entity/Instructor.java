package com.barros.springboot.hbcruddemo.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "instructor")
public class Instructor {

    // annotate the class as an entity and map to db table

    // define field

    // annotate the field with db column name

    // ** set up mapping to Instructor Detail entity
    // create constructor

    // generate getter/setter and toString() methods

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "instructor_detail_id")
    private InstructorDetail instructorDetail;

    @OneToMany(
               mappedBy = "instructor",
               fetch = FetchType.EAGER,
               cascade = {CascadeType.DETACH,CascadeType.MERGE,
                       CascadeType.PERSIST,CascadeType.REFRESH}
            )
    private List<Course> courses;

    public Instructor() {
    }

    public Instructor(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public InstructorDetail getInstructorDetail() {
        return instructorDetail;
    }

    public void setInstructorDetail(InstructorDetail instructorDetail) {
        this.instructorDetail = instructorDetail;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    //add convenience methods for bi-directional relationship

    public void add(Course tempCourse){
        if(courses == null){
            courses = new ArrayList<>();
        }

        courses.add(tempCourse); // set course for instructor
        tempCourse.setInstructorId(this); //set instructor for course
    }

    @Override
    public String toString() {
        return "Instructor{" +
                "id=" + id +
                ", \nfirstName='" + firstName + '\'' +
                ", \nlastName='" + lastName + '\'' +
                ", \nemail='" + email + '\'' +
                ", \ninstructorDetail=" + instructorDetail +
                '}';
    }
}
