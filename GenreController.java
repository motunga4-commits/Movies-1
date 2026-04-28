package application;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class GenreController {

    @FXML private TextField txtName;
    @FXML private ComboBox<Genre> comboRegistered;
    @FXML private Button btnSave;
    @FXML private Button btnRemove;

    // ObservableList updates the UI automatically when items are added/removed
    private ObservableList<Genre> genreList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Link the list to the ComboBox
        comboRegistered.setItems(genreList);
    }

    @FXML
    private void handleSave() {
        String name = txtName.getText();
        if (!name.isEmpty()) {
            genreList.add(new Genre(name));
            txtName.clear();
            System.out.println("Genre Saved: " + name);
        }
    }

    @FXML
    private void handleRemove() {
        Genre selected = comboRegistered.getSelectionModel().getSelectedItem();
        if (selected != null) {
            genreList.remove(selected);
            System.out.println("Genre Removed: " + selected.getName());
        }
    }
}
