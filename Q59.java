import java.io.*;
import java.util.*;
public class Q59{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        System.out.print("How many Items? ");
        int n = sc.nextInt();
        sc.nextLine();
        try(PrintWriter pw = new PrintWriter(new FileWriter("items.txt"))){
            for(int i=0; i<n; i++){
                System.out.print("Item " + (i+1) + ": ");
                String item = sc.nextLine();
                String s = "Item " + (i+1) + ": " + item;
                pw.println(s);
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }

        System.out.println("\n");
        
        System.out.println("Reading back:");
        try(BufferedReader br = new BufferedReader(new FileReader("items.txt"))){
            String line;
            while((line = br.readLine())!=null){
                System.out.println(line);
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}