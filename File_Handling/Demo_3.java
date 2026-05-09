package File_Handling;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Demo_3 {
    public static void main(String[] args) throws IOException {
        String path1 = "C:\\Users\\rajgi\\OneDrive\\Desktop\\Java\\File_Handling\\Input.txt";
        String path2 = "C:\\Users\\rajgi\\OneDrive\\Desktop\\Java\\File_Handling\\Output.txt";

        FileReader fr = null;
        FileWriter fw = null;

        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;

            while((data = fr.read()) != -1 ) {
                fw.write(data);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        finally {
            try {
                if(fr != null) fr.close();
                if(fw != null) fw.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("Data Transfered sucessfully....");
    }
}
