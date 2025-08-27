package Student;

public class RegularStudent extends Student {
    int attend_per;
    String class_room;

    
    public RegularStudent(int Roll_Number, String Name, String Department, char Section, int attend_per, String class_room) {
        super(Roll_Number, Name, Department, Section);  // parent constructor call
        this.attend_per = attend_per;
        this.class_room = class_room;
    }

     
    public void submitAssignment() {
        System.out.println("The student has submitted the assignment in hard copy.");
    }

     
    public void payFee() {
        System.out.println("The student in classroom " + class_room + " has paid the fee.");
    }
    

     
}

