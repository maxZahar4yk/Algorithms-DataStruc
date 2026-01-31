package sample;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import static java.lang.Math.abs;

public class Student
{
    public static Scanner scanner=new Scanner(System.in);
    public static int kilk;
    private String NAME;
    private String Group;
    private int studID;
    public String equal;
    private LinkedList<Integer> marks;
    public int getStudID(){return studID;}
    public String getNAME(){return NAME;}
    public LinkedList<Integer> getMarks(){return marks;}
    public String getGroup(){return Group;}
    public String getEqual(){return equal;}
    public Student()
    {
        this.NAME=Main.getNamesArray()[Main.random.nextInt(Main.getNamesArray().length)];
        this.Group=Main.random.nextInt(5)+"PI-"+Main.random.nextInt(21)+"b";
        this.studID=abs(Main.random.nextInt());
        this.marks=new LinkedList<>();
        for(int i=0;i<3;i++)
        {
            int f=Main.random.nextInt(5);
            if(f==0) f=Main.random.nextInt(5);
            marks.add(f);
        }
        double eq=equal_mak();
        this.equal=String.format("%.2f",eq);
    }








    public static Student create_NEW()
    {
//        System.out.print("\n-------------------------------------------------------------------------------------" +
//                "\nВведіть ПІБ:  ");
//        String n=scanner.nextLine();
//        if(n.equals("")) {String n2=scanner.nextLine();n=n2;}
//        System.out.print("Введіть групу:  ");
//        String b1=scanner.nextLine();
//        if(b1.equals("")) {String b2=scanner.nextLine();b1=b2;}
//        System.out.print("Введіть номер студентського квитка:  ");
//        int id=scanner.nextInt();
        return new  Student();
    }
    public Double equal_mak()
    {

            double sum=0,c=marks.size();
            for (int i=0;i<marks.size();i++)
            {
                sum+=marks.get(i);
            }
            double v=sum/c;
            return v;

    }

    @Override
    public String toString() {
        double eq=equal_mak();
        String v1=String.format("%.2f",eq);
        return "Student{" +
                "NAME='" + NAME + '\'' +
                ", Group='" + Group + '\'' +
                ", studID=" + studID +
                ", equal_marks=" + v1 +
                ", marks=" + Arrays.toString(new LinkedList[]{marks}) +
                '}';
    }
}
