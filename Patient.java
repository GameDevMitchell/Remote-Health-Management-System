public class Patient {
    String patientID;
    String name;
    int age;
    String medicalCondition;

    public Patient(String patientID, String name, int age, String medicalCondition) {
        this.patientID = patientID;
        this.name = name;
        this.age = age;
        this.medicalCondition = medicalCondition;
    }

    public String getPatientInfo() {
        return "Patient ID: " + patientID + ", Name: " + name + ", Age: " + age + ", Medical Condition: " + medicalCondition;
    }

    public void viewRecommendations() {
        // Placeholder for viewing health recommendations
        System.out.println("Viewing health recommendations for " + name);
    }
}
