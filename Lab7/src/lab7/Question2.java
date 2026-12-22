/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7;

/**
 *
 * @author zhenming
 */
import java.util.Scanner;
import java.net.URL;
import java.io.InputStream;
import java.net.URLConnection;
import java.io.IOException;
import java.io.File;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

public class Question2 {

    public static void main(String[] args) {
        File f = new File("index.htm");

        try (PrintWriter in = new PrintWriter(new FileOutputStream(f, false), false, StandardCharsets.UTF_8)) {
            URL u = new URL("https://fsktm.um.edu.my/");
            URLConnection cnn = u.openConnection();
            cnn.setConnectTimeout(5000); // 5 seconds
            cnn.setReadTimeout(5000);
            cnn.setRequestProperty("User-Agent", "Mozilla/5.0");
            InputStream stream = cnn.getInputStream();
            Scanner sc = new Scanner(stream);
            while (sc.hasNextLine()) {
                in.println(sc.nextLine());
            }
        } catch (IOException e) {
            System.out.println("IO Error:" + e.getMessage());
        }
    }
}
