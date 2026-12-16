# DMIT2015 Lesson 7–10 Practice Activity

## When to Work on This Practice

Do not prioritize this practice over Assignment 1.

Assignment 1 is due Thursday, September 24 at 11:59 PM.

This practice project will be used progressively during Lessons 7–10.
Complete only the parts corresponding to course content that has already
been covered.

Your instructor will indicate which parts to work on during each lesson.

## Task Manager Practice Project

This is your individual private repository for the
**DMIT2015 Lesson 7–10 Task Manager Practice Activity**.

You will use this project throughout Lessons 7–10 to practice:

- Strategy Pattern architecture
- in-memory storage
- Firebase Realtime Database persistence
- Firebase Authentication
- multi-tenant user-scoped data
- Firebase Realtime Database security rules

This practice activity uses the `Task` domain model.

Assignment 2 uses the `CampusEvent` domain model.

---

## Before You Start

1. Accept your GitHub repository invitation if required.
2. Clone your assigned private repository.
3. Open the starter project in IntelliJ IDEA.
4. Reload the Maven project and verify that it runs.
5. Review:

   `Lesson07-10-PracticeActivity.md`

6. Commit and push meaningful progress as you work.

Do not create a replacement repository or initialize another Git
repository inside this project.

---

## Configuration

Open:

```text
src/main/resources/META-INF/microprofile-config.properties
```

Update:

```properties
student.fullname=YOUR_NAME
firebase.rtdb.base.url=https://YOUR_PROJECT-default-rtdb.firebaseio.com
firebase.web.api.key=YOUR_FIREBASE_WEB_API_KEY
```

---

## Important Workflow

Complete the practice in this order:

1. Build and test the memory implementation.
2. Switch to Firebase Realtime Database.
3. Add Firebase Authentication.
4. Convert to multi-tenant user-scoped data.
5. Configure Firebase security rules.

Do not start directly with multi-tenant Firebase.

---

## Connection to Assignment 2

This practice activity prepares you for Assignment 2.

The architecture is similar:

```text
TaskService        → CampusEventService
MemoryTaskService  → MemoryCampusEventService
FirebaseTaskService → FirebaseCampusEventService
manage-tasks.xhtml → manage-campus-events.xhtml
```
