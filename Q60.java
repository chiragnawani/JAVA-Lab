class evenNumbers extends Thread{
    public void run(){
        int i = 2;
        try{
            while(i<=20){
                if(i%2 == 0){
                    System.out.println("Even-Thread : " + i + "    [" + getName() + "]");
                    Thread.sleep(300);
                }
                i++;
            }
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
}

class oddNumber extends Thread{
    public void run(){
        int i = 1;
        try{
            while(i<=20){
                if(i%2 != 0){
                    System.out.println("Odd-Thread  : " + i + "    [" + getName() + "]");
                    Thread.sleep(300);
                }
                i++;
            }
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
}

public class Q60{
    public static void main(String []args){
        try{
            oddNumber o = new oddNumber();
            o.start();
            evenNumbers e = new evenNumbers();
            e.start();
            o.join();
            e.join();
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }
        System.out.println("All threads finished");
    }
}