import javafx.beans.property.SimpleStringProperty;

public class Course {
    private final SimpleStringProperty code;
    private final SimpleStringProperty title;
    private final SimpleStringProperty department;
    private final SimpleStringProperty instructor;
    private final SimpleStringProperty creditHours;

    public Course(String code, String title, String department, String instructor, String creditHours) {
        this.code = new SimpleStringProperty(code);
        this.title = new SimpleStringProperty(title);
        this.department = new SimpleStringProperty(department);
        this.instructor = new SimpleStringProperty(instructor);
        this.creditHours = new SimpleStringProperty(creditHours);
    }

    // Getters for PropertyValueFactory
    public String getCode() { return code.get(); }
    public SimpleStringProperty codeProperty() { return code; }

    public String getTitle() { return title.get(); }
    public SimpleStringProperty titleProperty() { return title; }

    public String getDepartment() { return department.get(); }
    public SimpleStringProperty departmentProperty() { return department; }

    public String getInstructor() { return instructor.get(); }
    public SimpleStringProperty instructorProperty() { return instructor; }

    public String getCreditHours() { return creditHours.get(); }
    public SimpleStringProperty creditHoursProperty() { return creditHours; }
}