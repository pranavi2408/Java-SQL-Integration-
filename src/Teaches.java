public class Teaches {
    private String instructorID, courseID,semester;
    private int sectionID,year;

    public Teaches(String instructorID, String courseID, String semester, int sectionID, int year) {
        this.instructorID = instructorID;
        this.courseID = courseID;
        this.semester = semester;
        this.sectionID = sectionID;
        this.year = year;
    }

    public String getInstructorID() {
        return instructorID;
    }

    public void setInstructorID(String instructorID) {
        this.instructorID = instructorID;
    }

    public String getCourseID() {
        return courseID;
    }

    public void setCourseID(String courseID) {
        this.courseID = courseID;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public int getSectionID() {
        return sectionID;
    }

    public void setSectionID(int sectionID) {
        this.sectionID = sectionID;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
