package sample;

import java.util.concurrent.TimeUnit;

public class Rezult {
    private String name;
    private long time_nano;
    private double time_mili;
    private double time_sec;


    public String getName(){return name;}
    public long getTime_nano(){return time_nano;}
    public double getTime_mili(){return time_mili;}
    public double getTime_sec(){return time_sec;}

    public Rezult(String n,long t)
    {
        this.name=n;
        this.time_nano=t;
        this.time_mili= TimeUnit.MILLISECONDS.convert(this.time_nano,TimeUnit.NANOSECONDS);
        this.time_sec=(double) this.time_nano / 1_000_000_000;
    }

    @Override
    public String toString() {
        return "Rezult{" +
                "name='" + name + '\'' +
                ", time_nano=" + time_nano +
                ", time_mili=" + time_mili +
                ", time_sec=" + time_sec +
                '}';
    }
}
