# Java Library Management System

A Java Swing desktop application for managing library categories, authors, publishers, books, and members, and for issuing and returning books with an overdue fine calculation.

## Technologies

- Java SE Swing and JDBC
- MySQL or a compatible MariaDB server
- Maven
- MySQL Connector/J 8.0.33 (`com.mysql:mysql-connector-j`)
- JCalendar 1.4 (`com.toedter:jcalendar`) for the lending date pickers

The application source targets Java 8. For VS Code Java tooling, use a currently supported JDK (JDK 17 or newer is recommended); the old JDK 8u60 installation is not recommended for a current development setup. Maven downloads the application dependencies declared in `pom.xml`.

## VS Code setup

1. Install a supported JDK (JDK 17 or newer recommended) and Apache Maven 3.9.x.
2. In VS Code, install the **Extension Pack for Java** when prompted, or install it from Extensions.
3. Open this project root folder in VS Code. Allow the Java extension to import the Maven project and resolve dependencies.
4. In the VS Code terminal, copy `.env.example` to `.env` in the project root:

   ```powershell
   Copy-Item .env.example .env
   ```

   Open `.env` and set your local database values:

   ```dotenv
   SLIBRARY_DB_URL=jdbc:mysql://localhost:3306/slibrary
   SLIBRARY_DB_USER=your-local-database-user
   SLIBRARY_DB_PASSWORD=your-local-database-password
   ```

   `.env` is ignored by Git. Do not commit credentials. `DatabaseFrame.java` requires all three variables when a database-backed screen is opened; a blank value is not a configured database account.
5. To compile/package without starting the application, run `mvn clean package` in the VS Code terminal.
6. To launch, open **Run and Debug** and select **Launch Library Management System**, or open `Main.java` and choose **Run Java**. The launch configuration reads `.env` and starts `library.management.system.Slibrary.Main`.

Starting the main menu does not itself open a database connection. Opening a database-backed screen attempts a connection using the configured environment variables. Do not run that screen unless you intend to use a database.

## Database setup

1. Start MySQL or MariaDB and create a **new, empty** database named `slibrary`.
2. Import `slibrary - DB.sql` into that empty database using your database administration tool. The dump contains table and sample data but does not create or select the database for you.
3. Configure an application database account with only the permissions the app needs. Avoid using the database administrator account.

Do not import the dump over an existing database: it is a sample dump, not a migration. The current dump has lending rows that refer to member/book IDs absent from its sample tables; those rows may not appear in the application’s joined lending views. This project does not repair or migrate that data.

## Known limitations

- The previous hardcoded login was removed. Authentication is **not configured**; the legacy Login screen is unavailable and is not an access-control boundary. Anyone able to run the desktop application can access its screens. Use operating-system access controls and a least-privilege database account; do not expose the database to untrusted networks.
- The current schema has no book-copy/quantity field. The application rejects a duplicate active loan for the same member and book, but it does not claim that a book is globally unavailable when another member has a loan for the same book ID. A reliable stock/availability rule requires a separately reviewed data-model migration.
- Foreign keys, phone-column changes, and return-history schema changes are not included. Existing orphan records require a separately reviewed cleanup/migration plan.
- There is no automated test suite in the repository.
