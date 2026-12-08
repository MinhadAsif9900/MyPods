<<<<<<< HEAD
# MyPods
=======
# MyPods

Phase 1 & 2: project setup + premium dark UI with navigation (Home, Earbuds, Watch, Settings).
Earbuds and Watch tabs show **real** paired Bluetooth devices from your phone's system settings - no fake data.

## How to build the APK without installing Android Studio or the Android SDK locally

1. Create a new repository on GitHub (e.g. `MyPods`).
2. On your PC, open a terminal in this folder and run:
   ```
   git init
   git add .
   git commit -m "Initial MyPods app - Phase 1/2"
   git branch -M main
   git remote add origin https://github.com/<your-username>/MyPods.git
   git push -u origin main
   ```
3. Go to your repo on GitHub -> the **Actions** tab. A workflow called "Build MyPods APK" will run automatically.
4. When it finishes (green check), open that run -> scroll down to **Artifacts** -> download `MyPods-debug-apk`.
5. Unzip it, transfer `app-debug.apk` to your phone, and install it (allow "install from unknown sources" if asked).

Every time you push new code to `main`, GitHub will rebuild the APK automatically in the cloud.

## Next phases (not yet built)
- Phase 3: Real Bluetooth connect/disconnect + audio control (play/pause/volume) for earbuds
- Phase 4: Watch data (steps, heart rate, battery) - needs the Ultra 2's protocol identified first
- Phase 5: Watch Face Studio
- Phase 6: Music + notifications
- Phase 7: Battery dashboard + extras
- Phase 8: Testing and final APK
>>>>>>> 2235149 (Initial MyPods app - Phase 1/2)
