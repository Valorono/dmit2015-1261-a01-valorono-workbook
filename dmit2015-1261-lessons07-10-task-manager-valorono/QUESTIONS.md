**Checkpoint Questions:**

1.) What changed when switching from MemoryTaskService to FirebaseTaskService?
- Answer: When TaskCrudView switched from MemoryTaskService to FirebaseTaskService, the CRUD operations
          become stored in Firebase instead of an in-memory implementation. 

2.) What stayed unchanged?
- Answer: The JSF page: manage-tasks.xhtml does not change. The functionality of the CRUD operations that 
          TaskCrudView used from TaskService remain unchanged as well. 

3.) Why does TaskCrudView depend on TaskService instead of directly on a Firebase implementation?
- Answer: TaskService defines the CRUD operations that TaskCrudView rely on. It separates the UI from the 
          storage implementation in Firebase. Therefore, the implementation can be switched at any time,
          (MemoryTaskService vs. FirebaseTaskService), but the view remains unchanged. 

4.) Why does Firebase data remain after the application restarts while the in-memory data does not?
- Answer: Firebase stores data outside of Java's in-memory storage. When the application restarts, in-memory
          data that was saved is destroyed. Data stored in Firebase is unaffected. 