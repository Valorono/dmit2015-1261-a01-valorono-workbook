# DMIT2015 Lesson 7–10 Practice Activity

## Task Manager: Strategy Pattern, Firebase RTDB, Authentication, and Multi-Tenant Data

## Overview

In this practice activity, you will build a small Task Manager application that follows the same architecture used in Assignment 2.

You will practice:

- Strategy Pattern architecture
- memory-based persistence
- Firebase Realtime Database persistence
- Firebase Authentication
- multi-tenant user-scoped data
- Firebase Realtime Database security rules
- IntelliJ IDEA file templates

This practice activity uses the `Task` domain model.

Assignment 2 uses the `CampusEvent` domain model.

The goal is to understand the workflow before applying the same ideas to Assignment 2.

---

## Important

Use the provided IntelliJ IDEA file templates.

Do not manually copy/paste large sections of code from the instructor demo project.

The templates are designed to scaffold the required structure quickly.

---

## Part 1 — Domain Model

Create the following enum:

```java
public enum TaskPriority {
    Low,
    Medium,
    High
}
```

Create a `Task` domain model with the following fields:

| Field       | Type         |
| ----------- | ------------ |
| id          | String       |
| description | String       |
| priority    | TaskPriority |
| done        | boolean      |

The primary key field must be named:

```text
id
```

---

## Part 2 — Lombok and Validation

Add Lombok annotations to the `Task` class.

Required:

```java
@Data
@NoArgsConstructor
```

Add Jakarta Validation annotations.

Required validation rules:

| Field       | Validation                     |
| ----------- | ------------------------------ |
| description | Required, minimum 3 characters |
| priority    | Required                       |

Validation messages must display in the JSF page.

---

## Part 3 — In-Memory Strategy Implementation

Use the provided IntelliJ IDEA file templates to generate:

* `TaskService`
* `MemoryTaskService`
* `TaskCrudView`
* `manage-tasks.xhtml`

Configure the CRUD view to use:

```java
@Inject
@Named("memoryTaskService")
private TaskService taskService;
```

Test that the application works using in-memory implementation/storage before moving to Firebase.

Required memory features:

* create task
* view tasks
* delete task
* display validation messages

---

## Part 4 — Firebase Realtime Database Setup

Create a Firebase project.

Create a Firebase Realtime Database.

For initial testing, you may start in test mode.

Update your project configuration file with your Firebase Realtime Database base URL.

Open:

```text
src/main/resources/META-INF/microprofile-config.properties
```

Add or update:

```properties
firebase.rtdb.base.url=https://YOUR_PROJECT-default-rtdb.firebaseio.com
```

This value is the base URL for your Firebase Realtime Database.

## Part 5 — Single-Tenant Firebase Service

Use the provided IntelliJ IDEA file template to generate:

```text
FirebaseTaskService
```

Update the CRUD view to use:

```java
@Inject
@Named("firebaseTaskService")
private TaskService taskService;
```

The JSF page should remain unchanged.

Test Firebase CRUD:

* create task
* view tasks
* delete task
* verify records in Firebase Console

Expected single-tenant structure:

```text
Task
 └── {taskId}
```

---

## Checkpoint After Part 5

At this point you should be able to explain:

1. What changed when switching from `MemoryTaskService` to `FirebaseTaskService`?
2. What stayed unchanged?
3. Why does `TaskCrudView` depend on `TaskService` instead of directly on a Firebase implementation?
4. Why does Firebase data remain after the application restarts while the in-memory data does not?

Do not continue to Firebase Authentication until that topic has been covered in class.

## Part 6 — Firebase Authentication

Enable Firebase Authentication in Firebase Console.

Implement or complete the JSF pages for:

* user registration
* user login
* logout

Your application should store the following after login:

* Firebase ID token
* Firebase localId / UID
* email address

Important:

Users must be registered through the JSF application, not manually through Firebase Console.

---

## Part 7 — Multi-Tenant Firebase Service

Complete this part after multi-tenant Firebase has been introduced in class.

Use the provided IntelliJ IDEA file template:

```text
DMIT2015 Model Service Interface FirebaseRTDB Multi-Tenant Data Implementation
```

Generate a multi-tenant Firebase implementation for `Task`.

The multi-tenant service must store task data under the authenticated user's UID.

Expected multi-tenant structure:

```text
multi_tenant_data
 └── Task
      └── {uid}
           └── {taskId}
```

Update the CRUD view to use the multi-tenant service implementation.

The JSF page should still remain unchanged.

---

## Part 8 — Firebase Security Rules

Complete this part after Firebase security rules have been introduced in class.

Configure Firebase Realtime Database security rules so each authenticated user can access only their own data.

Example structure:

```json
{
  "rules": {
    "multi_tenant_data": {
      "Task": {
        "$uid": {
          ".read": "auth != null && auth.uid == $uid",
          ".write": "auth != null && auth.uid == $uid"
        }
      }
    }
  }
}
```

Test that:

* User 1 can see only User 1 tasks
* User 2 can see only User 2 tasks
* User 1 data is not visible to User 2

---

## Part 9 — HTTP Evidence

Create or update an `.http` file to test Firebase REST requests.

Include evidence for:

* successful authenticated request
* blocked unauthorized request

Use this practice to prepare for the Assignment 2 HTTP evidence requirement.

---

## Part 10 — Reflection Questions

Be prepared to answer:

1. What changed when switching from in-memory implementation/storage to Firebase persistence?
2. What changed when switching from single-tenant Firebase to multi-tenant Firebase?
3. What should not change when switching service implementations?
4. Where does the Firebase UID come from?
5. Why are Firebase security rules required?

---

## Bonus Challenges

Complete one or more if you finish early.

### Bonus 1 — Edit Task

Add support for editing existing tasks.

### Bonus 2 — Completed Status

Allow users to mark tasks as completed.

Suggested component:

```xhtml
<p:selectBooleanCheckbox>
```

### Bonus 3 — Confirmation Dialog

Add a delete confirmation dialog.

Suggested component:

```xhtml
<p:confirmDialog>
```

### Bonus 4 — DataFaker

Generate sample tasks using DataFaker.

### Bonus 5 — Sort Tasks

Sort tasks by:

* priority
* description
* completed status

---

## Connection to Assignment 2

This practice activity uses:

```text
Task
```

Assignment 2 uses:

```text
CampusEvent
```

The architecture is the same:

```text
TaskService                  → CampusEventService
MemoryTaskService            → MemoryCampusEventService
FirebaseTaskService          → FirebaseCampusEventService
MultiTenantFirebaseTaskService → MultiTenantFirebaseCampusEventService
manage-tasks.xhtml           → manage-campus-events.xhtml
```

---
