package testing;

// public class Subject{
//     final double PRICE = 9.9;

//     private datatype value;

//     private static final double price = 9.0; 
//     public static final double getPrice (){ return price; }

//     final datatype CONSTANTSNAME = value;
    
//     String name = "Marvel";
//     int totalHour;
//     public static void main(String[] args) {
//         Subject s = new Subject();
//         System.out.println(s.name);
        
//     }
// }

/**
 * Lab 06 - Coding Standards
 * AIECS Year 2 Program
 * 
 * Class: Subject
 * Description: Represents a course in the Year 2 program.
 * 
 * @author [Soeun Sela]
 * @version 1.0
 * @since 2025-12-27
 */
public class Subject {
    
    // Constants (static final)
    public static final int MAX_CREDITS = 30;
    private static final double BASE_PRICE = 9.0;
    
    // Static variable with getter
    private static double price = BASE_PRICE;
    
    public static double getPrice() {
        return price;
    }
    
    // Instance variables
    private String subjectCode;
    private String subjectName;
    private int credits;
    
    // Constructor
    public Subject(String subjectCode, String subjectName, int credits) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.credits = credits;
    }
    
    // Getter and Setter methods
    public String getSubjectCode() {
        return subjectCode;
    }
    
    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }
    
    public String getSubjectName() {
        return subjectName;
    }
    
    // Task 3: setName with exception
    public void setSubjectName(String subjectName) throws IllegalArgumentException {
        if (subjectName == null || subjectName.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject name cannot be null or empty.");
        }
        this.subjectName = subjectName;
    }
    
    public int getCredits() {
        return credits;
    }
    
    public void setCredits(int credits) {
        this.credits = credits;
    }
    
    @Override
    public String toString() {
        return "Subject [Code: " + subjectCode + ", Name: " + subjectName + ", Credits: " + credits + "]";
    }
}

