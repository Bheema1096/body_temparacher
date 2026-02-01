import java.util.*;

public class conditional {
    public static void main(String args[]) {
        Scanner a = new Scanner(System.in);
        float temp = a.nextFloat();

        if (temp >= 98 && temp < 100) {
            System.out.println("Low fever");
        } 
        else if (temp >= 100 && temp < 102) {
            System.out.println("Medium fever");
        } 
        else if (temp >= 102) {
            System.out.println("High fever");
        } 
        else {
            System.out.println("Normal temperature");
        }
    }
}
