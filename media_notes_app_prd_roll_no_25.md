# 📄 Product Requirements Document (PRD)
## 📱 Media Notes App with Sensor & Notifications

---

## 1. Product Overview
The Media Notes App is an Android mobile application developed using Java that enables users to create, store, and manage notes enriched with images. The application integrates background processing and device sensors to provide reminders and interactive features. It uses SQLite for local data storage, WorkManager for background task scheduling, and Sensor APIs for motion detection.

---

## 2. Objective
The objective of this application is to allow users to efficiently store multimedia notes and receive periodic reminders to review them. Additionally, the app enhances user interaction by utilizing the accelerometer sensor to detect device motion.

---

## 3. Target Users
- Students who need to revise notes regularly
- Professionals managing quick information
- General users looking for a simple reminder-based note app

---

## 4. Functional Requirements

### 4.1 User Interface
The application provides a simple and intuitive interface with the following components:
- Input field for Note Title
- Input field for Note Description
- Button to Capture or Select Image
- Button to Save Note
- Button to View Notes
- Notes displayed using RecyclerView for efficient performance

---

### 4.2 Database Implementation
The application uses SQLite for local storage.

- Database Name: NotesDB_25
- Table Name: notes_25

#### Table Schema:
- id (INTEGER PRIMARY KEY AUTOINCREMENT)
- title (TEXT)
- description (TEXT)
- image_path (TEXT)
- date (TEXT)
- priority (TEXT)

#### Personalization Logic:
Roll Number = 25
25 % 4 = 1 → Extra field = priority

---

### 4.3 Note Management
- Users can create notes with text and image
- Notes are stored locally in SQLite database
- Notes can be viewed in a list format
- Each note includes priority information

---

### 4.4 Notification System
Notifications are generated periodically using WorkManager.

#### Notification Logic:
25 % 3 = 1
Notification Message: "Time to read your notes"

#### Behavior:
- Background task runs at fixed intervals
- Checks if notes exist
- Displays notification to remind users

---

### 4.5 Background Task
WorkManager is used to implement background processing.

#### Responsibilities:
- Periodically check stored notes
- Trigger notifications
- Ensure battery-efficient execution

---

### 4.6 Accelerometer Sensor Integration
The app integrates the accelerometer sensor using SensorManager.

#### Functionality:
- Detects device shake or motion
- Displays message: "Device motion detected"
- Optionally refreshes notes list

---

## 5. System Architecture
The application follows a layered architecture:

### Presentation Layer
- Activities
- RecyclerView Adapter

### Business Logic Layer
- WorkManager
- Sensor handling logic

### Data Layer
- SQLiteOpenHelper for database operations

---

## 6. Technologies Used
- Java (Android Development)
- SQLite Database
- WorkManager API
- NotificationManager
- SensorManager (Accelerometer)
- MediaStore API for image capture

---

## 7. Workflow
1. User enters note details
2. User captures/selects an image
3. Note is saved into SQLite database
4. User views notes using RecyclerView
5. Background task runs periodically
6. Notification is triggered
7. Device shake triggers sensor event

---

## 8. Diagrams to Include
- Use Case Diagram
- Class Diagram
- ER Diagram
- System Architecture Diagram
- Sequence Diagram (Save Note & Notification Flow)

---

## 9. Non-Functional Requirements
- Fast database operations
- User-friendly interface
- Reliable notifications
- Efficient background processing

---

## 10. Constraints
- Must use Java for Android development
- Must use SQLite database
- Must implement WorkManager
- Must use accelerometer sensor

---

## 11. Timeline
- Day 1: UI design and database setup
- Day 2: Image integration and saving notes
- Day 3: RecyclerView implementation
- Day 4: WorkManager and notifications
- Day 5: Sensor integration
- Day 6: Testing and documentation

---

## 12. Expected Output
- Functional Android application
- Notes with images stored locally
- Periodic notifications working
- Accelerometer-based interaction implemented
- Clean and responsive UI

---

