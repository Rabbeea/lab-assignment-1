public class Lab {

    // Static attributes

    private static int counter = 0;
    private static final String ID_PREFIX = "LAB";

    // Instance attributes

    private String id;
    private String universityName;
    private String departmentName;
    private String sectionName;
    private String labName;
    private int totalComputers;
    private int bookedComputers;
    private Date labDate;

    // Private method to generate ID

    private String generateID(){
        counter++;
        return ID_PREFIX + counter;
    }

    // Default constructor

    public Lab(){
        this("Unknown University","Unknown Dept","A","Default Lab",20,0,new Date(1,1,2026));
    }

    // Constructor 1

    public Lab(String universityName,String departmentName){
        this(universityName,departmentName,"A","Basic Lab",20,0,new Date(1,1,2026));
    }

    // Constructor 2

    public Lab(String universityName,String departmentName,String sectionName){
        this(universityName,departmentName,sectionName,"Standard Lab",30,0,new Date(1,1,2026));
    }

    // Constructor 3

    public Lab(String universityName,String departmentName,String sectionName,String labName){
        this(universityName,departmentName,sectionName,labName,25,0,new Date(1,1,2026));
    }

    // Full constructor

    public Lab(String universityName,String departmentName,String sectionName,
               String labName,int totalComputers,int bookedComputers,Date labDate){

        this.id = generateID();
        this.universityName = universityName;
        this.departmentName = departmentName;
        this.sectionName = sectionName;
        this.labName = labName;
        this.totalComputers = totalComputers;
        this.bookedComputers = bookedComputers;
        this.labDate = new Date(labDate); // composition
    }

    // Copy constructor

    public Lab(Lab l){
        this.id = generateID();
        this.universityName = l.universityName;
        this.departmentName = l.departmentName;
        this.sectionName = l.sectionName;
        this.labName = l.labName;
        this.totalComputers = l.totalComputers;
        this.bookedComputers = l.bookedComputers;
        this.labDate = new Date(l.labDate);
    }

    // Static method

    public static int getTotalLabs(){
        return counter;
    }

    // Getters

    public String getId(){ return id; }
    public String getUniversityName(){ return universityName; }
    public String getDepartmentName(){ return departmentName; }
    public String getSectionName(){ return sectionName; }
    public String getLabName(){ return labName; }
    public int getTotalComputers(){ return totalComputers; }
    public int getBookedComputers(){ return bookedComputers; }
    public Date getLabDate(){ return labDate; }

    // Setters with validation

    public void setTotalComputers(int totalComputers){
        if(totalComputers > 0)
            this.totalComputers = totalComputers;
    }
    public void setBookedComputers(int bookedComputers){
        if(bookedComputers >= 0 && bookedComputers <= totalComputers)
            this.bookedComputers = bookedComputers;
    }

    // Booking computers

    public void bookComputers(int count){
        if(bookedComputers + count <= totalComputers){
            bookedComputers += count;
            System.out.println(count + " computers booked successfully.");
        }
        else{
            System.out.println("Not enough computers available.");
        }
    }

    // Cancel booking

    public void cancelBooking(int count){
        if(bookedComputers - count >= 0){
            bookedComputers -= count;
            System.out.println(count + " booking cancelled.");
        }
        else{
            System.out.println("Invalid cancellation.");
        }
    }

    // Available computers

    public int availableComputers(){
        return totalComputers - bookedComputers;
    }

    // equals

    public boolean equals(Lab l){
        if(this.labName.equals(l.labName) &&
           this.sectionName.equals(l.sectionName) &&
           this.departmentName.equals(l.departmentName))
            return true;
        else
            return false;
    }

    // toString

    public String toString(){
        return "\nLab ID: " + id +
               "\nUniversity: " + universityName +
               "\nDepartment: " + departmentName +
               "\nSection: " + sectionName +
               "\nLab Name: " + labName +
               "\nTotal Computers: " + totalComputers +
               "\nBooked Computers: " + bookedComputers +
               "\nAvailable Computers: " + availableComputers() +
               "\nLab Date: " + labDate;
    }
}