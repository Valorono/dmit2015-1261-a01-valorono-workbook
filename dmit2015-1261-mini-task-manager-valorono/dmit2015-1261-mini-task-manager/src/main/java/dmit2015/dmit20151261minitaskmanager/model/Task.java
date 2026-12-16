package dmit2015.dmit20151261minitaskmanager.model;

import java.util.Date;

public class Task {

    private String description;
    private String priority;
    private boolean done;
    private Date dueDate;

    public Task(String description, String priority, Date dueDate) {
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.done = false;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
