package za.ac.cput.autofix.autofix_pro_spring.domain;

import jakarta.persistence.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String email;
    private String phoneNumber;
    private String carModel;
    private String serviceType;
    private String preferredDate;
    private String preferredTime;
    private String description;

    public Booking() {}

    public Booking(String customerName, String email, String phoneNumber,
                   String carModel, String serviceType,
                   String preferredDate, String preferredTime, String description) {
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.carModel = carModel;
        this.serviceType = serviceType;
        this.preferredDate = preferredDate;
        this.preferredTime = preferredTime;
        this.description = description;
    }

    // Getters and setters
    public Long getId() { return id; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getCarModel() { return carModel; }
    public void setCarModel(String carModel) { this.carModel = carModel; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public String getPreferredDate() { return preferredDate; }
    public void setPreferredDate(String preferredDate) { this.preferredDate = preferredDate; }
    public String getPreferredTime() { return preferredTime; }
    public void setPreferredTime(String preferredTime) { this.preferredTime = preferredTime; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
