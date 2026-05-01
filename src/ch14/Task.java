package ch14;

import java.time.LocalDate;

public class Task 
{
    private String title;
    private String description;
    private LocalDate dueDate;
    private String subject;
    private boolean completed;

    public Task(String title, String description, LocalDate dueDate, String subject) 
    {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.subject = subject;
        this.completed = false;
    }

    public String getTitle() 
    { 
    	return title;
    }
    public String getDescription() 
    { 
    	return description; 
    }
    public LocalDate getDueDate() 
    { 
    	return dueDate; 
    }
    public String getSubject() 
    { 
    	return subject;
    }
    public boolean isCompleted() 
    { 
    	return completed; 
    }

    public void setTitle(String title) 
    { 
    	this.title = title; 
    }
    public void setDescription(String description) 
    { 
    	this.description = description; 
    }
    public void setDueDate(LocalDate dueDate) 
    { 
    	this.dueDate = dueDate; 
    }
    public void setSubject(String subject) 
    { 
    	this.subject = subject; 
    }

    public void markComplete() 
    {
        this.completed = true;
    }

    public void markIncomplete()
    {
        this.completed = false;
    }

    public boolean isOverdue() 
    {
        return !completed && dueDate.isBefore(LocalDate.now());
    }

    @Override
    public String toString() 
    {
        return title + " (" + subject + ") - Due: " + dueDate +
               (completed ? " [Completed]" : " [Pending]");
    }
}