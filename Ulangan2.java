import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;

public class Ulangan2 {
    
    public class Tabung {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("jari-jari tabung: ");
            double r = input .nextDouble();
            System.out.println("Tinggi Tabung: ");
            double t = input.nextDouble();
            double phi = 22/7;
            double volume = phi * r * r * t;
            System.out.println("Volume Tabung: " + volume);
        }
    }
}
