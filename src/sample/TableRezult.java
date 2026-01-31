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

import java.util.LinkedList;

public class TableRezult {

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





    private ObservableList<Rezult> rezults = FXCollections.observableArrayList();

    @FXML
    private TableView<Rezult> table_rezults;

    @FXML
    private TableColumn<Rezult,String> method;

    @FXML
    private TableColumn<Rezult,Long> nano;

    @FXML
    private TableColumn<Rezult,Double> mili;

    @FXML
    private TableColumn<Rezult,Double> sec;

    @FXML
    private void initialize() {
        initData();
        name.setCellValueFactory(new PropertyValueFactory<Student, String>("NAME"));
        group.setCellValueFactory(new PropertyValueFactory<Student, String>("Group"));
        id.setCellValueFactory(new PropertyValueFactory<Student, Integer>("studID"));
        equal_mark.setCellValueFactory(new PropertyValueFactory<Student, Double>("equal"));
        list_marks.setCellValueFactory(new PropertyValueFactory<Student, LinkedList<Integer>>("marks"));
        table_students.setItems(studentsData);

        method.setCellValueFactory(new PropertyValueFactory<Rezult,String>("name"));
        nano.setCellValueFactory(new PropertyValueFactory<Rezult,Long>("time_nano"));
        mili.setCellValueFactory(new PropertyValueFactory<Rezult,Double>("time_mili"));
        sec.setCellValueFactory(new PropertyValueFactory<Rezult,Double>("time_sec"));
        table_rezults.setItems(rezults);
    }
    private void initData() {
        for(Student std : Databaze.getDatabaze())
        {
            studentsData.add(std);
        }
        for(Rezult rez : Main.getRezult_list())
        {
            rezults.add(rez);
        }
    }

    @FXML
    public void Start_testing(InputEvent event)
    {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        stage.close();
    }
    @FXML
    public void start(InputEvent event)
    {
        final Node source = (Node) event.getSource();
        final Stage stage = (Stage) source.getScene().getWindow();
        Main.setOk();
        stage.close();
    }


}
