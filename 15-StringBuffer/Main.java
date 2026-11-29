import java.util.Random;
import java.util.Arrays;
import java.text.DecimalFormat;

public class Main {
    public static void main(String[] args) {
        
        //constructor 1
        StringBuffer sb = new StringBuffer();
        System.out.println(sb.capacity()); // default capacity is 16.
        
        //constructor 2        
        StringBuffer sb1 = new StringBuffer("Shyama Shyam");
        
        //constructor 3
        StringBuffer sb2 = new StringBuffer(10);
        System.out.println(sb2.capacity());
        
        sb.append("Shyama");
        sb.append(" is nice!!!");
        System.out.println(sb);
        
        sb.insert(2, "Radha");
        System.out.println(sb);
        
        sb.replace(2, 7, "");
        System.out.println(sb);
        
        sb.replace(0, 6, "Radhe");
        System.out.println(sb);
        
        sb.delete(5, 13);
        System.out.println(sb);
        
        sb.reverse();
        System.out.println(sb);
        
        String str = sb.toString();
        System.out.println(str);
        
        //remove whitespaces
        String sentence = "   Shyama Is Very   Nice    ";
        System.out.println(sentence);
        System.out.println(sentence.replaceAll("\\s", ""));
        
        //split
        String demo = "Shyam Roushan Vaibhav Radha Prem";
        String[] names = demo.split(" ");
        System.out.println(Arrays.toString(names));
        
        //rounding off
        DecimalFormat df = new DecimalFormat("00.0000");
        System.out.println(df.format(7.34));
        
        int n = 20;
        String name = RandomString.generate(n);
        System.out.println(name);
        
    }
}
