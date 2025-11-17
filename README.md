# Hotel Management System

A small Java Swing desktop application for hotel management (UI screens, basic DB connectivity and a simple dashboard). Intended as a learning / starter project.

## Project overview
- UI: Java Swing classes under `src/hotel/management/system` (examples: `HotelManagementSystem`, `Login`, `DashBoard`).
- DB helper: `Conn` class that creates a JDBC connection and exposes a `Statement`.
- Entrypoints: A few top-level Java classes (check `src/` for `Main.java` or packaged main classes).
- Resources: `icons/` and other UI assets expected on the classpath.

## Prerequisites
- JDK 21+ installed (JDK root path required; do NOT point JAVA_HOME to the `bin` folder).
- Maven (if the project uses Maven). If not using Maven, plain `javac`/`java` will work.
- MySQL (or compatible DB) if you want to use the DB features.

## Recommended environment configuration (Windows)
1. Install JDK (example location): `C:\Program Files\Java\jdk-21`
2. Set system environment variables (do not include `\bin` in JAVA_HOME).

PowerShell (run as Administrator):
```powershell
[Environment]::SetEnvironmentVariable("JAVA_HOME","C:\Program Files\Java\jdk-21","Machine")
$current = [Environment]::GetEnvironmentVariable("Path","Machine")
$javaBin = "C:\Program Files\Java\jdk-21\bin"
if ($current -notlike "*$javaBin*") {
  [Environment]::SetEnvironmentVariable("Path",$current + ";" + $javaBin,"Machine")
}
```

After applying, open a new terminal and verify:
```bat
echo %JAVA_HOME%
java -version
mvn -version
```

Important: If `echo %JAVA_HOME%` shows a path ending with `\bin`, edit JAVA_HOME and remove the trailing `\bin`.

## Build & run

Using Maven (recommended if this is a Maven project):
```bat
cd "C:\Users\venka\IdeaProjects\Hotel Management System"
mvn clean package
REM then run jar (adjust jar name/path as produced)
java -jar target/your-artifact-id-version.jar
```

Without Maven (compile & run raw sources):
```bat
cd "C:\Users\venka\IdeaProjects\Hotel Management System\src"
javac -d ../out $(dir /b /s *.java)
java -cp ../out hotel.management.system.HotelManagementSystem
```

Or run the main class from your IDE (IntelliJ / VS Code / Eclipse).

## Database setup
- Create a MySQL database (example):
```sql
CREATE DATABASE hotelmanagementsystem;
-- create users table / sample data as needed by Login class
```
- Connection URL: use the MySQL JDBC URL format:
```
jdbc:mysql://localhost:3306/hotelmanagementsystem
```
- Do not hard-code DB credentials in source for production. Prefer configuration file or environment variables.

## Notable issues & suggested fixes
- JDBC URL: ensure `Conn` uses `jdbc:mysql://...` (not `jdbc:sql://`).
- Login SQL: replace string-concatenated queries with `PreparedStatement` to avoid SQL injection and quoting bugs.
- Password fields: use `JPasswordField` instead of `JTextField`.
- Splash animation: avoid long blocking loops on the Swing EDT; use `javax.swing.Timer` or background threads that update the UI on the EDT.
- Packaging resources: ensure `icons/` and other resources are on the classpath when creating a JAR.

## Troubleshooting
- "The JAVA_HOME environment variable is not defined correctly": ensure JAVA_HOME points to the JDK root (no `\bin`). If PATH modification warned about truncation earlier, inspect system `Path` variable in the GUI and restore missing entries.
- If Maven still fails after fixing JAVA_HOME, restart your terminal/VS Code and re-run `mvn -version`.

## Git / GitHub (quick)
1. Initialize repo (if needed):
```bat
git init
git add .
git commit -m "Initial commit"
```
2. Create a GitHub repo via web or `gh` CLI.
3. Add remote and push (HTTPS example):
```bat
git remote add origin https://github.com/USERNAME/REPO.git
git branch -M main
git push -u origin main
```
Use SSH url (`git@github.com:USERNAME/REPO.git`) if you prefer SSH keys.

## Security & best practices
- Move DB credentials out of code and into environment variables or a config file excluded from VCS.
- Use prepared statements for DB access.
- Validate and sanitize all user input.
- Do not store plaintext passwords in source or the database.

## Contributing
- Create feature branches per change.
- Commit messages should be descriptive.
- Open PRs for review before merging to `main`.

## License
- Add a LICENSE file to the project root if you intend to publish the repo (e.g., MIT).

If you want, I can:
- Patch the `Conn` and `Login` classes to use a correct JDBC URL and PreparedStatement.
- Create a sample `application.properties` for DB config and a secure read routine.
