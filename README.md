## Final Project – GameFlix Application
**Name:** Dana Santine
**Instructor:** Dr. Alan Robert Peslak
**Course:** HCDD 412 – Complex Software Systems  
**Date:** December 7, 2026  
**Final Presentation:** December 8, 2026

### Project Overview
- This is the final version of my GameFlix application, developed throughout Modules 1–6 of HCDD 412.
- GameFlix is a video game subscription service inspired by Netflix, allowing users to create accounts, browse games, manage subscriptions, and maintain personal game libraries.

### Implemented Features
- User registration and login with JWT authentication
- Game catalog connected to a MySQL database
- Adding and removing games from personal libraries
- Subscription activation and cancellation
- Administrator functionality for adding new games
- Role-based access control using Spring Security
- Frontend developed with HTML, Thymeleaf, JavaScript, and CSS
- Backend testing using JUnit 5 and Mockito
- Docker integration and GitHub Actions CI/CD with security scanning

### Final Testing and Delivery
- The application was tested through manual functionality testing and automated JUnit tests.
- All three AuthService tests passed successfully. 
- The GitHub Actions workflow also passed after updating the Tomcat dependency to resolve security vulnerabilities.

The final project demonstration includes a walkthrough of the frontend and backend, working features, automated testing, and ideas for future improvements.

### Future Improvements
Future enhancements:
- Game searching and filtering 
- Additional administrator functions for editing and deleting games
- Improvements to the user interface
- Expanded automated testing

### AI Usage and Change Log
**AI Usage:** Throughout this project, I used ChatGPT to help understand software development concepts, troubleshooting errors, and step-by-step guidance with Spring Boot, MySQL, JWT authentication, Docker, and GitHub Actions. ChatGPT also assisted with code examples and reviewing my project documentation.

**Changes Made:** I reviewed and modified AI-generated suggestions to fit my application requirements. I made changes to authentication and security configurations, improved frontend styling, added functionality for managing personal game libraries, and expanded my JUnit tests with additional assertions.

**Reflection:** ChatGPT was helpful for understanding unfamiliar concepts and troubleshooting technical problems throughout the development process. Some suggestions did require corrections and additional testing before they worked properly. This project helped me understand the importance of reviewing AI-generated code, making my own decisions, and verifying that the final implementation meets the project requirements.