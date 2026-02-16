package za.ac.cput;

public class Undergraduate extends Student {

    private int creditHours;
    private double scholarshipAmount;


    private Undergraduate(Builder builder) {
        super(builder.studentId, builder.name, builder.email, builder.department);
        this.creditHours = builder.creditHours;
        this.scholarshipAmount = builder.scholarshipAmount;
    }


    public double calculateTuition() {
        double tuitionPerCredit = 600;
        double total = creditHours * tuitionPerCredit;
        return total - scholarshipAmount;
    }


    public String getStudentType() {
        return "Undergraduate Student";
    }


    public void displayStudentDetails() {
        System.out.println("Student Type: " + getStudentType());
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("Credit Hours: " + creditHours);
        System.out.println("Scholarship: " + scholarshipAmount);
        System.out.println("Total Tuition: " + calculateTuition());
        System.out.println("----------------------------");
    }


    public static class Builder {
        private String studentId;
        private String name;
        private String email;
        private String department;

        private int creditHours;
        private double scholarshipAmount;

        public Builder(String studentId, String name, String email, String department) {
            this.studentId = studentId;
            this.name = name;
            this.email = email;
            this.department = department;
        }

        public Builder creditHours(int creditHours) {
            this.creditHours = creditHours;
            return this;
        }

        public Builder scholarshipAmount(double scholarshipAmount) {
            this.scholarshipAmount = scholarshipAmount;
            return this;
        }

        public Undergraduate build() {
            return new Undergraduate(this);
        }
    }
}
