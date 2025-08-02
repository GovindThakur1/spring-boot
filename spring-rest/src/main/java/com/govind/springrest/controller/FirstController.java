package com.govind.springrest.controller;

import com.govind.springrest.OrderRecord;
import com.govind.springrest.model.Order;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class FirstController {

    @GetMapping("/hello")
    public String sayHello() {
        return "hello from first Controller";
    }


    @GetMapping("/hello-2")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String sayHello2() {
        return "hello 2 from first Controller";
    }

    @PostMapping("/post")
    public String post(@RequestBody String message) {
        return "Request accepted and message is: " + message;
    }

    @PostMapping("/post-order")
    public String postOrder(@RequestBody Order order) {
        return "Request accepted and message is: " + order.toString();
    }


    // using record as the request object
    @PostMapping("/post-order-record")
    public String postRecord(@RequestBody OrderRecord orderRecord) {
        return "Request accepted and message is: " + orderRecord.toString();
    }

    // How to pass a parameter to a specific method

    // 1. path variable
    // it will be like: http://localhost:8080/hello/govind
    @GetMapping("/hello/{name}")
    public String pathVarTest(@PathVariable("name") String name) {
        return "the value = " + name;
    }


    // 2. Request Param
    // it will be like: http://localhost:8080/hello-req?username=govind&val=55
    @GetMapping("/hello-req")
    public String requestParamTest(@RequestParam("username") String name, @RequestParam("val") int num) {
        return "the request param value = " + name + " : " + num;
    }

}
