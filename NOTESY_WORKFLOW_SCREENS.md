# Notesy App - UI & Workflow Documentation

The following sections describe the main user interface and workflow of the **Notesy** Multimedia Note-Taking application.

---

### 1. Add Note Screen (Initial State)
This is the primary interface where users create new notes. It features a clean **Beige and Brown** aesthetic with Material3 components.

**Features:**
- **Input Fields:**
  - **Note Title:** For the subject of the note.
  - **Note Content:** For detailed text.
- **Priority Selection:** A dropdown/radio group to set the note's urgency.
- **Media Actions:**
  - **"Capture Image" button:** Opens the system camera.
  - **"Select Image" button:** Opens the system gallery.
- **Primary Actions:**
  - **"Save Note" button:** Persists the note to the SQLite database.
  - **"View All Notes" button:** Navigates to the notes list screen.

**Behavior:**
- The image preview container shows a placeholder or "No Image Selected" initially.
- The **Priority** field defaults based on the assignment logic (Roll No 25 % 3).
- User must enter a title and content to enable saving.

---

### 2. Add Note Screen (Filled Data)
This screen shows the form after the user has input their data and captured an image.

**Features:**
- **Populated Fields:**
  - Title: "MADL Assignment 2 Review"
  - Content: "Implementing SQLite and WorkManager for periodic reminders."
- **Image Preview:** Displays a thumbnail of the captured multimedia (camera/gallery).
- **Highlighted Priority:** Correctly labeled (e.g., "Medium" for Roll No 25).

**Behavior:**
- The `image_path` is internally stored once the image is selected.
- Clicking **"Save Note"** triggers a `DatabaseHelper.addNote()` call.
- A **Success Toast** appears, and the user can now view the note in the list.

---

### 3. Image Capture / Selection (Media Workflow)
Unlike a location fetch, Notesy focuses on visual persistence.

**Features:**
- **Camera Integration:** Intent to `MediaStore.ACTION_IMAGE_CAPTURE`.
- **Gallery Integration:** Intent to `PickVisualMedia` / `GET_CONTENT`.
- **System Permissions:** Handles `CAMERA` and `READ_EXTERNAL_STORAGE` requests at runtime.

**Behavior:**
- The selected high-resolution image is resized/previewed within the app's UI.
- The file URI is passed to the database object for storage.

---

### 4. View Notes Screen (Lists & Interactions)
This screen displays all saved multimedia notes in a organized, aesthetic list.

**Features:**
- **RecyclerView Implementation:** Each note item card displays:
  - **Title & Content snippet.**
  - **Image Thumbnail:** If an image was attached.
  - **Priority Tag:** Color-coded (Brown/Beige tones) reflecting urgency.
  - **Creation Timestamp.**
- **Shake Detection:** Uses the device **Accelerometer** sensor.
  - **Behavior:** Shaking the device triggers a "List Refreshed" vibration and reloads the current notes from the database.

**Behavior:**
- Dynamically loads data from the `notes_25` SQLite table.
- Clicking an item can open a "Note Details" view (optional extension).

---

### Overall Workflow Summary
**Enter Details** → **Capture/Select Image** → **Set Priority** → **Click "Save Note"** → **Data Stored in SQLite (table notes_25)** → **View in List** → **Periodic Reminders Scheduled (WorkManager)** → **Shake to Refresh List**.
