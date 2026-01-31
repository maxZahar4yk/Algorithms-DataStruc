package sample;
import sample.Main;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.input.InputEvent;
import javafx.stage.Stage;

public class StartWindow {

    @FXML
    private TextField size;

    @FXML
    private RadioButton quicksort;


    @FXML
    public void set_On_Shella()
    {
        Main.set_On_Shella();
    }

    @FXML
    public void set_On_Buble()
    {
        Main.set_On_Buble();
    }

    @FXML
    public void set_On_Qiuck()
    {
        Main.set_On_quick();
    }

    @FXML
    public void set_On_Insert()
    {
        Main.set_On_Insert();
    }

    @FXML
    public void set_On_shuttle()
    {
        Main.set_On_shuttle();
    }

    @FXML
    public void set_On_Select()
    {
        Main.set_On_select();
    }

    @FXML
    private RadioButton insertsort;

    @FXML
    private RadioButton bublesort;

    @FXML
    private RadioButton sellectionsort;

    @FXML
    private RadioButton shuttlesort;

    @FXML
    private RadioButton shella;


    public  String sizeBD;
    public  String getBD_Size(){return sizeBD;}

    @FXML
    public void closeWindow(InputEvent event) {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        sizeBD=size.getText();
        Main.setSize(Integer.parseInt(sizeBD));
        Main.setStart();
        stage.close();
    }
}
