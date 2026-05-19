public class Profile {
    private String registrationId;
    private String fullName;
    private String role;
    private String department;
    private String email;
    private String contact;
    private String location;

    public Profile(String registrationId, String fullName, String role, String department, String email, String contact, String location) {
        this.registrationId = registrationId;
        this.fullName = fullName;
        this.role = role;
        this.department = department;
        this.email = email;
        this.contact = contact;
        this.location = location;
    }

    // Getters
    public String getRegistrationId() { return registrationId; }
    public String getFullName() { return fullName; }
    public String getRole() { return role; }
    public String getDepartment() { return department; }
    public String getEmail() { return email; }
    public String getContact() { return contact; }
    public String getLocation() { return location; }

    // Setters (For the "Edit Profile" functionality)
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }
    public void setContact(String contact) { this.contact = contact; }
}