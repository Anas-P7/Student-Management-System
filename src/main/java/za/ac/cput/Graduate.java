package za.ac.cput;

public class Graduate extends Student {

    private boolean researchAssistant;
    private double stipend;

    private Graduate(Builder builder) {
        super(builder.studentId, builder.name, builder.email, builder.department);
        this.researchAssistant = builder.researchAssistant;
        this.stipend = builder.stipend;
    }


    public double calculateTuition() {
        double baseTuition = 20000;
        if (researchAssistant) {
            return baseTuition - stipend;
        }
        return baseTuition;
    }


    public String getStudentType() {
        return "Graduate Student";
    }


    public void displayStudentDetails() {
        System.out.println("Student Type: " + getStudentType());
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("Research Assistant: " + researchAssistant);
        System.out.println("Stipend: " + stipend);
        System.out.println("Total Tuition: " + calculateTuition());
        System.out.println("----------------------------");
    }


    public static class Builder {
        private String studentId;
        private String name;
        private String email;
        private String department;

        private boolean researchAssistant;
        private double stipend;

        public Builder(String studentId, String name, String email, String department) {
            this.studentId = studentId;
            this.name = name;
            this.email = email;
            this.department = department;
        }

        public Builder researchAssistant(boolean researchAssistant) {
            this.researchAssistant = researchAssistant;
            return this;
        }

        public Builder stipend(double stipend) {
            this.stipend = stipend;
            return this;
        }

        public Graduate build() {
            return new Graduate(this);
        }
    }
}
