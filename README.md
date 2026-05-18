# Nalla Nudi

Nalla Nudi is an offline Android bridge-dictionary for Kannada-medium students moving into English technical vocabulary.

## What is included

- Instant offline term search backed by Room DB
- Bundled Kannada glossary for Science, Math, and Commerce
- Subject filters
- Word of the Day
- Android Text-To-Speech pronunciation for English terms
- My List saving
- Flashcard-style revision for saved difficult words
- Debug APK copied to the project root after build

## Build

Open this folder in Android Studio and run the `app` configuration, or build from PowerShell:

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
.\gradlew.bat assembleDebug
```

The generated APK is available at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

This project was verified with a successful `assembleDebug` build.
