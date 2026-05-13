/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Dashboard;

/**
 *
 * @author admin
 */
public class Batch {
    
    private String batchCode;
    private String courseName;
    private String startDate;
    private String faculty;

    public Batch(String batchCode,String courseName,String startDate,String faculty){

        this.batchCode=batchCode;
        this.courseName=courseName;
        this.startDate=startDate;
        this.faculty=faculty;

    }

    public String getBatchCode(){ return batchCode; }
    public String getCourseName(){ return courseName; }
    public String getStartDate(){ return startDate; }
    public String getFaculty(){ return faculty; }
    
}
