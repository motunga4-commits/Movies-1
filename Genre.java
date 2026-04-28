package application;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Genre {
    private final StringProperty name;

    public Genre(String name) {
        this.name = new SimpleStringProperty(name);
    }

    public String getName() { return name.get(); }
    public void setName(String value) { name.set(value); }
    public StringProperty nameProperty() { return name; }

    @Override
    public String toString() {
        return getName(); // This ensures the ComboBox shows the name correctly
    }
}
