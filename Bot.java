import java.util.Random;

public class Bot {
    public static int Choice; //create the Choice variable here is where the bots choice gets stored
    Bot(){
        Random random = new Random();
        
        //make the bot choose a random number from 1 - 3
        Choice = random.nextInt(1, 4); //random starts at 0 so i need 4 right there
        //System.out.println(String.valueOf(Choice)); //debug add comment there so it gets disabled
    }
}
