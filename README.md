# InnovateHub: Connect and Collaborate 🚀

**InnovateHub** is a decentralized campus innovation portal designed to bridge the gap between visionary students and skilled collaborators. It provides a platform to pitch protocols (projects), build revolutionary teams, and track progress through verifiable milestones.

![Project Banner](https://images.unsplash.com/photo-1517245327032-96a3383b7c97?auto=format&fit=crop&q=80&w=2670&ixlib=rb-4.0.3)

---

## 🛠 Tech Stack

-   **Backend**: Spring Boot 3.x (Java 17)
-   **Database**: Google Firebase Firestore (NoSQL)
-   **File Storage**: Google Firebase Storage (for resumes & documents)
-   **Security**: Spring Security (Role-based access control)
-   **Frontend**: Thymeleaf with Vanilla CSS (Premium Glassmorphic UI)
-   **Icons**: FontAwesome / Lucide-inspired iconography

---

## ✨ Key Features

-   **Protocol Submissions**: Pitch your ideas to the community with detailed domains and descriptions.
-   **Dynamic Voting**: Real-time sign-voting system to gauge community interest.
-   **Collaborator Sync**: Apply to join projects with integrated resume uploads securely stored in the cloud.
-   **Milestone Tracking**: Owners can define and track project progression through transparent milestones.
-   **Faculty Oversight**: Administrative dashboard for protocol approval and quality control.

---

## 🚀 Getting Started

### Prerequisites

-   Java 17 or higher
-   Maven 3.x
-   Firebase Project (Admin SDK JSON)

### Local Configuration

1.  **Clone the Repository**:
    ```bash
    git clone https://github.com/ShlokNoval/InnovateHub---Connect-and-Collaborate.git
    cd InnovateHub---Connect-and-Collaborate
    ```

2.  **Firebase Setup**:
    -   Place your Firebase Admin SDK JSON file in the root directory.
    -   Update `src/main/resources/application.properties` with your specific configuration:
        ```properties
        firebase.storage-bucket=your-project-id.appspot.com
        firebase.config-path=your-service-account-key.json
        ```

3.  **Run the Application**:
    ```bash
    ./mvnw spring-boot:run
    ```

4.  **Access the Portal**:
    Visit `http://localhost:8081` in your browser.

---

## 🏗 Architecture

The project follows a modular Spring Boot MVC architecture with a decoupled data layer:

-   **`model`**: Domain entities refactored for Firestore document structure.
-   **`repository`**: Custom Firestore repositories using the Google Cloud SDK (replacing JPA).
-   **`service`**: Business logic including cloud file handling and signed URL generation.
-   **`controller`**: RESTful and MVC mapping for streamlined project flow.
-   **`config`**: Firebase App initialization and Security filter chains.

---

## 🤝 Contributing

We welcome innovation! Feel free to fork the repository and submit pull requests.

## 📄 License

This project is licensed under the MIT License.
