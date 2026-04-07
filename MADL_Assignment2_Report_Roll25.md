# Project Notesy - MADL Assignment 2 Report
**Name:** [User Name]
**Roll No:** 25
**App Name:** Notesy

---

## 1. Database Structure

The application uses **SQLite** for local data persistence, managed by the `DatabaseHelper` class. The database schema is designed according to the assignment requirements, specifically using the table name `notes_25`.

### 1.1. Table Schema: `notes_25`
The table stores multimedia notes with the following columns:

| Column Name | Data Type | Description |
| :--- | :--- | :--- |
| `id` | `INTEGER PRIMARY KEY AUTOINCREMENT` | Unique identifier for each note. |
| `title` | `TEXT` | User-defined title of the note. |
| `content` | `TEXT` | Textual content/description of the note. |
| `image_path` | `TEXT` | File URI path to the captured or selected image. |
| `priority` | `INTEGER` | Derived from Roll No % 3 (High, Medium, Low). |
| `timestamp` | `DATETIME DEFAULT CURRENT_TIMESTAMP` | Internal creation time. |

### 1.2. Implementation Details
The `DatabaseHelper` extends `SQLiteOpenHelper`. It overrides:
- `onCreate()`: Executes the `CREATE TABLE` SQL command.
- `onUpgrade()`: Handles database versioning and migrations.
- `addNote()`: Uses `ContentValues` to insert new records safely.
- `getAllNotes()`: Retrieves records and maps them to a Java object (`Note`).

---

## 2. Background Task Implementation

To fulfill the requirement of periodic reminders, the app utilizes the **WorkManager API**. Unlike standard services, WorkManager ensures tasks run even if the app or device restarts, respecting system battery optimizations.

### 2.1. Periodic Work Request
A `PeriodicWorkRequest` is scheduled in the `MainActivity` with an interval of 1 hour (as per the PRD's "periodic notifications").

```java
PeriodicWorkRequest reminderRequest = new PeriodicWorkRequest.Builder(
        NoteReminderWorker.class,
        1, TimeUnit.HOURS)
        .build();

WorkManager.getInstance(this).enqueueUniquePeriodicWork(
        "NoteReminder",
        ExistingPeriodicWorkPolicy.KEEP,
        reminderRequest
);
```

### 2.2. WorkManager Advantages
- **Survivability:** Survives app kills and device reboots.
- **Constraints:** Can be configured to run only when the device is charging or on Wi-Fi (though currently set to unconditional for reliable testing).
- **Execution:** Managed by the system, reducing battery drain compared to manual background threads.

---

## 3. Notification Implementation

The `NoteReminderWorker` triggers a system notification using `NotificationManager`. Since the app targets Android 8.0 (API 26) and above, a **Notification Channel** is required.

### 3.1. Notification Channel
The channel is created once before the first notification is sent. It defines the importance and visual feedback (vibration, sound) for the user.

```java
// Logic inside NoteReminderWorker.java
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    NotificationChannel channel = new NotificationChannel(
            CHANNEL_ID,
            "Notesy Reminders",
            NotificationManager.IMPORTANCE_DEFAULT
    );
    notificationManager.createNotificationChannel(channel);
}
```

### 3.2. Building the Notification
The `NotificationCompat.Builder` provides a backward-compatible way to show:
- **Title:** "Notesy Reminder"
- **Content:** "Don't forget to check your notes!"
- **Small Icon:** A vector drawable (`ic_notes`) representing the app.
- **Click Action:** (Optional) Can be set to open `NotesListActivity` using a `PendingIntent`.

### 3.3. Execution Trigger
The notification is fired when the WorkManager task executes, ensuring the user receives a nudge to interact with their stored multimedia notes.

---

## 4. Aesthetic & UX Considerations
The app follows a **Clean Aesthetic Beige and Brown** theme, implemented via:
- `colors.xml`: Defining `@color/beige_primary` and `@color/brown_secondary`.
- `Material3 Themes`: Using `Surface` and `OnSurface` colors to maintain a premium, warm feel throughout the UI.
- `Shake Sensors`: Using the Accelerometer to detect shakes, providing an interactive way to refresh the notes list.
