import java.util.Random;

public class RandomString {
    static String generate(int size) {
        StringBuffer sb = new StringBuffer(size);
        Random random = new Random();
        
        for(int i = 0; i < size; i++) {
            int randomNum = 97 + (int)(random.nextFloat() * 26);
            char randomChar = (char) randomNum;
            sb.append(randomChar);
        }
        
        return sb.toString();
    }
} 
