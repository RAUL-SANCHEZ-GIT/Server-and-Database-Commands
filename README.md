📚 Google Scholar Author and Article Search Application
A JavaFX desktop application for searching academic authors and saving their article data via the SerpApi.

🎯 Project Purpose
The main goal of this project is to provide a simple yet powerful tool for querying academic author data from Google Scholar. It serves as a practical demonstration of API integration, database management, and the implementation of the MVC architecture in a Java environment.

✨ Key Functionalities
👨‍🔬 Author Search: Users can search for academic researchers by name.

📄 Article Display: The application fetches and displays a list of articles for a selected author.

💾 Database Integration: Stores article data (title, authors, etc.) into a local relational database.

🔄 Structured API Interaction: Manages GET requests to the SerpApi for Google Scholar, handling parameters and parsing JSON responses.

🖥️ Clear User Interface: Built with JavaFX to provide an intuitive graphical interface for users.

💡 Project Relevance
This application solves the problem of programmatically accessing and organizing academic information from Google Scholar. It facilitates the process for students, researchers, or librarians who need to quickly gather and store publication data for specific authors without manual searching and data entry.

🛠️ Technical Stack
Language: Java

Framework: JavaFX for the GUI

Build Tool: Apache Maven

API: SerpApi for Google Scholar

Database: MySQL WORKBENCH

3. Build and Run the Application
   You can run the application directly from your IDE (like IntelliJ or Eclipse) by running the Launcher.java class, or you can build it with Maven:

# Compile the project and package it
mvn clean install

# Run the application
mvn exec:java

# Database SQL Script
-- Create the database if it doesn't already exist
CREATE DATABASE IF NOT EXISTS scholar_search;

-- Switch to the newly created database
USE scholar_search;

-- Create the 'articles' table
CREATE TABLE IF NOT EXISTS articles (
-- An auto-incrementing integer to serve as the unique primary key for each article
article_id INT AUTO_INCREMENT PRIMARY KEY,

    -- The title of the article, stored as a variable-length string
    title VARCHAR(255) NOT NULL,
    
    -- The name of the author or authors
    author_name VARCHAR(255) NOT NULL,
    
    -- The year the article was published
    publication_year INT,
    
    -- A URL link to the article source
    article_url VARCHAR(2083),
    
    -- A brief summary or abstract of the article
    abstract TEXT,

    -- A timestamp that automatically records when the article was added to the database
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

📄 Technical Documentation
For detailed information about the API used in this project, please see the technical report document included in this repository.