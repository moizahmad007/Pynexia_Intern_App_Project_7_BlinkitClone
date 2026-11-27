# Blinkit Clone Android App (Kotlin + XML + Firebase)

A starter quick-commerce app with grocery categories, product search, local cart, demo checkout, Firestore product seeding and order records, plus a Firebase Auth login/register screen.

## Setup (Android Studio)
1. Install Android Studio (current stable) and open this folder as a project.
2. Let Gradle sync. Use JDK 17 if prompted.
3. Create a Firebase project at https://console.firebase.google.com/.
4. Add an Android app with package name `com.example.blinkitclone`.
5. Download `google-services.json` and place it in the `app/` folder.
6. In Firebase console, enable Authentication > Email/Password.
7. Create Firestore Database. For a learning demo, use development mode temporarily; before publishing, configure restrictive rules.
8. Sync Gradle and run on emulator or Android device.

## Demo scope
- Catalog/categories/search are built from a local starter list.
- App writes starter catalog items to Firestore on launch.
- Cart is local in-memory state (clears when app process is restarted).
- Checkout writes an order document to Firestore.
- Demo order status is not real courier tracking.
- LoginActivity exists; main app starts directly in demo mode. To require login, route MainActivity to LoginActivity and handle auth state.
- Product images are represented by emoji placeholders.

## Firestore suggested rules (development only—not production)
For initial testing you may use Firebase console test mode. Do not publish with open rules. Use authenticated, ownership-aware rules for production.

## Build
Android Studio > Run (app). No secrets are committed; configure Firebase yourself.
