/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Batches;

import java.time.LocalDate;

/**
 *
 * @author admin
 */
public class BatchModel {
    
    private int id;
    private String batchCode;
    private String courseId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String classDays;
    private String classTime;
    private String classMode;
    private int duration;
    private String faculty;
    private int maxStudents;
    private String status;

    public BatchModel(int id, String batchCode, String courseId, LocalDate startDate,
                 String classTime, String faculty, String status) {

        this.id = id;
        this.batchCode = batchCode;
        this.courseId = courseId;
        this.startDate = startDate;
        this.classTime = classTime;
        this.faculty = faculty;
        this.status = status;
    }


    public String getBatchCode() { 
        return batchCode; 
    }
    public String getCourseId() { 
        return courseId; 
    }
    public LocalDate getStartDate() { 
        return startDate; 
    }
    public String getClassTime() { 
        return classTime; 
    }
    public String getFaculty() { 
        return faculty; 
    }
    public String getStatus() { 
        return status; 
    }
}
