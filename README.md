# Attack on Titan: Tower Defense Game

## 📌 Overview
This project is an object-oriented, Java-based strategic tower defense game inspired by the anime "Attack on Titan". The objective is to manage resources and defend city walls against waves of varying Titans by strategically deploying specialized weapons across multiple lanes.

## 🛠️ Project Features & Development Steps

* **1. Core Game Engine Architecture**
  * Designed a robust Object-Oriented backend (`game.engine`) utilizing inheritance and interfaces for game entities.
  * Implemented distinct Titan types (Pure, Armored, Colossal, Abnormal) with unique movement, damage, and health attributes.
  * Developed defensive Weapons (Piercing Cannon, Sniper Cannon, Volley Spread, Wall Trap) using a Factory design pattern (`WeaponFactory`).

* **2. Battle & Lane Management**
  * Created a central `Battle` controller to manage game turns, battle phases, and player resource accumulation.
  * Built a dynamic lane-based combat system where Titans advance and Weapons automatically engage targets based on game logic.
  * Managed wall integrity (health) and tracked danger levels per lane to determine game-over conditions.

* **3. Dynamic Data Loading**
  * Developed a `DataLoader` utility to parse configuration files (`titans.csv` and `weapons.csv`), making entity statistics dynamic rather than hardcoded.

* **4. Strict Game Logic & Exceptions**
  * Enforced strict gameplay rules by creating and implementing custom exceptions (e.g., `InsufficientResourcesException`, `InvalidLaneException`, `InvalidCSVFormat`) to prevent illegal moves.

* **5. Graphical User Interface (GUI)**
  * Built an immersive visual frontend using JavaFX (`game.gui`).
  * Integrated visual assets (sprites, backgrounds), styled the application using CSS, and seamlessly linked the visual components to the backend game engine.

* **6. Testing & Quality Assurance**
  * Validated all core mechanics against strict JUnit test suites (Milestone 1 & Milestone 2 Tests) to ensure the engine was bug-free and fully compliant with project requirements.

## 🚀 Technologies Used
* **Programming Language:** Java (OOP principles)
* **GUI Framework:** JavaFX
* **Testing:** JUnit
* **Data Management:** CSV Parsing
