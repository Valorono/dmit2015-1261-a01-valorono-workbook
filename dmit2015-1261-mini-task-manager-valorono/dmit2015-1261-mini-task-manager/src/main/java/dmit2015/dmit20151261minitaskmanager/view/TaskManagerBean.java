package dmit2015.dmit20151261minitaskmanager.view;

import dmit2015.dmit20151261minitaskmanager.model.Task;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Named
@SessionScoped
public class TaskManagerBean implements Serializable {

    private String newTaskDescription;
    private String selectedPriority;
    private Date selectedDueDate;
    private List<Task> tasks = new ArrayList<>();

    public void addTask() {

        Task newTask = new Task (newTaskDescription, selectedPriority, selectedDueDate);
        tasks.add(newTask);

        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Task added: " + newTaskDescription));

        newTaskDescription = "";
        selectedPriority = "";
    }

    public void removeTask(Task task) {
        tasks.remove(task);

        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Task removed"));
    }

    public String viewSummary() {
        return "task-summary?faces-redirect=true";
    }

    public long getCompletedTaskCount() {
        return tasks.stream()
                .filter(Task::isDone)
                .count();
    }

    public int getTotalTaskCount() {
        return tasks.size();
    }

    public String getNewTaskDescription() {
        return newTaskDescription;
    }

    public void setNewTaskDescription(String newTaskDescription) {
        this.newTaskDescription = newTaskDescription;
    }

    public String getSelectedPriority() {
        return selectedPriority;
    }

    public void setSelectedPriority(String selectedPriority) {
        this.selectedPriority = selectedPriority;
    }

    public Date getSelectedDueDate() {
        return selectedDueDate;
    }

    public void setSelectedDueDate(Date selectedDueDate) {
        this.selectedDueDate = selectedDueDate;
    }

    public List<Task> getTasks() {
        return tasks;
    }
}
