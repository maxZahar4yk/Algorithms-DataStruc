package sample;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.InputEvent;
import javafx.stage.Stage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Table
{
     private ObservableList<Student> studentsData = FXCollections.observableArrayList();

     @FXML
    private TableView<Student> table_students;

     @FXML
    private TableColumn<Student,String> name;

     @FXML
    private TableColumn<Student,String> group;

     @FXML
     private TableColumn<Student,Integer> id;

    @FXML
    private TableColumn<Student,Double> equal_mark;


    @FXML
    private TableColumn<Student, LinkedList<Integer>> list_marks;

    @FXML
    private void initialize() {
        initData();
      name.setCellValueFactory(new PropertyValueFactory<Student, String>("NAME"));
      group.setCellValueFactory(new PropertyValueFactory<Student, String>("Group"));
      id.setCellValueFactory(new PropertyValueFactory<Student, Integer>("studID"));
      equal_mark.setCellValueFactory(new PropertyValueFactory<Student, Double>("equal"));
      list_marks.setCellValueFactory(new PropertyValueFactory<Student, LinkedList<Integer>>("marks"));
      table_students.setItems(studentsData);
    }
    private void initData() {
        for(Student std : Databaze.getDatabaze())
        {
            studentsData.add(std);
        }
    }





    @FXML
    public void changeSize(InputEvent event) {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
        Main.setChangesize();
    }

    @FXML
    public void adding_n_students(InputEvent event) {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
        Main.setChangesize_n();
    }

    @FXML
    public void deleteStudent()
    {
        ObservableList<Student> studSelected = table_students.getSelectionModel().getSelectedItems();
        ObservableList<Student> allStud = table_students.getItems();

        if (studSelected != null) {
            LinkedList<Student> rows = new LinkedList<>(studSelected);
            rows.forEach(row -> table_students.getItems().remove(row));
            rows.forEach(row->Databaze.getDatabaze().remove(row));
        }
    }

    @FXML
    public void Add_Student()
    {
        Student student=Student.create_NEW();
        table_students.getItems().add(student);
        Databaze.getDatabaze().add(student);
    }

    @FXML
    public void Start_testing(InputEvent event)
    {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        Main.setTest();
        stage.close();
    }
}
