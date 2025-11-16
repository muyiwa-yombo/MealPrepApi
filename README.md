Meal Prep API

Meal Prep API is a Spring Boot backend service that allows users to create personalized profiles and generate AI-powered 7-day meal plans tailored to their dietary preferences, location, health conditions, and cuisine choices. The API supports CRUD operations for user management and integrates with AI services to generate meal recommendations in markdown format, which can be easily consumed by front-end applications.

Features

User Management: Create, update, delete, and retrieve user profiles.

Personalized Meal Plans: Generate a 7-day meal plan for each user using AI based on profile details.

Dietary Preferences & Restrictions: Supports diet types, allergies, and food preferences.

AI Integration: Generates human-readable meal plans in markdown for easy rendering.

RESTful API: Clean and simple endpoints for integration with React or other front-end apps.

Endpoints

POST /api/v1/users/register – Register a new user.

POST /api/v1/users/{id}/generateplan – Generate an AI meal plan for a user.

GET /api/v1/users/{id} – Retrieve a user by ID.

GET /api/v1/users – Get all users.

PUT /api/v1/users/{id} – Update a user profile.

DELETE /api/v1/users/{id} – Delete a user.

Tech Stack

Backend: Spring Boot, Spring Data JPA

Database: H2 (default, file-based)

AI Integration: Custom AI service for meal plan generation

Serialization: JSON for RESTful communication

Getting Started

Clone the repository:

git clone <repo-url>
cd <repo-folder>


Create your application.properties file in src/main/resources/ and add the following:

spring.application.name=customerservice
spring.datasource.url=jdbc:h2:file:./data/supportdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=password
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.show-sql=true

# Add your OpenAI API key here
spring.ai.openai.api-key=YOUR_API_KEY_HERE


Start the backend:

./mvnw spring-boot:run


Connect a front-end (React, Angular, or Vue) to interact with the API.
