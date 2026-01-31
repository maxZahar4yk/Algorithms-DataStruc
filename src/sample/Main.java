package sample;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.*;

public class Main extends Application {
    private static final int sceneWidth=1920;
    private static final int sceneHeight=1080;
    private static final Pane pane = new Pane();
    private static final Scene scene = new Scene(pane,  sceneWidth, sceneHeight);
    public static Random random = new Random(new Date().getTime());

    private static AnimationTimer timer;

    private static boolean start=false;
    public static void setStart(){start=true;}


    private static boolean changesize=false;
    public static void setChangesize(){changesize=true;}

    private static boolean changes=false;
    public static void setChangesize_n(){changes=true;}

    private static boolean test=false;
    public static void setTest(){test=true;}

    private static boolean sella=false;
    public static void set_On_Shella(){sella=!sella;}

    private static boolean buble=false;
    public static void set_On_Buble(){buble=!buble;}

    private static boolean wait_test=false;
    public static void set_On_wait(){wait_test=true;}

    private static boolean finish=false;
    public static boolean getFinish(){return finish;}
    public static void set_On_Finish(){finish=true;}

    private static boolean quicksort=false;
    public static void set_On_quick(){quicksort=!quicksort;}

    private static boolean ok=false;
    public static void setOk(){ok=!ok;}

    private static boolean insert=false;
    public static void set_On_Insert(){insert=!insert;}

    private static boolean shuttle=false;
    public static void set_On_shuttle(){shuttle=!shuttle;}

    private static boolean select=false;
    public static void set_On_select(){select=!select;}

    public static int size;
    public static void setSize(int p){size=p;}

    public static void print(LinkedList list) {//функція виведення списка
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.println();
    }

    private static final String[] pibArray = {"Артинов А.А.", "Іванов С.Р.", "Степаненко І.І.", "Моколенко О.В.", "Муха А.В.", "Варчук І.В.", "Шаповалова І.А", "Мучинський А.І.", "Андрієнко І.І.",
            "Марсик А.В.", "Фурсик А.А.", "Олешківська О.В.", "Богачук Д.В.", "Сестринська О.Л.", "Сварогська О.В.", "Ніколенко А.А.", "Степанчук А.А.",
            "Романова І.В.", "Макуленко І.В.", "Лешко А.А.", "Іванова А.А.", "Максимова А.В.", "Іринова А.В.", "Юрченко Ю.Ю.", "Паблюк А.А.", "Лубко П.А.", "Герасивова І.В."};
    public static String[] getNamesArray() {
        return pibArray;
    }

