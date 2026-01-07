package com.klu;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name = "employee")
public class Employee {
    @Id
    private int empid;
    private String empname;
    private String designation;

    public Employee() {}
    public Employee(int empid, String empname, String designation) {
        this.empid = empid;
        this.empname = empname;
        this.designation = designation;
    }
    // Getters and Setters
    public int getId() { return empid; }
    public void setId(int empid) { this.empid = empid; }
    public String getName() { return empname; }
    public void setName(String empname) { this.empname = empname; }
    public String getDept() { return designation; }
    public void setDept(String designation) { this.designation = designation; }
}
