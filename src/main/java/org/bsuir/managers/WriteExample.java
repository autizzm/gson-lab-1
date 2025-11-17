package org.bsuir.managers;

import com.fatboyindustrial.gsonjavatime.Converters;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.bsuir.pojos.Lesson;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.util.List;
public class WriteExample {
    public static void main(String[] args) {
        Gson gson = Converters
                .registerLocalTime(new GsonBuilder())
                .setPrettyPrinting()
                .create();

        Lesson lesson = createLesson();
        final String jsonData = gson.toJson(lesson);
        try (FileWriter writer = new FileWriter("lesson.json")) {
            writer.write(jsonData);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private static Lesson createLesson() {
        Lesson lesson = new Lesson();
        lesson.setSubject("Математика");
        lesson.setDuration(LocalTime.of(0, 45));
        lesson.setTopics(List.of("Дискриминант", "Логарифмы", "Теорема Пифагора"));
        return lesson;
    }
}
