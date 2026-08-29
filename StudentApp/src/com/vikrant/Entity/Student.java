package com.vikrant.Entity;

public class Student {

    int id;
    String name;
    String city;
    int age;

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", city=" + city + ", age=" + age + ", getId()=" + getId()
                + ", getName()=" + getName() + ", getCity()=" + getCity() + ", getAge()=" + getAge() + ", getClass()="
                + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
    }

    public Student(int id, String name, String city, int age) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getAge() {
        return age;
    }

}
