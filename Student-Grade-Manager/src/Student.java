public class Student {
    private final int id;
    private String name;
    private double mathGrade,
                    scienceGrade;
    private static int studentCount = 0;

    // Function to count the student
    public static int getStudentCount() {
        return studentCount;
    }

    // Function to get average of two grades
    public double getAverage() {
        return (this.mathGrade+this.scienceGrade) / 2;
    }

    // Function to check pass or fail
    public String getStatus() {
        if(getAverage() >= 60) {
            return "Passed";
        } else {
            return "Failed";
        }
    }

    // Function to display Info
    public void displayInfo() {
        System.out.println("==================================");
        System.out.println("ID : " + this.id);
        System.out.println("Name : " + this.name);
        System.out.println("Math Grade : " + this.mathGrade);
        System.out.println("Science Grade : " + this.scienceGrade);
        System.out.println("Average : " + this.getAverage());
        System.out.println("Status : " + this.getStatus());
        System.out.println("==================================");
        System.out.println("");
    }

    // Parametrized constructor 1
    public Student(int id, String name) {
        this(id, name, 0.0f,0.0f);
    }

    // Parametrized constructor 2
    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    // Setters and Getters public methods
    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade >= 0 && mathGrade <= 100) {
            this.mathGrade = mathGrade;
        } else {
            System.out.println("Invalid Input!. The grade must be between 0 and 100");
        }
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public void setScienceGrade(double scienceGrade) {
       if(scienceGrade >= 0 && scienceGrade <=100) {
           this.scienceGrade = scienceGrade;
       } else {
           System.out.println("Invalid Input!. The grade must be between 0 and 100");
       }
    }

    public double getScienceGrade() {
        return scienceGrade;
    }
}
