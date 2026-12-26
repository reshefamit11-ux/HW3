package il.ac.tau.cs.software1.core;

import java.util.List;
import java.util.ArrayList;

public class GameObjects {

    public static <T extends GameObject> List<T> findAll(
            List<? extends GameObject> objects, Class<T> type) {

        List<T> result = new ArrayList<>();

        for (GameObject object : objects) {
            if (type.isInstance(object)) {
                result.add(type.cast(object));
            }
        }

        return result;
    }
}