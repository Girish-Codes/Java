package File_Handling;

import java.io.File;
import java.io.IOException;

public class File_Methods {
    public static void main(String[] args) throws IOException {
        String path = "C:\\D Drive\\Kodnest\\Input.txt";
        File file = new File(path);

        System.out.println(file.canRead());
        System.out.println(file.canWrite());
        System.out.println(file.canExecute());
        System.out.println(file.getAbsolutePath());
        System.out.println(file.getCanonicalPath());
        System.out.println(file.isFile());
        System.out.println(file.isDirectory());
        System.out.println(file.exists());
    }
    
}
