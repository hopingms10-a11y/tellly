# TellyBridge

A Fabric client-side prototype for Minecraft 1.21.11.

## Current status

This is an initial GitHub-ready project scaffold, **not a complete automatic telly implementation yet**. It currently provides a toggleable block-placement helper:

- Press **B** to enable or disable the helper.
- Hold a placeable block in the main hand.
- Aim at a solid block face; the helper attempts to place against that face with a short cooldown.
- It does not automate the telly jump sequence, movement, or camera rotation yet.
- Intended for single-player testing.

## Requirements

- JDK 21
- Minecraft 1.21.11
- Fabric Loader 0.18.6 or newer
- Fabric API 0.141.3+1.21.11

## Build

Windows PowerShell:

```powershell
.\gradlew.bat build
```

The mod JAR is generated in `build/libs/`.

## Import into IntelliJ IDEA

1. Extract this repository ZIP.
2. Open the extracted `TellyBridge` folder in IntelliJ IDEA as a Gradle project.
3. Set Gradle JVM to JDK 21.
4. Run `build` from the Gradle tool window or execute `./gradlew.bat build` in the terminal.

## License

This initial scaffold is original code and is provided under the MIT License. It does not include or redistribute the uploaded Speed Telly source. If Speed Telly code is incorporated later, its GPL-3.0-only license and required attribution notices must be preserved, and the resulting derivative must comply with GPL-3.0-only.
