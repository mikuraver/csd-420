/*
 * Rebecca Palmer
 * CSD420
 * Assignment 8.2
 * 11/28/26
 */

/*
 * This application practices multithreading. It creates three threads that each
 * output a different type of character. Each set will dispay 10,000 random
 * characters of their respective types.
 */

/* IMPORTS */
import java.util.concurrent.ThreadLocalRandom;

public class PalmerThreeThreads implements Runnable {
    private static final int COUNT = 10000; //Minimum 10,000 chars per thread.
    private static final String SYMBOLS = "!@#$%&*"; //Symbols for randomizer.
    
    //Enum for character types for code readability.
    public enum CharType {
        LETTER, NUMBER, SYMBOL
    }
    private final CharType type;
    
    //Constructor to set up the task before it runs.
    public PalmerThreeThreads (CharType type) {
        this.type = type;
    }
    
    @Override public void run () {
        ThreadLocalRandom random = ThreadLocalRandom.current(); //Randomizer.
        
        //For loop to generate letters/numbers of each task type.
        for (int i = 0; i < COUNT; i++){
            //Switch for each character type.
            char ch = switch (type) {
                case LETTER -> (char) ('a' + random.nextInt(26));
                case NUMBER -> (char) ('0' + random.nextInt(10));
                case SYMBOL -> SYMBOLS.charAt(random.nextInt(SYMBOLS.length()));
            };
            
            //Prints each character as it generates.
            System.out.print(ch);
        }
    }
    
    /* MAIN METHOD */
    public static void main(String[] args) {
        //Creates a Runnable task for each char type and Thread for each task.
        Thread letterThread = new Thread(new PalmerThreeThreads(CharType.LETTER));
        Thread numberThread = new Thread(new PalmerThreeThreads(CharType.NUMBER));
        Thread symbolThread = new Thread(new PalmerThreeThreads(CharType.SYMBOL));
        
        //Starts executing all three threads simultaneously.
        letterThread.start();
        numberThread.start();
        symbolThread.start();
    }
}
