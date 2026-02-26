public class Section {
    private String courseID,semester,building,timeSlotID;
    private int sectionID, year,roomNumber;

    public Section(String courseID, String semester, String building, String timeSlotID, int sectionID, int year, int roomNumber) {
        this.courseID = courseID;
        this.semester = semester;
        this.building = building;
        this.timeSlotID = timeSlotID;
        this.sectionID = sectionID;
        this.year = year;
        this.roomNumber = roomNumber;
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

    public String getBuilding() {
        return building;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public String getTimeSlotID() {
        return timeSlotID;
    }

    public void setTimeSlotID(String timeSlotID) {
        this.timeSlotID = timeSlotID;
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

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
}
