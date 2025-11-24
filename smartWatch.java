public class smartWatch extends wearableDevice {
    boolean heartRateMonitor;
    boolean gpsTracking;


    // 
    smartWatch(String deviceID, String patientID, int batteryLevel, boolean heartRateMonitor, boolean gpsTracking) {
        super(deviceID, "Smart Watch", patientID, batteryLevel);
        this.heartRateMonitor = heartRateMonitor;
        this.gpsTracking = gpsTracking;
    }

    // method to get device features
    public String getDeviceFeatures() {
        String features = "Features: ";
        if (heartRateMonitor) {
            features += "Heart Rate Monitor ";
        }
        if (gpsTracking) {
            features += "GPS Tracking ";
        }
        return features.trim();
    }
    
}
