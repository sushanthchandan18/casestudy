package caseStudy;
import java.io.*;
class FileManager {
    void writeToFile(String data) {
        try {
            FileWriter fw = new FileWriter("members.txt", true);
            fw.write(data + "\n");
            fw.close();
        } catch (IOException e) {
            System.out.println("File Error!");
        }
    }
}
