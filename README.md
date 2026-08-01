# NoteLab - Smart Study Material App for Students

<div align="center">

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Python Backend](https://img.shields.io/badge/Python%20Backend-FastAPI%20%7C%20Python%203.11-009688?logo=fastapi&logoColor=white)
![Firebase](https://img.shields.io/badge/Backend-Firebase-FFCA28?logo=firebase&logoColor=black)
![Min SDK](https://img.shields.io/badge/Min%20SDK-23-blue)
![License](https://img.shields.io/badge/License-MIT-green)

NoteLab is an Android app that helps students quickly access Notes, Practicals, and PYQ files in one place.

</div>

---

## About NoteLab

NoteLab is built for college students who need a clean and fast way to browse study materials by subject and year. The app combines Firebase services with a custom Python FastAPI backend to provide a scalable and structured system for managing study resources.

The application offers a modern UI, fast navigation, in-app PDF viewing, offline downloads, and real-time content updates.

## Main goal: reduce time spent searching files and make study content available in a structured format.

## Core Features

- Subject-wise Notes section
- Subject-wise Practicals section
- PYQ navigation by class/year structure
- In-app PDF viewer
- Download and save PDFs for quick local access
- Saved files tab with search and delete support
- Search in list screens for faster filtering
- Pull-to-refresh support
- Theme options: Light, Dark, OLED
- Animated gradient headers and smooth UI transitions
- Right drawer menu with Help and Upload actions

## Tech Stack

- Kotlin + XML views (with Compose dependencies enabled)
- Firebase Realtime Database
- Firebase Storage
- Firebase Analytics
- RecyclerView + Fragment based navigation
- Material Components
- Lottie animations
- Shimmer loading state
- Android PDF Viewer

## App Flow

1. Splash screen
2. Main screen with bottom navigation
3. Sections: Notes, Practical, PYQ, Saved
4. Open files list
5. Read PDF in app viewer
6. Download and manage saved PDFs

## Firebase Data Layout (Expected)

```text
notes/Subject/{SubjectName}/{FileId}
practical/{SubjectName}/{FileId}
PYQ/{YearLevel}/{AcademicYear}/{FileId}
```

Each file object generally contains:

```json
{
  "name": "Example File.pdf",
  "url": "https://..."
}
```

## Project Structure (Important)

```text
app/src/main/java/com/example/studyvalut/
|- activities/        # MainActivity, FilesActivity, UploadActivity, HelpActivity, YearSelectionActivity
|- fragments/         # NotesFragment, PracticalFragment, PYQFragment, SavedFragment
|- adapters/          # SubjectAdapter, FileAdapter
|- models/            # FileModel
|- ui/pdf/            # PdfViewerActivity
|- ui/splash/         # SplashActivity
|- utils/             # ThemeManager, NetworkUtils, PdfDownloadStore

assists/              # README media assets (screenshots + demo video)
```

## Screenshots

### App Preview Gallery

| 1 | 2 | 3 |
|---|---|---|
| ![NoteLab 01](assists/notelab_01.png) | ![NoteLab 02](assists/notelab_02.png) | ![NoteLab 03](assists/notelab_03.png) |
| ![NoteLab 04](assists/notelab_04.png) | ![NoteLab 05](assists/notelab_05.png) | ![NoteLab 06](assists/notelab_06.png) |
| ![NoteLab 07](assists/notelab_07.png) | ![NoteLab 08](assists/notelab_08.png) | ![NoteLab 09](assists/notelab_09.png) |
| ![NoteLab 10](assists/notelab_10.png) | ![NoteLab 11](assists/notelab_11.png) | ![NoteLab 12](assists/notelab_12.png) |

Additional image:

![NoteLab 13](assists/notelab_13.jpg)

### Demo Video

- [Watch app demo video](assists/Screen%20Recording%202026-04-23%20123440.mp4)

## Setup and Run

### Prerequisites

- Android Studio (latest stable recommended)
- JDK 11+
- Android SDK (min SDK 23)
- Firebase project

### Local Run Steps

1. Clone repository

```bash
git clone https://github.com/Chetan2025/GHRCE-NoteLab.git
cd GHRCE-NoteLab
```

2. Open in Android Studio
3. Add your Firebase config file at app/google-services.json
4. Sync Gradle
5. Run on emulator or physical device

## Configuration Notes

- Current app id: com.example.studyvalut
- Compile SDK: 36
- Target SDK: 36
- Min SDK: 23

If you want to publish under your own package name, update namespace and applicationId in app/build.gradle.kts.

## Future Scope

- Smart recommendations for study files
- Better upload moderation workflow
- Favorites and tags for saved content
- Optional authentication for controlled access
- Improved offline metadata cache

## Contributing

Contributions are welcome.

1. Fork this repository
2. Create a feature branch
3. Commit your changes
4. Push branch and open a PR

## License

This project is licensed under the MIT License. See LICENSE for details.

## Author

- GitHub: [@Chetan2025](https://github.com/Chetan2025)
- Repository: [GHRCE-NoteLab](https://github.com/Chetan2025/GHRCE-NoteLab)
