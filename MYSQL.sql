-- Create database `q` and tables matching the code.
CREATE DATABASE IF NOT EXISTS q;
USE q;

-- Users table
CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role ENUM('ADMIN','USER') NOT NULL DEFAULT 'USER',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Questions table (4 options stored in columns)
CREATE TABLE IF NOT EXISTS questions (
  id INT AUTO_INCREMENT PRIMARY KEY,
  question_text TEXT NOT NULL,
  option1 VARCHAR(255) NOT NULL,
  option2 VARCHAR(255) NOT NULL,
  option3 VARCHAR(255) NOT NULL,
  option4 VARCHAR(255) NOT NULL,
  correct_option TINYINT NOT NULL, -- 1..4
  difficulty ENUM('EASY','MEDIUM','HARD') NOT NULL,
  created_by INT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (created_by) REFERENCES users(id) ON DELETE SET NULL
);

-- Highscores table
CREATE TABLE IF NOT EXISTS highscores (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  score INT NOT NULL,
  played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Insert default admin (password plain text for demo)
INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'ADMIN');

USE q;

-- EASY Questions (1-15)
INSERT INTO questions (question_text, option1, option2, option3, option4, correct_option, difficulty) VALUES
('What is 5 + 7?', '11', '12', '13', '14', 2, 'EASY'),
('Which animal says "meow"?', 'Dog', 'Cat', 'Cow', 'Duck', 2, 'EASY'),
('How many days are in a week?', '5', '6', '7', '8', 3, 'EASY'),
('What color is a banana?', 'Red', 'Blue', 'Yellow', 'Green', 3, 'EASY'),
('Which is the largest ocean?', 'Atlantic', 'Indian', 'Arctic', 'Pacific', 4, 'EASY'),
('What is the capital of Japan?', 'Seoul', 'Beijing', 'Tokyo', 'Bangkok', 3, 'EASY'),
('How many sides does a triangle have?', '2', '3', '4', '5', 2, 'EASY'),
('Which planet is closest to the Sun?', 'Earth', 'Venus', 'Mercury', 'Mars', 3, 'EASY'),
('What is the opposite of "hot"?', 'Warm', 'Cold', 'Cool', 'Freezing', 2, 'EASY'),
('Which month comes after April?', 'March', 'May', 'June', 'July', 2, 'EASY'),
('What do you use to write on paper?', 'Spoon', 'Pen', 'Knife', 'Fork', 2, 'EASY'),
('Which is a fruit?', 'Carrot', 'Potato', 'Apple', 'Onion', 3, 'EASY'),
('How many hours are in a day?', '12', '24', '36', '48', 2, 'EASY'),
('What is the color of snow?', 'Black', 'Blue', 'White', 'Red', 3, 'EASY'),
('Which animal has a trunk?', 'Lion', 'Elephant', 'Giraffe', 'Monkey', 2, 'EASY');

-- MEDIUM Questions (16-30)
INSERT INTO questions (question_text, option1, option2, option3, option4, correct_option, difficulty) VALUES
('What does CPU stand for?', 'Computer Processing Unit', 'Central Processing Unit', 'Central Program Unit', 'Computer Program Unit', 2, 'MEDIUM'),
('Which language is known as the "language of the web"?', 'Java', 'Python', 'JavaScript', 'C++', 3, 'MEDIUM'),
('What is the capital of Australia?', 'Sydney', 'Melbourne', 'Canberra', 'Perth', 3, 'MEDIUM'),
('How many bytes are in a kilobyte?', '100', '512', '1024', '2048', 3, 'MEDIUM'),
('Which element has the chemical symbol "O"?', 'Gold', 'Oxygen', 'Silver', 'Osmium', 2, 'MEDIUM'),
('What is the largest organ in the human body?', 'Heart', 'Liver', 'Skin', 'Lungs', 3, 'MEDIUM'),
('Which country gifted the Statue of Liberty to the US?', 'Spain', 'England', 'France', 'Italy', 3, 'MEDIUM'),
('What is the square root of 144?', '11', '12', '13', '14', 2, 'MEDIUM'),
('Which planet has the most moons?', 'Jupiter', 'Saturn', 'Uranus', 'Neptune', 2, 'MEDIUM'),
('What is the main ingredient in guacamole?', 'Tomato', 'Avocado', 'Onion', 'Pepper', 2, 'MEDIUM'),
('Which year did World War II end?', '1944', '1945', '1946', '1947', 2, 'MEDIUM'),
('What is the hardest natural substance?', 'Gold', 'Iron', 'Diamond', 'Platinum', 3, 'MEDIUM'),
('How many continents are there?', '5', '6', '7', '8', 3, 'MEDIUM'),
('Which gas do plants absorb?', 'Oxygen', 'Nitrogen', 'Carbon Dioxide', 'Hydrogen', 3, 'MEDIUM'),
('What is the smallest prime number?', '0', '1', '2', '3', 3, 'MEDIUM');

-- HARD Questions (31-45)
INSERT INTO questions (question_text, option1, option2, option3, option4, correct_option, difficulty) VALUES
('In computer science, what does API stand for?', 'Application Programming Interface', 'Advanced Programming Interface', 'Application Process Integration', 'Automated Programming Interface', 1, 'HARD'),
('Which philosopher said "I think, therefore I am"?', 'Plato', 'Aristotle', 'Descartes', 'Socrates', 3, 'HARD'),
('What is the time complexity of merge sort?', 'O(n)', 'O(n log n)', 'O(n^2)', 'O(log n)', 2, 'HARD'),
('Which element has the atomic number 79?', 'Silver', 'Gold', 'Platinum', 'Copper', 2, 'HARD'),
('What is the capital of Bhutan?', 'Kathmandu', 'Thimphu', 'Dhaka', 'Colombo', 2, 'HARD'),
('In which year was the first iPhone released?', '2005', '2006', '2007', '2008', 3, 'HARD'),
('What does HTTP stand for?', 'HyperText Transfer Protocol', 'HighTech Transfer Process', 'HyperText Transmission Program', 'HighLevel Transfer Protocol', 1, 'HARD'),
('Which programming language was created by Guido van Rossum?', 'Java', 'Python', 'C++', 'Ruby', 2, 'HARD'),
('What is the largest desert in the world?', 'Sahara', 'Arabian', 'Gobi', 'Antarctic', 4, 'HARD'),
('Which country has the most time zones?', 'USA', 'China', 'Russia', 'France', 4, 'HARD'),
('What is the molecular formula of water?', 'HO', 'H2O', 'H2O2', 'HO2', 2, 'HARD'),
('In which year did the Titanic sink?', '1905', '1912', '1915', '1920', 2, 'HARD'),
('What is the main component of the Sun?', 'Oxygen', 'Helium', 'Hydrogen', 'Carbon', 3, 'HARD'),
('Which data structure uses FIFO principle?', 'Stack', 'Queue', 'Tree', 'Graph', 2, 'HARD'),
('What is the speed of light in vacuum?', '299,792 km/s', '300,000 km/s', '299,792 m/s', '300,000 m/s', 1, 'HARD');
