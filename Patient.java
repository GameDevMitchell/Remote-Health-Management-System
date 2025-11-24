public class Patient {
    String patientID;
    String name;
    int age;
    String medicalCondition;

    // the constructor
    public Patient(String patientID, String name, int age, String medicalCondition) {
        this.patientID = patientID;
        this.name = name;
        this.age = age;
        this.medicalCondition = medicalCondition;
    }

    // method to get patient info
    public String getPatientInfo() {
        return "Patient ID: " + patientID + ", Name: " + name + ", Age: " + age + ", Medical Condition: " + medicalCondition;
    }

    // method to view health recommendations
    public void viewRecommendations() {
        // Placeholder for viewing health recommendations
        System.out.println("\nViewing health recommendations for " + name);
        System.out.println("1. Maintain a balanced diet.");
        System.out.println("2. Exercise regularly.");
        System.out.println("For more personalized recommendations, please consult your healthcare provider.");
    }
}
