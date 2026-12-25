CREATE DATABASE IF NOT EXISTS meeting_db;
USE meeting_db;

DROP TABLE IF EXISTS Screen_Share;
DROP TABLE IF EXISTS Recording;
DROP TABLE IF EXISTS Chats;
DROP TABLE IF EXISTS Attendance;
DROP TABLE IF EXISTS Participants;
DROP TABLE IF EXISTS Meetings;
DROP TABLE IF EXISTS Users;


CREATE TABLE Users (
    User_Id INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(50) NOT NULL,
    Email VARCHAR(50) UNIQUE NOT NULL,
    Password VARCHAR(255) NOT NULL,
    MobileNo VARCHAR(10),
    Role ENUM('ADMIN', 'HOST', 'PARTICIPANT')
        NOT NULL DEFAULT 'PARTICIPANT',
    CreatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE Meetings (
    MeetingId INT AUTO_INCREMENT PRIMARY KEY,
    UserId INT NOT NULL,
    Title VARCHAR(100) NOT NULL,
    Meeting_Code VARCHAR(15) UNIQUE NOT NULL,
    Meeting_Date DATE NOT NULL,
    Start_Time TIME NOT NULL,
    End_Time TIME,
    Status ENUM(
        'SCHEDULED',
        'ONGOING',
        'COMPLETED',
        'CANCELLED'
    ) DEFAULT 'SCHEDULED',

    FOREIGN KEY (UserId)
    REFERENCES Users(User_Id)
    ON DELETE CASCADE
);



CREATE TABLE Participants (
    Participant_Id INT AUTO_INCREMENT PRIMARY KEY,
    Meeting_Id INT NOT NULL,
    User_Id INT NOT NULL,

    Join_Time TIME,
    Leave_Time TIME,

    Mic_Status ENUM('MUTE', 'UNMUTE')
        DEFAULT 'UNMUTE',

    Camera_Status ENUM('ON', 'OFF')
        DEFAULT 'ON',

    FOREIGN KEY (Meeting_Id)
    REFERENCES Meetings(MeetingId)
    ON DELETE CASCADE,

    FOREIGN KEY (User_Id)
    REFERENCES Users(User_Id)
    ON DELETE CASCADE
);


CREATE TABLE Attendance (
    Attendance_Id INT AUTO_INCREMENT PRIMARY KEY,

    Meeting_Id INT NOT NULL,

    Participant_Id INT NOT NULL,

    Join_Time TIME,

    Leaving_Time TIME,

    Duration INT,

    FOREIGN KEY (Meeting_Id)
    REFERENCES Meetings(MeetingId)
    ON DELETE CASCADE,

    FOREIGN KEY (Participant_Id)
    REFERENCES Participants(Participant_Id)
    ON DELETE CASCADE
);


CREATE TABLE Chats (
    Chat_Id INT AUTO_INCREMENT PRIMARY KEY,

    Meeting_Id INT NOT NULL,

    Sender_Id INT NOT NULL,

    Message VARCHAR(1000),

    Send_Time TIME,

    Message_Type ENUM(
        'TEXT',
        'IMAGE',
        'FILE',
        'VIDEO',
        'AUDIO'
    ) DEFAULT 'TEXT',

    FOREIGN KEY (Meeting_Id)
    REFERENCES Meetings(MeetingId)
    ON DELETE CASCADE,

    FOREIGN KEY (Sender_Id)
    REFERENCES Participants(Participant_Id)
    ON DELETE CASCADE
);


CREATE TABLE Recording (
    Recording_Id INT AUTO_INCREMENT PRIMARY KEY,

    Meeting_Id INT NOT NULL,

    Recorded_By INT NOT NULL,

    File_Name VARCHAR(100),

    File_Path VARCHAR(255),

    Duration INT,

    Recording_Date DATE,

    Recording_Time TIME,

    FOREIGN KEY (Meeting_Id)
    REFERENCES Meetings(MeetingId)
    ON DELETE CASCADE,

    FOREIGN KEY (Recorded_By)
    REFERENCES Participants(Participant_Id)
    ON DELETE CASCADE
);


CREATE TABLE Screen_Share (
    ScreenShare_Id INT AUTO_INCREMENT PRIMARY KEY,

    Meeting_Id INT NOT NULL,

    Participant_Id INT NOT NULL,

    Start_Time TIME,

    End_Time TIME,

    Status ENUM(
        'STARTED',
        'STOPPED'
    ) DEFAULT 'STARTED',

    FOREIGN KEY (Meeting_Id)
    REFERENCES Meetings(MeetingId)
    ON DELETE CASCADE,

    FOREIGN KEY (Participant_Id)
    REFERENCES Participants(Participant_Id)
    ON DELETE CASCADE
);
