# Notesy - Media Notes App

**Notesy** is a clean, aesthetic Android application for managing multimedia notes. It features a sleek beige and brown design and integrates modern Android APIs for a premium user experience.

## ✨ Features

- **Multimedia Notes**: Save notes with titles, descriptions, and images.
- **Aesthetic UI**: Custom-designed beige and brown theme.
- **Smart Reminders**: Periodic background notifications via WorkManager.
- **Shake-to-Refresh**: Shake your device to refresh the notes list or detect motion.
- **Local Persistence**: Securely stores data in a SQLite database (`NotesDB_25`).

## 🛠️ Technology Stack

- **Lanuage**: Java
- **Database**: SQLite
- **Architecture**: Layered (Activity, Adapter, Worker, Data)
- **APIs**: WorkManager, SensorManager, NotificationManager, MediaStore

## 🚀 Installation & Setup

To get the project running locally, follow these steps:

### Prerequisites

- **Android Studio** (Koala or later recommended)
- **Android SDK** 34+
- **JDK** 17+

### Step-by-Step Guide

1. **Clone the repository:**
   ```bash
   git clone https://github.com/yourusername/notesy.git
   cd notesy
   ```

2. **Open in Android Studio:**
   - Launch Android Studio.
   - Click on **Open** and select the `notesy` project folder.

3. **Sync Gradle:**
   - Android Studio will automatically sync the project. If not, click the **Sync Project with Gradle Files** icon in the toolbar.

4. **Build the Project:**
   - Go to **Build > Make Project** or press `Ctrl + F9`.

5. **Run the App:**
   - Connect a physical device or start an emulator.
   - Click the **Run** button (green play icon) or press `Shift + F10`.

## 📂 Project Structure

- `app/src/main/java/com/example/notesy/`: Contains all Java source files.
- `app/src/main/res/layout/`: XML layout files for activities and list items.
- `app/src/main/res/values/`: Resource files for colors, themes, and strings.

## 📝 License

This project is developed as part of a MADL assignment.
