package com.example.meetingattendence;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyApplication {

    @RequestMapping("/")
    String home() {
        return "Hello World";
    }


}
