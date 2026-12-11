package com.barros.springboot.hbcruddemo;

import com.barros.springboot.hbcruddemo.dao.AppDAO;
import com.barros.springboot.hbcruddemo.entity.Instructor;
import com.barros.springboot.hbcruddemo.entity.InstructorDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HbCruddemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(HbCruddemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(AppDAO appDAO){

        return runner ->{
            createInstructor(appDAO);
        };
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
                new Instructor("Malu", "Amorim", "balu@gmail.com");

        // create the instructor details
        InstructorDetail tempInstructorDetail =
                new InstructorDetail("https://www.youtube.com/channel/UCLkAepWjdylmXSltofFvsYQ",
                        "Maybe Pharmacy");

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
