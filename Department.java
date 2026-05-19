import javafx.beans.property.SimpleStringProperty;

public class Department {
    private final SimpleStringProperty code;
    private final SimpleStringProperty name;
    private final SimpleStringProperty hod;
    private final SimpleStringProperty location;

    public Department(String code, String name, String hod, String location) {
        this.code = new SimpleStringProperty(code);
        this.name = new SimpleStringProperty(name);
        this.hod = new SimpleStringProperty(hod);
        this.location = new SimpleStringProperty(location);
    }

    // Getters for PropertyValueFactory
    public String getCode() { return code.get(); }
    public SimpleStringProperty codeProperty() { return code; }

    public String getName() { return name.get(); }
    public SimpleStringProperty nameProperty() { return name; }

    public String getHod() { return hod.get(); }
    public SimpleStringProperty hodProperty() { return hod; }

    public String getLocation() { return location.get(); }
    public SimpleStringProperty locationProperty() { return location; }
}