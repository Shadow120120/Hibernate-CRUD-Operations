package com.example.hibernate_demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name="Student_data")//same name used in table
public class Student {

    @Id
    @Column(name="s_id")//same column name is used while hibernate creates table
    private  int usn;
    @Column(name="s_name")//same column name is used while hibernate creates table
    private String name;
    private String department;

    public int getUsn() {
        return usn;
    }

    public void setUsn(int usn) {
        this.usn = usn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Student{" +
                "usn=" + usn +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}
