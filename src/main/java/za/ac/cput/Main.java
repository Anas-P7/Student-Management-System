package za.ac.cput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Undergraduate undergrad = new Undergraduate.Builder(
                "U01",
                "Anas Pansari",
                "anas7@gmail.com",
                "Information Technology")
                .creditHours(6)
                .scholarshipAmount(2500)
                .build();

        Graduate graduate = new Graduate.Builder(
                "G02",
                "Samuel Smith",
                "samuel56@gmail.com",
                "Medical")
                .researchAssistant(true)
                .stipend(5000)
                .build();

        undergrad.displayStudentDetails();
        graduate.displayStudentDetails();
    }


    }
