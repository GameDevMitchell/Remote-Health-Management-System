public class wearableDevice {
    String deviceID;
    String deviceType;
    String patientID;
    int batteryLevel;

    // the constructor
    wearableDevice(String deviceID, String deviceType, String patientID, int batteryLevel) {
        this.deviceID = deviceID;
        this.deviceType = deviceType;
        this.patientID = patientID;
        this.batteryLevel = batteryLevel;
    }

    // method to check battery status
    public String checkBatteryStatus() {
        if (batteryLevel > 75) {
            return "Battery level is high.";
        } else if (batteryLevel > 35) {
            return "Battery level is medium.";
        } else {
            return "Battery level is low. Please recharge soon.";
        }
    }
}
