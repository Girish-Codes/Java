package File_Handling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo_2 {
    public static void main(String[] args) throws IOException {
        String path1 = "C:\\Users\\rajgi\\OneDrive\\Desktop\\Java\\File_Handling\\Input.txt";
        String path2 = "C:\\Users\\rajgi\\OneDrive\\Desktop\\Java\\File_Handling\\Output.txt";

        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);

        int data;

        while((data = fis.read()) != -1) {
            fos.write(data);
        }

        fis.close();
        fos.close();
    }
}
