package virtualclassroommanager;

import java.util.HashMap;
import java.util.Map;

public class ClassroomManager {
    private static ClassroomManager instance;
    private Map<String, Classroom> classrooms;

    private ClassroomManager() {
        classrooms = new HashMap<>();
    }

    public static ClassroomManager getInstance() {
        if (instance == null) instance = new ClassroomManager();
        return instance;
    }

    public void addClassroom(String name) throws Exception {
        if (classrooms.containsKey(name)) throw new Exception("Classroom [" + name + "] exists.");
        classrooms.put(name, new Classroom(name));
        Logger.log("Classroom [" + name + "] has been created.");
    }

    public Classroom getClassroom(String name) throws Exception {
        Classroom c = classrooms.get(name);
        if (c == null) throw new Exception("Classroom [" + name + "] does not exist.");
        return c;
    }

    public void listClassrooms() {
        if (classrooms.isEmpty()) {
            Logger.log("No classrooms available.");
            return;
        }
        Logger.log("Available Classrooms:");
        classrooms.keySet().forEach(System.out::println);
    }
}
