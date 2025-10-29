public class User {
    private String username;
    private String role;
    private String contactInfo;

    public User(String username, String role, String contactInfo) {
        this.username = username;
        this.role = role;
        this.contactInfo = contactInfo;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    @Override
    public String toString() {
        return "User: " + username + " | Role: " + role + " | Contact: " + contactInfo;
    }
}


