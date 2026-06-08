FrameWork2-report
===================

This is a small Maven quickstart project created to hold report-related code for the FrameWork2 workspace.

Project location
- C:\Users\Kabongo QA Engineer\eclipse-workspace\FrameWork2\FrameWork2-report

What was created
- pom.xml (Java 11, junit 4.13.2 test dependency)
- src/main/java/com/kabongo/framework2/report/App.java
- src/test/java/com/kabongo/framework2/report/AppTest.java

Why mvn didn't run here
- The environment where the project was created doesn't have Maven (`mvn`) on the PATH. I validated the main class compiles with `javac` but could not run `mvn package` or `mvn test` from this session.

How to run the full Maven build and tests on your machine (Windows cmd.exe)
1) Install Maven (if not already installed):
   - Download Apache Maven from https://maven.apache.org/download.cgi (binary zip)
   - Unzip to a location, e.g., C:\Program Files\Apache\maven-3.9.5
   - Add the Maven `bin` directory to your PATH (System Properties -> Environment Variables -> PATH)
   - Open a new command prompt and verify:

       mvn -v

   Should print Maven and Java versions.

2) From the project directory run the build and tests:

   cd "C:\Users\Kabongo QA Engineer\eclipse-workspace\FrameWork2\FrameWork2-report"
   mvn clean package
   mvn test

   - `mvn clean package` builds the project and packages the artifact.
   - `mvn test` runs the unit tests (the sample JUnit test is trivial and should pass).

Alternative quick checks without Maven (already done here):
- Compile main class with javac:

    javac -d target\classes src\main\java\com\kabongo\framework2\report\App.java
    java -cp target\classes com.kabongo.framework2.report.App

- Note: compiling/running tests without Maven requires adding the junit jar to the classpath manually.

Next steps and integration ideas
- If you want the report project to be a module in your existing FrameWork2 multi-module build, I can help create a parent pom and wire the module into it.
- Add reporting libraries (e.g., ExtentReports, Allure) to the pom and a sample test that generates a report.
- Add the Maven Wrapper to the project so other developers can run builds without pre-installing Maven (I can add the wrapper files; note the wrapper JAR must be committed or will be downloaded when running the wrapper locally).

If you'd like I can:
- Provide commands and an automated PowerShell script to install Maven and run the tests on your machine (you must approve running such a script).
- Add a sample ExtentReports dependency and sample report generator code.

Tell me which next step you'd like and I'll proceed.