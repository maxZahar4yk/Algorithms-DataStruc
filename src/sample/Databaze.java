package sample;

import java.util.LinkedList;

public class Databaze
{
    private static LinkedList<Student> databaze=new LinkedList<>();
    public static LinkedList<Student> getDatabaze(){return databaze;}
    private static Student std;
    private static int size_of_dataBaze;
    public static void setSize(int s)
    {
        size_of_dataBaze=s;
    }
    public Databaze()
    {
        for(int i=0;i<size_of_dataBaze;i++)
        {
            std=Student.create_NEW();
            databaze.add(std);
        }
    }
}
