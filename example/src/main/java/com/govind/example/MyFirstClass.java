package com.govind.example;

import org.springframework.stereotype.Component;

//@Component
public class MyFirstClass {

    private String myVar;


    public MyFirstClass(String myVar) {
        this.myVar = myVar;
    }

    public String hello() {
        return "hello from first class ==> myVar = " + myVar;
    }
}
