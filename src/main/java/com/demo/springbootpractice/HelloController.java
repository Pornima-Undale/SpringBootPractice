package com.demo.springbootpractice;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String Hello(){
        return "Hello Spring boot!";
    }

    @GetMapping("/Welcome")
    public String welcome(){
        return "Welcome to Spring Boot!";
    }

    @GetMapping("/add")
    public int add(@RequestParam int a,
                   @RequestParam int b){
        return a+b;
    }

    @GetMapping("/greet/{name}")
        public String greet(@PathVariable String name){
            return "Hello "+ name;

    }

    @GetMapping("/student")
    public Student getStudent() {
        return new Student(1, "Rahul");
    }

    @GetMapping("/students")
    public List<Student> getStudents(){
        return List.of(
                new Student(1, "Pornima"),
                new Student(2,"Sujal"),
                new Student(3,"Aditya")
        );
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        return List.of(
          new Employee(1,"Pornima"),
          new Employee(2,"Sujal"),
          new Employee(3,"Aditya")
        );
    }
}
