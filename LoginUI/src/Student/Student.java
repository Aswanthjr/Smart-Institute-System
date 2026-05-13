/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Student;

import java.time.LocalDate;

/**
 *
 * @author admin
 */
public class Student {

    private int id;
    private String studentId;
    private String name;
    private String gender;
    private LocalDate dob;
    private int age;
    private String phone;
    private String whatsapp;
    private String email;
    private String address;
    private String qualification;
    private String college;
    private String department;
    private int passingYear;
    private String courseId;
    private String batchCode;
    private LocalDate joinDate;

    public Student(String studentId, String name, String gender, LocalDate dob,
                   int age, String phone, String whatsapp, String email, String address,
                   String qualification, String college, String department, int passingYear,
                   String courseId, String batchCode, LocalDate joinDate) {


        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.dob = dob;
        this.age = age;
        this.phone = phone;
        this.whatsapp = whatsapp;
        this.email = email;
        this.address = address;
        this.qualification = qualification;
        this.college = college;
        this.department = department;
        this.passingYear = passingYear;
        this.courseId = courseId;
        this.batchCode = batchCode;
        this.joinDate = joinDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getPassingYear() {
        return passingYear;
    }

    public void setPassingYear(int passingYear) {
        this.passingYear = passingYear;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getBatchCode() {
        return batchCode;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }


    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    public Student() {
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", studentId=" + studentId + ", name=" + name + ", gender=" + gender + ", dob=" + dob + ", age=" + age + ", phone=" + phone + ", whatsapp=" + whatsapp + ", email=" + email + ", address=" + address + ", qualification=" + qualification + ", college=" + college + ", department=" + department + ", passingYear=" + passingYear + ", courseId=" + courseId + ", batchCode=" + batchCode + ", joinDate=" + joinDate + '}';
    }
    
    
    
}
