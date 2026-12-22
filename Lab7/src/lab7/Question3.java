/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7;

/**
 *
 * @author zhenming
 */
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.IOException;

public class Question3 {

    public static void main(String[] args) {
        Path write = Path.of("reverse.txt");
        Path read = Path.of("lecturer.txt");
        int num_line = 0;
        try (BufferedReader in = Files.newBufferedReader(read)) {
            while (in.readLine() != null) {
                num_line++;
            }
        } catch (IOException err) {
            System.out.println("Error");
        }
        try (BufferedWriter out = Files.newBufferedWriter(write)) {
            for (int i = 0; i < num_line; i++) {
                String current = null;
                try (BufferedReader in = Files.newBufferedReader(read)){
                for (int j = 1; j <= num_line - i; j++) {
                    current = in.readLine();
                }
                }
                if (current != null) {
                    out.write(current);
                    out.newLine();
                }
            }
        } catch (IOException err) {
            System.out.println("error");
        }
    }
}
