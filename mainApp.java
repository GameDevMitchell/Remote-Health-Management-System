import java.util.Scanner;

public class mainApp {
    public static void main(String[] args) {


        // scanner to receive user input
        Scanner scanner = new Scanner(System.in);

        // Create a sample patient
        System.out.println("\nWelcome to the Health Monitoring System");
        System.out.print("Please tell us your name: ");
        String name = scanner.nextLine();

        System.out.print("\nPlease enter your age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("\nPlease tell us your medical condition: ");
        String medicalCondition = scanner.nextLine();

        System.out.print("\nLastly, please enter your Patient ID: ");
        String patientID = scanner.nextLine();

        Patient patient = new Patient(patientID, name, age, medicalCondition);
        System.out.println("\nThank you, " + name + ". Your profile has been created.");

        // calling a patient method
        patient.viewRecommendations();

        // Create a sample smart watch device
        smartWatch myWatch = new smartWatch("SW12345", patientID, 85, true, true);
        System.out.println("\nDevice Information:");
        System.out.println("Device ID: " + myWatch.deviceID);


        // calling the wearable's device method
        System.out.println("Device Type: " + myWatch.deviceType);   
        System.out.println("Battery Status: " + myWatch.checkBatteryStatus());

    }
}
