package ch14;

import java.time.LocalDate;

public class MainTest {
    public static void main(String[] args) 
    {

        TaskManager manager = new TaskManager();

        Task t1 = new Task("Study Java", "Review OOP concepts",
                LocalDate.now().plusDays(2), "CS");
        Task t2 = new Task("Math Homework", "Finish calculus problems",
                LocalDate.now().minusDays(1), "Math");

        manager.addTask(t1);
        manager.addTask(t2);

        manager.markTaskComplete(t1);

        System.out.println("All Tasks:");
        manager.getAllTasks().forEach(System.out::println);

        System.out.println("\nOverdue Tasks:");
        manager.getOverdueTasks().forEach(System.out::println);

        FileHandler.saveTasks(manager.getAllTasks(), "tasks.txt");

        System.out.println("\nLoaded Tasks:");
        FileHandler.loadTasks("tasks.txt").forEach(System.out::println);
    }
}