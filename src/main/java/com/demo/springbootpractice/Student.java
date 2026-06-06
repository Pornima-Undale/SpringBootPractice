package com.demo.springbootpractice;

public class Student {
    private int Id;
    private String name;

    public Student(int Id, String name){
        this.Id=Id;
        this.name=name;
    }

    public int getId(){
        return Id;
    }

    public String getName(){
        return name;
    }
}
