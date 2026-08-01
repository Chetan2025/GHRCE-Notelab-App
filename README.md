# GHRCE-NoteLab

GHRCE-NoteLab ek Android app hai jo GHRCE study material ko clean UI ke saath browse karne ke liye bana hai. App ka focus notes, practical files, PYQs aur PDF viewing par hai. Backend side par ek chhota FastAPI service hai jo app ko data provide karta hai.

## Ye App Kya Karta Hai

- Splash screen se app start hoti hai.
- Home screen par Notes, Practical, PYQ aur Download ke quick actions milte hain.
- File list screens se PDF items open hote hain.
- PDF viewer selected file ko full-screen style me dikhata hai.
- App backend se version/material data fetch karta hai.

## Main Flow

1. SplashActivity app launch par open hoti hai.
2. MainActivity home screen dikhata hai.
3. Notes, Practical aur PYQ se related list screens open hoti hain.
4. Kisi file ko select karne par PDF download hota hai aur PdfViewerActivity me open hota hai.
5. DownloadActivity downloaded files ka screen handle karti hai.

## Project Structure

- app/ghrce/app/src/main/java/com/example/ghrce/ - Android app source code
- app/ghrce/app/src/main/res/ - Android layouts, drawables, colors aur launcher assets
- backend/ - FastAPI backend
- backend/main.py - backend entry point
- backend/notes/ - API router aur related backend logic
- backend/utils/ - database aur settings helpers

## UI Style

Is repo me UI ko simple button layout se cleaner card-based design me update kiya gaya hai. Splash, home, file list aur PDF viewer me same visual language use hoti hai taaki app zyada polished lage.

Reference UI assets aur drawables external design folder se reuse kiye gaye the, lekin app logic aur data flow ko change nahi kiya gaya.

## Backend

Backend FastAPI par based hai. `backend/main.py` app create karta hai, CORS enable karta hai aur `notes_router` ko `/ghrce` prefix ke saath mount karta hai.

## Build And Run

### Android App

1. Android Studio me `app/ghrce` project open karo.
2. Gradle sync hone do.
3. App ko emulator ya device par run karo.

### Backend

1. `backend` folder me jao.
2. Python environment activate karo.
3. Server run karo with Uvicorn.

Example:

```bash
uvicorn main:app --reload
```

## Important Notes

- App ki core logic ko touch nahi kiya gaya hai.
- UI changes mainly splash, home, file list aur PDF viewer par applied hain.
- Internet permission required hai kyunki app remote data fetch karti hai.
