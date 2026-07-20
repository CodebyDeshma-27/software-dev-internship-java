package storage;

import taskmanager.Task;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "tasks.txt";

    public static void saveTasks(ArrayList<Task> tasks) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Task task : tasks) {

                writer.write(task.getId() + "," +
                             task.getTitle() + "," +
                             task.getDescription() + "," +
                             task.getStatus());

                writer.newLine();

            }

            System.out.println("Tasks saved successfully.");

        }

        catch (IOException e) {

            System.out.println("Error saving tasks.");

        }

    }

    public static ArrayList<Task> loadTasks() {

        ArrayList<Task> tasks = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists())
            return tasks;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 4) {

                    tasks.add(new Task(
                            Integer.parseInt(data[0]),
                            data[1],
                            data[2],
                            data[3]
                    ));

                }

            }

        }

        catch (IOException e) {

            System.out.println("Error loading tasks.");

        }

        return tasks;

    }

}