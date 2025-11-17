package org.bsuir.managers;

import com.fatboyindustrial.gsonjavatime.Converters;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.bsuir.pojos.Lesson;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
public class ReadExample {
    public static void main(String[] args) {
        Gson gson = Converters
                .registerLocalTime(new GsonBuilder())
                .create();
        try (Reader reader = new FileReader("lesson.json")) {
            Lesson lesson = gson.fromJson(reader, Lesson.class);
            System.out.println(lesson);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
