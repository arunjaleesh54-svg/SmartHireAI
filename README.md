SmartHire AI

AI-Powered Resume and Job Description Analyzer

SmartHire AI is a web-based application that uses Artificial Intelligence to compare a candidate's resume with a job description and identify matching skills, missing skills, and improvement suggestions.

Features

- Email-based visitor registration
- Resume upload (PDF and DOCX)
- Job Description submission
- Resume text extraction
- AI-powered skill comparison using Ollama and Qwen 2.5
- Matched skills identification
- Missing skills identification
- Resume match percentage calculation
- AI-generated improvement suggestions

Technology Stack

Backend

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- REST API

Frontend

- HTML
- CSS
- JavaScript

Database

- MySQL

AI Integration

- Ollama
- Qwen 2.5 (7B)

Tools

- Eclipse IDE
- Maven
- Postman
- MySQL Workbench

Application Workflow

1. Visitor registers using an email address.
2. Visitor uploads a resume.
3. Visitor submits a Job Description.
4. Backend extracts text from the uploaded resume.
5. AI analyzes the resume against the Job Description.
6. Application displays matched skills, missing skills, match percentage, and AI suggestions.

AI Analysis

The application uses a locally running Qwen 2.5 model through Ollama to perform semantic comparison between resume content and job requirements.

The match percentage is calculated by the Java backend using matched and missing skills.

Prerequisites

- Java 21
- Maven
- MySQL
- Ollama
- Qwen 2.5 model

Configuration

Configure the following environment variables:

- "DB_USERNAME"
- "DB_PASSWORD"

Configure the MySQL connection and Ollama URL in "application.properties".

Download the AI model:

ollama pull qwen2.5:7b

Start Ollama before running the application.

Running the Application

1. Clone the repository.
2. Configure MySQL database settings.
3. Set the required environment variables.
4. Ensure Ollama is running and Qwen 2.5 is available.
5. Run the Spring Boot application.
6. Open the application in your browser:


Project Status

Completed – Backend API, database integration, AI analysis, and frontend workflow implemented.
