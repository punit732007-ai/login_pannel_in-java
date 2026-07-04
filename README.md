# Complete Login Panel in Java

This is a complete login panel application built using Java Swing. It includes features like a loading screen, a registration panel, and a login panel. The application allows users to sign up and then log into their accounts using a graphical user interface (GUI).

## Features
- **Splash Screen / Loading Screen**: A visual progress bar simulating loading resources.
- **Login Panel**: Simple GUI for users to log in with their credentials.
- **Registration Panel**: Interface for new users to create an account.
- **Data Persistence**: Uses a simple file (`registration.dat`) to store user details locally.

## Project Structure
- `src/Main/Main.java`: The entry point of the application, displaying the splash screen.
- `src/Rest_clases/`: Contains the remaining UI panels for user interaction:
  - `login.java`: Handles user login.
  - `registrtion.java`: Handles user registration.
  - `Sign_Loginip.java`: Acts as the parent container/manager for the login and registration UI flow.
  - `welcomepanel.java`: Displayed upon successful login.
- `src/image/`: Directory for storing image assets used in the GUI.

## Prerequisites
- Java Development Kit (JDK) 8 or later.
- Eclipse IDE (recommended, as the project includes `.project` and `.classpath` configuration files).

## Getting Started
1. Clone the repository:
   ```bash
   git clone https://github.com/punit732007-ai/login_pannel_in-java.git
   ```
2. Import the project into your Eclipse workspace (`File` -> `Import` -> `Existing Projects into Workspace`).
3. Locate `src/Main/Main.java`.
4. Right-click on the file and select `Run As` -> `Java Application`.

## Notes
- Ensure that the image paths in the code (e.g., in `Main.java`) correctly point to the images in the `src/image/` directory. If you experience an `Icon not found` error, you may need to update absolute paths to relative paths.

## License
This project is open-source and available under the MIT License.
