# Lab 17 — Maîtriser les BroadcastReceiver en Android

> **Cours** : Programmation Mobile — Android avec Java  
> **Étudiante** : CHAIMAA ELGADAOUI  
> **Package** : `ma.ensa.lab17`  
> **Minimum SDK** : API 24 (Android 7.0)

---

## Objectif

Créer une application Android **ReceiverDemo** qui illustre le fonctionnement complet des `BroadcastReceiver` : réception d'événements système, envoi de broadcasts personnalisés, et gestion du cycle de vie des composants.

---

## 📁 Structure du projet

```
ma.ensa.lab17/
├── MainActivity.java           # Activity principale — gestion dynamique
├── AirplaneModeReceiver.java   # Receiver dynamique — mode avion
├── BootReceiver.java           # Receiver statique — démarrage téléphone
├── CustomEventReceiver.java    # Receiver custom — broadcast interne
│
res/
├── layout/
│   └── activity_main.xml       # UI Material Design 3
├── values/
│   ├── strings.xml             # Toutes les chaînes externalisées
│   └── themes.xml              # Thème Material3
└── AndroidManifest.xml         # Déclarations + permissions
└── demo_lab17.mp4        # Démonstration vedio 
```

---

## Fonctionnalités

### 1. Receiver Dynamique — Mode Avion
- Écoute `Intent.ACTION_AIRPLANE_MODE_CHANGED`
- Enregistré/désenregistré depuis `MainActivity` via `registerReceiver()` / `unregisterReceiver()`
- Actif **uniquement quand l'Activity est vivante** → préserve la batterie
- Affiche un Toast + met à jour le journal horodaté

### 2. Receiver Statique — Boot Completed
- Écoute `Intent.ACTION_BOOT_COMPLETED`
- Déclaré dans `AndroidManifest.xml` → fonctionne **même si l'app est fermée**
- Affiche un Toast avec la date et l'heure du démarrage

### 3. Custom Broadcast — Communication interne
- `MainActivity` envoie un broadcast personnalisé via `sendBroadcast()`
- `CustomEventReceiver` le reçoit et affiche le message
- Action : `ma.ensa.lab17.CUSTOM_EVENT`

### 4. Journal des événements
- Historique horodaté `[HH:mm:ss]` de tous les événements
- Compteur mis à jour en temps réel via un `Chip` Material
- Insertions en tête de liste (événements récents en premier)




---

## 🛠️ Installation & Configuration

### Prérequis
- Android Studio Hedgehog ou supérieur
- JDK 17+
- Émulateur ou appareil Android API 24+

### Dépendances `build.gradle (app)`
```gradle
dependencies {
    implementation 'androidx.appcompat:appcompat:1.7.0'
    implementation 'com.google.android.material:material:1.12.0'
    implementation 'androidx.coordinatorlayout:coordinatorlayout:1.2.0'
}

### Permission `AndroidManifest.xml`
```xml
<uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED"/>
```
---

## 👩‍💻 Auteure

| Champ | Valeur |
|---|---|
| **Nom** | CHAIMAA ELGADAOUI |
| **Cours** | Programmation Mobile : Android avec Java |
| **Lab** | LAB 17 — BroadcastReceiver |
| **Année** | 2025 / 2026 |

---

*ReceiverDemo — Lab 17 · CHAIMAA ELGADAOUI*