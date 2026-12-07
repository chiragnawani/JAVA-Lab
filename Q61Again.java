import java.util.*;
import java.io.*;
public class Counter implements Runnable{
    static int TotalPassengers = 0;
    String name;
    Counter(String name){
        this.name = name;
    }
    @Override
    public void run(){
        Thread counter1 = Thread.currentThread();
        counter1.setName(name);
        System.out.println("Current Thread: " + Thread.currentThread().getName());
        String logFileName = name +".log";
        try{
            File f = new File(logFileName);
            try(PrintWriter counter1log = new PrintWriter(new FileWriter(f))){
                for(int i=1; i<=4;i++){
                    String s = "Passenger No.: " + String.valueOf(i);
                    counter1log.println(s);
                    System.out.println(s);
                    Thread.sleep(500);
                }
            }catch(IOException e){
                System.out.println(e.getMessage());
            }
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
    void read(){
        String logFileName = name +".log";
        File f = new File(logFileName);
        int counter = 0;
        String line;
        try(BufferedReader counterlogreader = new BufferedReader(new FileReader(f))){
            while(counterlogreader.readLine()!=null){
                counter++;
                TotalPassengers++;
            }
            System.out.println(logFileName + " -> " + counter + " records");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    static void TotalPassengersServed(){
        System.out.println("Total passengers served: " + TotalPassengers);
    }
}

public class Q61Again{
    public static void main(String[] args){
        try{
            Counter Counter1 = new Counter("Counter-1");
            Counter Counter2 = new Counter("Counter-2");
            Counter Counter3 = new Counter("Counter-3");
            Thread c1 = new Thread(Counter1);
            Thread c2 = new Thread(Counter2);
            Thread c3 = new Thread(Counter3);
            System.out.println("State of Thread 1 before running: "+ c1.getState());
            System.out.println("State of Thread 2 before running: "+ c2.getState());
            System.out.println("State of Thread 3 before running: "+ c3.getState());
            
            c1.start();
            c2.start();
            c3.start();

            c1.join();
            c2.join();
            c3.join();

            System.out.println("State of Thread 1 after running: "+ c1.getState() + "isAlive(): "+c1.isAlive());
            System.out.println("State of Thread 2 after running: "+ c2.getState() + "isAlive(): "+ c2.isAlive());
            System.out.println("State of Thread 3 after running: "+ c3.getState() + "isAlive(): "+ c3.isAlive());

            Counter1.read();
            Counter2.read();
            Counter3.read();
            
            Counter.TotalPassengersServed();
        
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
}