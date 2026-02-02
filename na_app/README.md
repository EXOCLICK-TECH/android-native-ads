# 🚀 ExoClick Android App - TEST

## ⚠️ Important: Use Android Studio (Recommended)

Due to Java version compatibility issues, **the best way to build this project is using Android Studio**, which automatically handles all Gradle configuration.

## Option 1: Android Studio (Easiest & Recommended) ✅

### Steps:
1. **Open Android Studio**
2. **File > Open** and select the `na_app` project directory
3. Wait for Android Studio to sync Gradle automatically
4. **Build > Make Project** 
5. **Run > Run 'app'**

### Why This Works:
- Android Studio includes the correct JDK and Gradle versions
- Automatic Gradle wrapper setup
- No manual configuration needed

---

## Option 2: Command Line (If you prefer Terminal)

### Prerequisites:
```bash
# Check Java version (need 17+)
java -version

# Expected output: OpenJDK 17.x or higher
```

### Build Steps:

```bash
cd /path/to/na_app

# Delete old Gradle cache if it exists
rm -rf ~/.gradle ~/.gradle/caches

# Sync and build using Android Studio's Gradle (macOS)
open -a "Android Studio" .

# Or build with command line (after Gradle is cached):
./gradlew build
./gradlew assembleDebug
```

---

## Project Configuration

The project uses:
- **Gradle**: 8.4
- **Android Plugin**: 8.2.0  
- **Kotlin**: 1.9.20
- **Compile SDK**: 35 (Android 15)
- **Min SDK**: 24 (Android 7.0)
- **Java**: 17.x (Temurin)

---

## Troubleshooting

### Problem: Gradle cache errors
**Solution:** Delete the cache and rebuild in Android Studio
```bash
rm -rf ~/.gradle
# Then open in Android Studio and let it re-download
```

### Problem: "Unsupported class file major version 65"
**Solution:** This is a Java/Gradle version mismatch
- Use Android Studio's built-in JDK
- Don't use system Java directly

### Problem: Project won't sync in Android Studio
**Solution:**
1. **File > Invalidate Caches > Invalidate and Restart**
2. **File > Sync Now**
3. Wait for download to complete

---

## Building for Distribution

### Debug APK
```bash
./gradlew assembleDebug
# Output: app/build/outputs/apk/debug/app-debug.apk
```

### Release APK (Requires signing key)
```bash
./gradlew assembleRelease
# Output: app/build/outputs/apk/release/app-release.apk
```

---

## Project Structure

```
na_app/
├── app/
│   ├── src/main/
│   │   ├── java/com/exoclick/adtest/
│   │   │   ├── MainActivity.kt
│   │   │   └── WebViewInterface.kt
│   │   ├── res/
│   │   │   ├── layout/activity_main.xml
│   │   │   └── values/{colors,strings,themes}.xml
│   │   ├── assets/
│   │   │   └── exoclick_ads.html
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── gradle/wrapper/
│   └── gradle-wrapper.properties
├── build.gradle
├── settings.gradle
└── README.md
```