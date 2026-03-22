package ik.vish.interview;

import ik.vish.interview.component.MyClass;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InterviewApplication {

    public static void main(String[] args) {
        SpringApplication.run(InterviewApplication.class, args);
    }


    @Bean
    public MyClass myClass() {
        return new MyClass();
    }
}
