
CREATE DATABASE meeting_db;

USE meeting_db;

DROP TABLE IF EXISTS Users;
DROP TABLE IF EXISTS Meetings;
DROP TABLE IF EXISTS Participants;
DROP TABLE IF EXISTS Chats;   
DROP TABLE IF EXISTS Attendence;
DROP TABLE IF EXISTS Recording;
DROP TABLE IF EXISTS Screen_Share;

CREATE TABLE Users (User_Id INT AUTO_INCREMENT PRIMARY KEY, Name VARCHAR(50),
               Email VARCHAR(50) UNIQUE, Password VARCHAR(200), MobileNo VARCHAR(10),
               Role ENUM('ADMIN', 'HOST', 'PARTICIPANT') NOT NULL, CreateAt 
               TIMESTAMP DEFAULT CURRENT_TIMESTAMP);


CREATE TABLE Meetings(MeetingId INT AUTO_INCREMENT PRIMARY KEY, UserId INT, Title VARCHAR(100), Meeting_code VARCHAR(15),
                      Meeting_Date DATE, Start_Time TIME, End_Time TIME, Status ENUM(
                        'SCHEDULED', 'ONGOING', 'COMPLETED', 'CANCELLED'), FOREIGN KEY (UserId) REFERENCES Users(User_Id));


CREATE TABLE Participants(Participant_Id INT AUTO_INCREMENT PRIMARY KEY, Meeting_Id INT, User_Id INT, Join_Timr TIME, Leave_Time TIME, 
                           Mic_Status ENUM ('MUTE', 'UNMUTE'), Camera_Status ENUM('ON', 'OFF'), FOREIGN KEY (Meeting_Id) REFERENCES
                           Meetings(MeetingId), FOREIGN KEY (User_Id) REFERENCES Users(User_Id));


CREATE TABLE AttendAnce(Attendance_Id INT PRIMARY KEY, Meeting_Id INT, Participant_Id INT, Join_Time TIME, Leaving_Time TIME,  Duration INT, 
                        FOREIGN KEY (meeting_Id) REFERENCES Meetings(MeetingId), FOREIGN KEY (Participant_Id) REFERENCES Participants(Participant_Id));


CREATE TABLE Chats(Chat_Id INT PRIMARY KEY, Meeting_Id INT , Sender_Id INT, Message VARCHAR(1000), Send_Time TIME, 
                    Message_Type ENUM('TEXT', 'IMAGE', 'FILE', 'VIDEO', 'AUDIO'), FOREIGN KEY (Meeting_Id) REFERENCES meetings(MeetingId), FOREIGN KEY (Sender_Id) REFERENCES
                     Participants(Participant_Id));    


CREATE TABLE Recording(Recording_Id INT PRIMARY KEY , Meeting_Id INT, Recorded_By INT, File_Name VARCHAR(50), File_Path VARCHAR(100), Duration INT, Recording_Date DATE, Recording_Time TIME, 
                        FOREIGN KEY (Meeting_Id) REFERENCES Meetings(MeetingId), FOREIGN KEY (Recorded_By) REFERENCES Participants(Participant_Id));       


CREATE TABLE Screen_Share(ScreenShare_Id INT PRIMARY KEY, Meeting_Id INT, Participant_Id INT, Start_Time TIME, 
                           End_Time TIME, Status ENUM('STARTED', 'STOPPED'), FOREIGN KEY (Meeting_ID) REFERENCES Meetings(MeetingId), FOREIGN KEY (Participant_Id)
                            REFERENCES Participants(Participant_Id) );                        




