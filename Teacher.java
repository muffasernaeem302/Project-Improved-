import javafx.beans.property.SimpleStringProperty;

public class Teacher {
    private final SimpleStringProperty name;
    private final SimpleStringProperty department;
    private final SimpleStringProperty email;
    private final SimpleStringProperty phone;
    private final SimpleStringProperty course;

    public Teacher(String name, String department, String email, String phone, String course) {
        this.name = new SimpleStringProperty(name);
        this.department = new SimpleStringProperty(department);
        this.email = new SimpleStringProperty(email);
        this.phone = new SimpleStringProperty(phone);
        this.course = new SimpleStringProperty(course);
    }

    // Getters for PropertyValueFactory
    public String getName() { return name.get(); }
    public SimpleStringProperty nameProperty() { return name; }

    public String getDepartment() { return department.get(); }
    public SimpleStringProperty departmentProperty() { return department; }

    public String getEmail() { return email.get(); }
    public SimpleStringProperty emailProperty() { return email; }

    public String getPhone() { return phone.get(); }
    public SimpleStringProperty phoneProperty() { return phone; }

    public String getCourse() { return course.get(); }
    public SimpleStringProperty courseProperty() { return course; }
}