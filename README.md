# LibretroKiroEmu

LibretroKiroEmu is a lightweight, high-performance JNI and C++ bridge library for Android that simplifies loading and running classic game cores using the Libretro API. It manages audio output, OpenGL ES video rendering, controller inputs, and save state serialization natively.

## Features

* **OpenGL ES Rendering:** Smooth video display for 2D and 3D hardware-accelerated Libretro cores.
* **Audio Pipeline:** Low-latency audio playback integrated using Google Oboe (AAudio/OpenSL ES).
* **Gamepad & Touch Input:** Easy routing of physical keys, touch events, and analog stick motions.
* **Savestate Support:** Native serialization and deserialization of emulator states and SaveRAM (SRAM).
* **Multi-Disk Support:** Dynamic disk swapping for multi-disk games.
* **Core Configurations:** Simple querying and updates for core-specific runtime variables.

## Supported Cores

LibretroKiroEmu has been tested with popular emulation cores, including:
* NES (fceumm, Nestopia, QuickNES)
* SNES (Snes9x)
* Game Boy / Game Boy Color / Game Boy Advance (Gambatte, mGBA)
* Sega Genesis / Master System (Genesis Plus GX, Picodrive)
* PlayStation 1 (PCSX ReARMed)
* PSP (PPSSPP)
* Nintendo DS (DeSmuME, melonDS)
* Arcade (FBNeo)

## Setup

You can import LibretroKiroEmu into your Android project using Gradle via JitPack.

Add the JitPack repository to your root `build.gradle` or `settings.gradle`:

```kotlin
dependencyResolutionManagement {
    repositories {
        ...
        maven { url = uri("https://jitpack.io") }
    }
}
```

Then, add the dependency to your application's `build.gradle`:

```kotlin
dependencies {
    implementation("com.github.kirozxy:LibretroKiroEmu:1.0.0")
}
```

---

*This library is built upon the architectural foundations of [LibretroDroid](https://github.com/Swordfish90/LibretroDroid) by Filippo Scognamiglio.*
