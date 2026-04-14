package com.example.deadlinetraker;

public class ClassModel {
    private String department, batch, courseName, courseCode, classId, teacherUid;

    // Required empty constructor for Firestore
    public ClassModel() {}

    public ClassModel(String department, String batch, String courseName, String courseCode, String classId, String teacherUid) {
        this.department = department;
        this.batch = batch;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.classId = classId;
        this.teacherUid = teacherUid;
    }

    // Getters for the Adapter to read data
    public String getDepartment() { return department; }
    public String getBatch() { return batch; }
    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
    public String getClassId() { return classId; }
    public String getTeacherUid() { return teacherUid; }
}