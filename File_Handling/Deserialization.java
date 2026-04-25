package File_Handling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        String path = "C:\\Users\\rajgi\\OneDrive\\Desktop\\Java\\File_Handling\\Serialization.txt";
        FileInputStream fis = new FileInputStream(path);
        ObjectInputStream ois = new ObjectInputStream(fis);
        Student student = (Student)ois.readObject();
        System.out.println(student);
        ois.close();
    }
}
