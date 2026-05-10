package hust.soict.hedspi.garbage;

import java.nio.file.Files;
import java.nio.file.Paths;

@SuppressWarnings("unused")
public class GarbageCreator {
    public static void main(String[] args) throws Exception {
        String filename = "Lab03\\OtherProjects\\hust\\soict\\hedspi\\garbage\\test.exe"; // test.exe is the name or path to an executable file
        byte[] inputBytes = { 0 };
        long startTime, endTime;

        inputBytes = Files.readAllBytes(Paths.get(filename));
        startTime = System.currentTimeMillis();
        String outputString = "";
        for (byte b : inputBytes) {
            outputString += (char) b;
        }
        endTime = System.currentTimeMillis();
        System.out.println(endTime - startTime);
    }
}
