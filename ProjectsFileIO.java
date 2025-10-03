import java.io.*;
import java.util.List;

public class ProjectsFileIO implements Serializable {


    /**
     * Call this method before the application exits, to store the users and projects,
     * in serialized form.
     */
    public static void serializeToFile(File file, List<model.Project> data) throws IOException {
        // ...

        if (!file.exists()) {
            file.createNewFile();
        }
        try
            (java.io.ObjectOutputStream outPut = java.io.ObjectOutputStream(new FileOutputStream(file))){
            outPut.writeObject(data);
        }


        // and then, make sure the file always get closed
    }

    /**
     * Call this method at startup of the application, to deserialize the users and
     * from file the specified file.
     */
    @SuppressWarnings("unchecked")
    public static List<model.Project> deSerializeFromFile(File file) throws IOException, ClassNotFoundException {
        if (!file.exists()){
            return null;
        }

        try (java.io.ObjectInputStream input = java.io.ObjectInputStream(new FileInputStream(file))){
            return (List<model.Project>) input.readObject();
        }


        // ...
        // and then, make sure the file always get closed
    }

    private ProjectsFileIO() {
    }
}
