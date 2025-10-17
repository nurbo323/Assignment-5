# 🏠 Smart Home Automation System

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white)
![Design Patterns](https://img.shields.io/badge/Patterns-Decorator%20%2B%20Facade-blue)

**SDP Assignment 5 | Variant 1**

---

## Overview

This Java project demonstrates a **Smart Home Automation System** built using two powerful Design Patterns:

- **Decorator Pattern** — for adding new device features dynamically
- **Facade Pattern** — for simplifying high-level user control

The system manages multiple smart devices such as **Lights**, **Music System**, **Thermostat**, and **Security Camera**, providing both flexibility and simplicity.

---

## Design Patterns Used

### 1️⃣ Decorator Pattern

> Attach additional responsibilities to an object dynamically.

The Decorator Pattern allows adding new capabilities to devices without modifying their original classes. Users can "wrap" devices with one or more decorators at runtime.

#### Implemented Decorators

| Decorator Class | Description |
|----------------|-------------|
| `VoiceControlDecorator` | Adds simulated voice-command support |
| `EnergySavingDecorator` | Enables power optimization |
| `RemoteAccessDecorator` | Allows remote (internet) control |

#### Example Usage

Device smartLight = new EnergySavingDecorator(
new VoiceControlDecorator(
new Light()
)
);


➡ Multiple decorators can be stacked in any order.

---

### 2️⃣ Facade Pattern

> Provide a unified interface to a set of interfaces in a subsystem.

The Facade Pattern hides internal complexity and offers a simple interface for controlling multiple devices. It provides high-level commands such as:

- `startPartyMode()`
- `activateNightMode()`
- `leaveHome()`

**Class:** `HomeAutomationFacade.java`  
Handles coordination between all decorated devices.

---

## System Components

| Component Type | Class Name | Responsibility |
|---------------|------------|----------------|
| Interface | `Device` | Defines `operate()` |
| Concrete Device | `Light` | Turns on/off |
| Concrete Device | `MusicSystem` | Plays or stops music |
| Concrete Device | `Thermostat` | Controls temperature modes |
| Concrete Device | `SecurityCamera` | Enables/disables surveillance |
| Abstract Decorator | `DeviceDecorator` | Base for all decorators |
| Decorator | `VoiceControlDecorator` | Adds voice command simulation |
| Decorator | `EnergySavingDecorator` | Adds power optimization |
| Decorator | `RemoteAccessDecorator` | Adds remote control support |
| Facade | `HomeAutomationFacade` | Simplifies complex interactions |
| Demo | `Main` | Runs the system and showcases modes |

---

## Program Flow

1. Create base device objects.
2. Wrap them with decorators dynamically.
3. Pass decorated devices to `HomeAutomationFacade`.
4. Call high-level methods to control the smart home.

---

## Demonstration (Main Output)

=== Smart Home Automation System ===

--- Testing Basic Devices ---
💡 Light: Turning ON
🎵 Music System: Playing music
🌡️ Thermostat: Setting temperature to 22°C
📹 Security Camera: Recording enabled

--- Testing Decorated Devices ---
💡 Light: Turning ON
➕ Energy Saving mode enabled
➕ Voice Control activated

🎵 Music System: Playing music
➕ Energy Saving mode enabled
➕ Remote Access enabled

🎉 === PARTY MODE ACTIVATED ===
💡 Light: Turning ON
➕ Energy Saving mode enabled
➕ Voice Control activated
🎵 Music System: Playing music
➕ Energy Saving mode enabled
➕ Remote Access enabled
Party mode: Lights dimmed, music at high volume!

🌙 === NIGHT MODE ACTIVATED ===
💡 Light: Turning OFF
🌡️ Thermostat: Eco mode enabled
📹 Security Camera: Recording enabled
Night mode: All set for sleep!

🚪 === LEAVING HOME MODE ===
💡 Light: Turning OFF
🎵 Music System: Stopped
🌡️ Thermostat: Turning OFF
📹 Security Camera: Recording enabled
All devices secured. Have a safe trip!

=== Demo Complete ===



---

## Extensibility

**To add a new device**, just create a new class:

class SmartTV implements Device { ... }


**To add a new decorator**, extend:

public class ScheduleDecorator extends DeviceDecorator { ... }


➡ No existing code needs modification.

---

## Key Concepts Explained

### Why Decorator Pattern?

- Promotes the **Open/Closed Principle** — open for extension, closed for modification.
- Enables runtime flexibility by combining decorators in any order.

### Why Facade Pattern?

- Simplifies complex subsystem usage.
- Provides a clean, high-level interface (`homeSystem.startPartyMode();`).

---

## How to Run

1. Clone or download the repository.
2. Open the project in **IntelliJ IDEA** or **VS Code**.
3. Compile and run `Main.java`: javac devices/.java decorators/.java facade/*.java Main.java java Main

4. Observe console output for device interactions and mode activations.

---

## Project Structure

SmartHomeSystem/
├── devices/
│ ├── Device.java
│ ├── Light.java
│ ├── MusicSystem.java
│ ├── Thermostat.java
│ └── SecurityCamera.java
├── decorators/
│ ├── DeviceDecorator.java
│ ├── VoiceControlDecorator.java
│ ├── EnergySavingDecorator.java
│ └── RemoteAccessDecorator.java
├── facade/
│ └── HomeAutomationFacade.java
└── Main.java
---

## Conclusion

This project successfully demonstrates combining **Decorator** and **Facade** patterns to build a modular, extensible, and user-friendly Smart Home Automation System. It fully meets all assignment requirements while remaining simple and maintainable.

---

## 👤 Author

**Amangeldinov Nurbol**  
GitHub: [@nurbo323](https://github.com/nurbo323/Assignment-5.git)

---

Made for SDP Course • Fall 2025