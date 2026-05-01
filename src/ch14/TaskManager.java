package ch14;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskManager 
{
    private List<Task> tasks;

    public TaskManager() 
    {
        tasks = new ArrayList<>();
    }

    public void addTask(Task task) 
    {
        tasks.add(task);
    }

    public void removeTask(Task task) 
    {
        tasks.remove(task);
    }

    public List<Task> getAllTasks() 
    {
        return tasks;
    }

    public List<Task> getTasksBySubject(String subject) 
    {
        return tasks.stream()
                .filter(t -> t.getSubject().equalsIgnoreCase(subject))
                .collect(Collectors.toList());
    }

    public List<Task> getOverdueTasks() 
    {
        return tasks.stream()
                .filter(Task::isOverdue)
                .collect(Collectors.toList());
    }

    public List<Task> getCompletedTasks() 
    {
        return tasks.stream()
                .filter(Task::isCompleted)
                .collect(Collectors.toList());
    }

    public void markTaskComplete(Task task) 
    {
        task.markComplete();
    }
}