    @Override
    public void start(Stage primaryStage) throws Exception{
        Parent root = FXMLLoader.load(getClass().getResource("Start_WIndow.fxml"));
        primaryStage.setTitle("Sort Analysis");
        primaryStage.setScene(new Scene(root));


        timer=new AnimationTimer() {
            @Override
            public void handle(long now) {

                if(ok)
                {
                    rezult_list.clear();
                    Databaze.getDatabaze().clear();
                    try {
                        go_to_start(primaryStage);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    ok=false;
                }

                if(start)
                 {
                     Databaze.setSize(size);
                     Databaze databaze=new Databaze();
                     try {
                         go_to_table(primaryStage);
                     } catch (Exception e) {
                         e.printStackTrace();
                     }
                     start=false;
                 }

                if(changesize)
                 {
                     Databaze.getDatabaze().clear();
                     try {
                         go_to_change_size(primaryStage);
                     } catch (Exception e) {
                         e.printStackTrace();
                     }
                     changesize=false;
                 }

                if(changes)
                {
                    try {
                        go_to_change_size(primaryStage);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    changes=false;
                }
                if(test)
                {
                    testing(Databaze.getDatabaze());
                    test=false;
                    finish=true;
                }
                if(wait_test)
                {
                    try {
                        go_to_wait(primaryStage);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if(finish)
                {
                    sort_insert(Databaze.getDatabaze());
                    try {
                        go_to_rezult(primaryStage);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    finish=false;
                }


            }
        };
        timer.start();
        primaryStage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }

    public static void quickSort(LinkedList<Student> list1, int l, int rg) {
        int left = l;
        int right = rg;
        double student = list1.get((left + (right -     left) / 2)).equal_mak();
        do {
            while (list1.get(left).equal_mak() < student) {
                left++;
            }
            while (list1.get(right).equal_mak() > student) {
                right--;
            }
            if (left <= right) {
                if (left < right) {
                    Student tmp = list1.get(right);
                    list1.remove(right);
                    list1.add(left, tmp);
                }
                left++;
                right--;
            }


        } while (left <= right);
        if (l < right) {
            quickSort(list1, l, right-1);
        }
        if (left < rg) {
            quickSort(list1, left+1, rg);
        }
    }
    public static void sort_insert(LinkedList<Student> list) {
        for (int i = 0; i < list.size(); i++) {
            double equal = list.get(i).equal_mak();
            Student st1;
            int j = i - 1;
            for (; j >= 0; j--) {
                if (equal < list.get(j).equal_mak()) {
                    st1 = list.get(j);
                    list.remove(j);
                    list.add(j + 1, st1);
                } else {
                    break;
                }
            }
        }
    }
    public static void sellection_sort(LinkedList<Student>list){
        for (int left = 0; left < list.size(); left++) {
            int i=left-1;
            for (; i >= 0; i--) {
                if (list.get(left).equal_mak() < list.get(i).equal_mak()) {
                    Student st1 = list.get(i);
                    list.remove(i);
                    list.add(i+2, st1);
                }
                else break;
            }
        }

    }
    public static void shuttlesort(LinkedList<Student> list){
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).equal_mak()< list.get(i-1).equal_mak()) {
                Student st1 = list.get(i);
                list.remove(i);
                list.add(i-1, st1);
                for (int z = i - 1; (z - 1) >= 0; z--) {
                    if (list.get(z).equal_mak() < list.get(z-1).equal_mak()) {
                        Student st2 = list.get(z);
                        list.remove(z);
                        list.add(z-1, st2);
                    } else {
                        break;
                    }
                }
            }
        }
    }
    public static void sortShella(LinkedList<Student> list){
        int gap = list.size() / 2;
        while (gap >= 1) {
            for (int right = 0; right < list.size(); right++) {
               for (int c = right - gap; c >= 0; c -= gap) {
                    if (list.get(c).equal_mak() > list.get(c + gap).equal_mak()) {
                        Student st2 = list.get(c);
                        list.remove(c);
                        list.add(c+gap, st2);
                    }
                }
            }
            gap = gap / 2;
        }
    }
    public static void bublesort(LinkedList<Student> list){
        boolean needIteration=true;
        while(needIteration){
            needIteration=false;
            for(int i=1;i<list.size();i++){
                if(list.get(i).equal_mak()<list.get(i-1).equal_mak())
                {
                    Student st1 = list.get(i);
                    list.remove(i);
                    list.add(i-1, st1);
                    needIteration=true;
                }
            }
        }
    }



    public static LinkedList<Rezult> rezult_list=new LinkedList<>();
    public static LinkedList<Rezult> getRezult_list(){return rezult_list;}
    public static void testing(LinkedList<Student> list)
    {
        set_On_wait();
        if(sella)
        {
            LinkedList<Student> shella=new LinkedList<>();
            shella.addAll(list);
            long shellatesting=System.nanoTime();
            sortShella(shella);
            long endshellatesting=System.nanoTime();
            rezult_list.add(new Rezult("Сортування Шелла",endshellatesting-shellatesting));
            sella=false;
        }
        if(buble)
        {
            LinkedList<Student> bubl=new LinkedList<>();
            bubl.addAll(list);
            long bubletesting=System.nanoTime();
            bublesort(bubl);
            long endbublellatesting=System.nanoTime();
            rezult_list.add(new Rezult("Бульбашкове сортування",endbublellatesting-bubletesting));
            buble=false;
        }

        if(quicksort)
        {
            LinkedList<Student> qk=new LinkedList<>();
            qk.addAll(list);
            long qktesting=System.nanoTime();
            quickSort(qk,0, qk.size()-1);
            long endqklatesting=System.nanoTime();
            rezult_list.add(new Rezult("Швидке сортування",endqklatesting-qktesting));
            quicksort=false;
        }

        if(insert)
        {
            LinkedList<Student> ins=new LinkedList<>();
            ins.addAll(list);
            long instesting=System.nanoTime();
            sort_insert(ins);
            long endinslatesting=System.nanoTime();
            rezult_list.add(new Rezult("Сортування вставками",endinslatesting-instesting));
            insert=false;
        }

        if(shuttle)
        {
            LinkedList<Student> sh=new LinkedList<>();
            sh.addAll(list);
            long shtesting=System.nanoTime();
            shuttlesort(sh);
            long endshlatesting=System.nanoTime();
            rezult_list.add(new Rezult("Човникове сортування",endshlatesting-shtesting));
            shuttle=false;
        }

        if(select)
        {
            LinkedList<Student> sl=new LinkedList<>();
            sl.addAll(list);
            long sltesting=System.nanoTime();
            sellection_sort(sl);
            long endsllatesting=System.nanoTime();
            rezult_list.add(new Rezult("Сортування вставками",endsllatesting-sltesting));
            select=false;
        }



    }
    public void go_to_table(Stage primary) throws Exception {
        Pane root1 = FXMLLoader.load(getClass().getResource("Table.fxml"));
        Scene scene2 = new Scene(root1);
        Stage window3 = new Stage();
        window3.setScene(scene2);
        window3.show();
    }

    public void go_to_change_size(Stage primary) throws Exception {
        Pane root5 = FXMLLoader.load(getClass().getResource("ChangeSize.fxml"));
        Scene scene22 = new Scene(root5);
        Stage window11 = new Stage();
        window11.setScene(scene22);
        window11.show();
    }

    public void go_to_wait(Stage primary) throws Exception {
        Pane root51 = FXMLLoader.load(getClass().getResource("wait.fxml"));
        Scene scene20 = new Scene(root51);
        Stage window12 = new Stage();
        window12.setScene(scene20);
        window12.show();
        wait_test=false;
        if(finish){window12.close();}
    }
    public void go_to_rezult(Stage primary) throws Exception {
        Pane root51 = FXMLLoader.load(getClass().getResource("TableRezult.fxml"));
        Scene scene20 = new Scene(root51);
        Stage window12 = new Stage();
        window12.setScene(scene20);
        window12.show();
    }

    public void go_to_start(Stage primary) throws Exception {
        Pane root51 = FXMLLoader.load(getClass().getResource("Start_WIndow.fxml"));
        Scene scene20 = new Scene(root51);
        Stage window12 = new Stage();
        window12.setScene(scene20);
        window12.show();
    }

}
