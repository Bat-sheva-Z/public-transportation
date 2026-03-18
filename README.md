# Public Transportation System 🚌

> **[עברית למטה](#מערכת-תחבורה-ציבורית-)**

A Java-based public transportation management system built with Maven.  
Supports bus line management, driver/bus tracking, trip scheduling, and real-time arrival queries.

---

## Project Structure

```
demo/
├── src/          # Java source code
├── data/         # Data files
├── target/       # Compiled output (auto-generated, not tracked)
├── .mvn/         # Maven wrapper config
├── pom.xml       # Project dependencies & build config
└── mvnw / mvnw.cmd  # Maven wrapper scripts
```

---

## Data Model

| Entity | Fields |
|---|---|
| **Trip** | id (PK), bus_id (FK), driver_id (FK), line_id (FK), departure_time |
| **Bus** | id (PK), license_plate, capacity |
| **Driver** | id (PK), name, phone, rating |
| **Line** | id (PK), number, origin, destination, stations_list |
| **Station** | id (PK), name, lines_list |
| **StationOnRoute** | id (PK), line_id (FK), station_id (FK), order_in_route |

> `StationOnRoute` is a junction table managing the many-to-many relationship between stations and lines.

---

## Features

### Admin Functions
- Create a new trip
- Add / remove a station from a line (with automatic reordering)

### Passenger Functions ("Kal Kav")
- **Search by Station** – Enter station + line number → get estimated arrival time
- **Search by Line**
  - View current bus positions along the route
  - List all stations on a line
- **Timetables** – All trips / trips at a specific time / last trip of the day

### Assumptions
- Travel time between any two consecutive stations: **1 minute**
- Daily trips are identical every day

---

## Getting Started

### Prerequisites
- Java 11+
- Maven (or use the included `mvnw` wrapper — no installation needed)

### Build & Run

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
cd YOUR_REPO_NAME

# Build
./mvnw clean install      # macOS / Linux
mvnw.cmd clean install    # Windows

# Run
./mvnw spring-boot:run    # or your main class runner
```

---

## Tech Stack

- **Language:** Java
- **Build:** Maven
- **IDE:** VS Code

---

---

# מערכת תחבורה ציבורית 🚌

> **[English above](#public-transportation-system-)**

מערכת Java לניהול תחבורה ציבורית, בנויה עם Maven.  
תומכת בניהול קווים, נהגים, אוטובוסים, נסיעות ושאילתות הגעה בזמן אמת.

---

## מבנה הפרויקט

```
demo/
├── src/          # קוד מקור Java
├── data/         # קבצי נתונים
├── target/       # פלט קומפילציה (נוצר אוטומטית, לא במעקב Git)
├── .mvn/         # הגדרות Maven wrapper
├── pom.xml       # תלויות והגדרות בנייה
└── mvnw / mvnw.cmd  # סקריפטי Maven wrapper
```

---

## מודל הנתונים

| ישות | שדות |
|---|---|
| **נסיעה** | קוד (PK), קוד אוטובוס (FK), קוד נהג (FK), קוד קו (FK), זמן יציאה |
| **אוטובוס** | קוד (PK), לוחית רישוי, מקומות |
| **נהג** | קוד (PK), שם, טלפון, דירוג |
| **קו** | קוד (PK), מספר, מוצא, יעד, רשימת תחנות |
| **תחנה** | קוד (PK), שם, רשימת קווים |
| **תחנה במסלול קו** | קוד (PK), קוד קו (FK), קוד תחנה (FK), מספר התחנה במסלול |

> `תחנה במסלול קו` היא טבלת עזר לניהול קשר הגומלין רבים-לרבים בין תחנות לקווים.

---

## פונקציות

### מנהל
- יצירת נסיעה חדשה
- הוספה/הסרה של תחנה מקו (כולל עדכון אוטומטי של מספור התחנות)

### נוסע ("קל קו")
- **חיפוש לפי תחנה** – מספר תחנה + מספר קו ← מתי האוטובוס יגיע
- **חיפוש לפי קו**
  - מיקום האוטובוסים לאורך ציר הנסיעה
  - רשימת כל תחנות הקו
- **לוחות זמנים** – כל הנסיעות / בשעה מסוימת / נסיעה אחרונה ביום

### הנחות
- זמן נסיעה בין תחנות: **דקה אחת**
- נסיעות זהות בכל יום

---

## הפעלה

```bash
# שכפול
git clone https://github.com/YOUR_USERNAME/YOUR_REPO_NAME.git
cd YOUR_REPO_NAME

# בנייה
./mvnw clean install      # macOS / Linux
mvnw.cmd clean install    # Windows

# הרצה
./mvnw spring-boot:run
```
