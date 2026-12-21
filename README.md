# SmartWasteSystem

A smart waste management system with a Java backend, MySQL database, and HTML/CSS/JavaScript frontend.

## Project Structure
- `backend/` — Java source files (`Main`, `Admin`, `User`, `WasteEntry`, `Report`, `RewardSystem`, `DBConnection`)
- `database/` — `smartwaste.sql` schema script
- `frontend/` — `index.html`, `style.css`, `script.js`
- `lib/` — MySQL Connector/J (`mysql-connector-j-9.7.0.jar`)

## Setup & Run
1. Import `database/smartwaste.sql` into MySQL.
2. Update your MySQL credentials in `backend/DBConnection.java`.
3. Compile and run the backend:
   ```bash
   javac -cp "lib/mysql-connector-j-9.7.0.jar" backend/*.java
   java -cp "backend;lib/mysql-connector-j-9.7.0.jar" Main
