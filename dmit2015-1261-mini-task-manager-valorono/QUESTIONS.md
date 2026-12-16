Checkpoint Questions:

1.) Why does validation stop the task from being added?

- Answer: When an attempt to add a task is made, validation 
will stop that attempt if the task's description is blank or
the task's priority hasn't been selected from the dropdown (p:selectOneMenu). 
The validation is run /happens before the addTask action method is
invoked and the model updates. 

2.) Why is @SessionScoped used in this version?

- Answer: @SessionScoped is used for the TaskManagerBean to maintain
the UI state and handle actions for one user session each time it is
run. The same session-scoped bean can survive page refreshes and navigation
between pages. The data is normally lost when the HTTP session expires
or is invalidated or the application/server restarts.

3.) What does update="@form" do?

- update="@form" tells PrimeFaces which part of the page to re-render in
the AJAX response (**DOES NOT UPDATE BACKEND/MODEL**)
- The **process** attribute controls which components 
participate in request processing, validation, and model updates.

4.) What does faces-redirect=true do?

- faces-redirect=true enables a new HTTP page request and handles page redirection. When moving to a new page,
faces-redirect=true updates the URL in the address bar to the new page's instead of keeping the previous page's URL.

5.) Why do we need getters and setters for JSF binding?

- Getters and setters are needed for JSF binding. This is because they are required on
managed beans, such as TaskManagerBean so the expression language used to bind between 
the JSF page (ex. task-manager.xhtml) and manage bean (TaskManagerBean) can access the
data properties to read/display and update them. 