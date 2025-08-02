package com.govind.example.config;

import com.govind.example.MyFirstClass;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@Profile("dev") // all these configurations will be available only for dev
public class ApplicationConfig {


    @Bean
//    @Qualifier("bean1")
//    @Profile("test")
    public MyFirstClass myFirstClass() {
        return new MyFirstClass("first bean");
    }

    @Bean
//    @Qualifier("bean2")
//    @Profile("dev")
    public MyFirstClass mySecondBean() {
        return new MyFirstClass("second bean");
    }

    @Bean
//    @Primary
//    @Profile("custom")
    public MyFirstClass myThirdBean() {
        return new MyFirstClass("third bean");
    }

}
