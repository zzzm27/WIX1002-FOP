/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7;

/**
 *
 * @author zhenming
 */
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;
import java.nio.charset.StandardCharsets;

public class Question4 {
    public static void main(String[] args) {
        Path path = Path.of("reverse.txt");
        File file = new File("reverse.txt");
        try (BufferedReader in = Files.newBufferedReader(path)){
            int line = 0;
            while (in.readLine() != null) {
                line++;
            }
            System.out.println("line: " + line);
        }catch(IOException err){
            System.out.println("error: "+ err.getMessage());
        }
        try (Scanner sc = new Scanner(file,StandardCharsets.UTF_8)){
            int num = 0;
            int characters = 0;
            while (sc.hasNext()) {
                if(sc.hasNextInt()){
                    num++;
                    sc.next();
                }
                else{
                    characters++;
                    sc.next();
                }
            }
            System.out.println("Number: " + num);
            System.out.println("Characters: " + characters);
        }catch(IOException err){
            System.out.println("error: "+ err.getMessage());
        }
    }
}
