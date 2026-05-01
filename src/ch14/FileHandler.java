package ch14;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHandler 
{

    public static void saveTasks(List<Task> tasks, String filename) 
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) 
        {
            for (Task task : tasks) 
            {
                writer.write(task.getTitle() + "," +
                             task.getDescription() + "," +
                             task.getDueDate() + "," +
                             task.getSubject() + "," +
                             task.isCompleted());
                writer.newLine();
            }
        } 
        catch (IOException e) 
        {
            System.out.println("Error saving tasks.");
        }
    }

    public static List<Task> loadTasks(String filename) 
    {
        List<Task> tasks = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) 
        {
            String line;

            while ((line = reader.readLine()) != null) 
            {
                String[] parts = line.split(",");

                Task task = new Task(
                        parts[0],
                        parts[1],
                        LocalDate.parse(parts[2]),
                        parts[3]
                );

                if (Boolean.parseBoolean(parts[4])) 
                {
                    task.markComplete();
                }

                tasks.add(task);
            }

        } catch (IOException e) 
        {
            System.out.println("No saved file found. Starting fresh.");
        }

        return tasks;
    }
}