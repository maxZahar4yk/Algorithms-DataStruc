package sample;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.input.InputEvent;
import javafx.stage.Stage;

public class ChangeSize {

    @FXML
    private TextField Newsize;

    private String sizeBD;

    @FXML
    public void closeWindow(InputEvent event) {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        sizeBD=Newsize.getText();
        Main.setSize(Integer.parseInt(sizeBD));
        Main.setStart();
        stage.close();
    }
}
