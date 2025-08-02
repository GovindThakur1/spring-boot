package com.govind.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Collections;

@SpringBootApplication
public class ExampleApplication {

    public static void main(String[] args) {

        var app = new SpringApplication(ExampleApplication.class);
        app.setDefaultProperties(Collections.singletonMap("spring.profiles.active", "dev"));
        var context = app.run(args);

//        ApplicationContext context = SpringApplication.run(ExampleApplication.class, args);

//        MyFirstClass myFirstClass = context.getBean("myFirstClass", MyFirstClass.class);
        // below will work too
//        MyFirstClass myFirstClass = context.getBean(MyFirstClass.class); // this will also work

//        MyFirstClass myFirstClass = context.getBean("myBean", MyFirstClass.class);
//        System.out.println(myFirstClass.hello());


        MyFirstService myFirstService = context.getBean(MyFirstService.class);





        System.out.println(myFirstService.tellStory());
        System.out.println(myFirstService.getJavaVersion());
        System.out.println(myFirstService.getOsName());
        System.out.println(myFirstService.readProperty());

        System.out.println(myFirstService);

    }

//    @Bean
//    public MyFirstClass myFirstClass() {
//        return new MyFirstClass();
//    }

}
