package me.code.exercises;

import java.io.*;
import java.util.Scanner;

public class TryCatchExercises {

    public static void run() {
        // 1. Skriv kod som skapar en fil och lägger in lite text i filen. Hantera potentiella fel med try/catch. Testa koden genom att avsiktligt få felen att uppstå
        File file = new File("./test.txt");

        try {
            file.createNewFile();
        } catch (Exception exception) {
            exception.printStackTrace();
            return;
        }

        FileWriter writer;
        try {
            writer = new FileWriter(file);
        } catch (IOException exception) {
            System.out.println("Kunde inte skriva till fil.");
            exception.printStackTrace();
            return;
        }

        try {
            writer.append("Hej!\n");
            writer.append("Jag\n");
            writer.append("gillar\n");
            writer.append("Java!\n");
            writer.close();
        } catch (IOException exception) {
            System.out.println("Kunde inte skriva text till fil.");
            exception.printStackTrace();
            return;
        }

        // 2. Skriv kod som läser text från en fil och hantera potentiella fel med try/catch
        try {
            BufferedReader reader = new BufferedReader(new FileReader("./testjjj.txt"));

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }


        } catch (IOException exception) {
            exception.printStackTrace();
            return;
        }
    }
}
