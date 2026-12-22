/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7;

/**
 *
 * @author zhenming
 */
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.util.Scanner;

public class Question1 {

    public static void main(String[] args) {

        File file = new File("coursename.dat");

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file,false))) {
            out.writeUTF("Programming I");
            out.writeUTF("Data Structure");
            out.writeUTF("Operating System");
            out.writeUTF("Computing Mathematics I");
        } catch (IOException err) {
            System.out.println("error");
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter course code: ");
        String code = sc.nextLine();
        int bicode = 0;
        switch (code) {
            case ("WXES1116") -> bicode = 1;
            case ("WXES1115") -> bicode = 2;
            case ("WXES1110") -> bicode = 3;
            case ("WXES1112") -> bicode = 4;
        }
        
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))){
            String line = "";
            for (int i = 1; i <= bicode; i++) {
                line = in.readUTF();
            }
            System.out.println(line);
        }catch(IOException er){
            System.out.println("error");
        }
    }
}
