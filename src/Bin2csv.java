
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author bitvision
 */
public class Bin2csv {

    static PrintWriter writer;
    static Path path;    
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException{

        if (args.length!=2 && args.length!=3) {
            System.out.println("Bin2csv <file> <file.csv> [<adding offset>]");
            System.out.println("Examples:");
            System.out.println("Bin2csv whatever.bin whatever.csv");
            System.out.println("Bin2csv whatever.bin whatever.csv 1");
            System.exit(1);
        }
        path = Paths.get(args[0]);
        writer = new PrintWriter(args[1], "UTF-8");

        int offset = 0;
        if (args.length==3) {
            offset = Integer.valueOf(args[2]);
        } else {
            offset = 0;
        }

        new Bin2csv(offset);
    }
 
    
    public Bin2csv(Integer offset) throws IOException {
        
        
        byte[] data = Files.readAllBytes(path);
        int counter = 0;
        
        for (byte aByte: data) {
            counter++;
            writer.write(String.format("%3d", (aByte + offset) & 0xFF));
            if (counter!=data.length) {
                if (counter % 4 == 0){
                    writer.println(",");
                } else {
                    writer.write(",");
                }
            }
        }
        writer.close();
    }
    
    
}
