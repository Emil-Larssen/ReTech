# ReTech
Exam Project 2nd semester


### Running the application
Have docker running.  
From the powershell terminal (in intelliJ) in the project folder run the   
command: docker compose up -d  

Next, start the RetechApplication (from intelliJ).  

Lastly go to localhost:8080/ to get to the webapplication.

### Test users
application generates 3 users by default

sysadmin with password: testadminpassword  
testClerk with password: testclerkpassword  
testTechnician with password: testtechnicianpassword  

logging in with the sysadmin takes you to the employee management screen  
logging in with either clerk or technician takes you to the repaircase manager (once implemented.)
