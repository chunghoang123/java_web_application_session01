package org.example.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {
    @Value("Cyber Center Ho Chi Minh")
    private String branchName;
    
    @Value("08:00")
    private String openingHour;
    
    @Value("22:00")
    private String closingHour;
    
    @Value("1000")
    private int maxBandwidth;
    
    @Value("85")
    private int warningThreshold;
    
    public String getBranchName() {
        return branchName;
    }
    
    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
    
    public String getOpeningHour() {
        return openingHour;
    }
    
    public void setOpeningHour(String openingHour) {
        this.openingHour = openingHour;
    }
    
    public String getClosingHour() {
        return closingHour;
    }
    
    public void setClosingHour(String closingHour) {
        this.closingHour = closingHour;
    }
    
    public int getMaxBandwidth() {
        return maxBandwidth;
    }
    
    public void setMaxBandwidth(int maxBandwidth) {
        this.maxBandwidth = maxBandwidth;
    }
    
    public int getWarningThreshold() {
        return warningThreshold;
    }
    
    public void setWarningThreshold(int warningThreshold) {
        this.warningThreshold = warningThreshold;
    }
    
    public void displayConfig() {
        System.out.println("=== Cyber Center Configuration ===");
        System.out.println("Branch Name: " + branchName);
        System.out.println("Opening Hour: " + openingHour);
        System.out.println("Closing Hour: " + closingHour);
        System.out.println("Max Bandwidth: " + maxBandwidth + " Mbps");
        System.out.println("Warning Threshold: " + warningThreshold + "%");
        System.out.println("================================");
    }
}
