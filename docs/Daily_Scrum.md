### 3/12
Previous workday spent establishing github project struture and identifying initially known tasks.  
Today's work will consist of analyzing the domain and the existing manual workflow of Retech 
as well as formally establishing the primary use cases.

### 4/12
Previous workday established the core business state machine after attempting to establish use cases.  
It was recognized that the state machine would inform the necessary use cases better and so the priority was switched up.  
Today the uses cases can be formalized and followed by a use case diagram at which point implementation can begin the
following workday.

### 7/12
Before beginning the implementation an initial ERD will be generated.
Wireframes will be drawn up at their point of relevance for the use cases
Keeping the above considerations in mind the work will proceed into actual implementation as of today

### 8/12  
Following the provisional completion of the ERD and package diagram and setting up the spring project,  
the implementation will now begin from UC-001.

### 10/12
Work continues on the final touches of UC-001. The sysadmin can at this point log in and view the employees in the  
employee manager. Today the final implementation of UC-001 will allow the sysadmin to create employees and their logins  
in the system. Once completed work will proceed with UC-002.

### 11/12
With the initial version of the wireframes for UC-002 the work continues implementing those.

### 14/12
Previously the RepairCaseControllerTest class was established including an integration test.  
Since nothing was implemented yet the test failed to compile. Following that the minimum code for compiling was written,  
which leads to a range of methods doing nothing. It was also necessary to create the minimum necessary repaircase entity  
and establish its flyway migration for its table to exist in the database.  
As for today, following the above the TDD implementation cycle begins on the integration test which represents UC-002.
Once UC-002 is completed the majority of the architecture of the system will have established, and the pace of use case  
completion will accelerate.

### 15/12
Following the completion of integrationtest UC-002 the majority of the architecture now exists and the datamodel is 
largely implemented. Remaining parts of the model is the spareparts which are for now deferred.
The remaining work now consists of implementing each state transition as per the state machine diagram.  
From here on the work continues with UC-003 and hopefully all the use cases can be implemented by the end of the week,  
and round off the first implementation cycle which matches a 2 week sprint.

### 16/12
Emphasis for the remainder of the sprint will be establishing the complete chain of the state machine but not necessarily  
all of the desirable details of it.
While completion of inspection SHOULD leave it with a note establishing the details of the inspection, that element is deferred  
in favor of building the state transitions fully.  
As such, following the implementation of the UC-003 transition the work will rapidly implement the remainder of the transitions.

### 17/12  
Development soft-frozen from here on out as focus is directed towards documentation and the accompanying report.
various diagrams will be updated to final version and building of the report skeleton will begin.

