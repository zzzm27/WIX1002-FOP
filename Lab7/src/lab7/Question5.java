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
import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;

public class Question5 {
    public static void main(String[] args) {
        File file = new File("person.dat");
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))){
            int num_record = in.readInt();
            String[] name = new String[num_record];
            int[] age = new int[num_record];
            char[] gender = new char[num_record];
            for (int i = 0; i < num_record; i++) {
                name[i] = in.readUTF();
                age[i] = in.readInt();
                gender[i] = in.readChar();
            }
            for (int i = 0; i < num_record-1; i++) {
                for (int j = i+1; j < num_record; j++) {
                    String tempS;
                    int tempI;
                    char tempC;
                    if(name[i].compareToIgnoreCase(name[j]) > 0){
                        tempS = name[i];
                        name[i] = name[j];
                        name[j] = tempS;
                        
                        tempI = age[i];
                        age[i] = age[j];
                        age[j] = tempI;
                        
                        tempC = gender[i];
                        gender[i] = gender[j];
                        gender[j] = tempC;
                    }
                }
            }
            for (int i = 0; i < num_record; i++) {
                System.out.print(name[i]+" ");
                System.out.print(age[i]+" ");
                System.out.println(gender[i]);
            }
        }catch(IOException err){
            System.out.println("error: "+ err.getMessage());
        }
    }
}
