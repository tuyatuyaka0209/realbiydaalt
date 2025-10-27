package defualt;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class RegistrationAppTest {

    private RegistrationApp app;

    @TempDir
    Path tempDir;

    private String subjectsFile;
    private String professionsFile;
    private String examsFile;

    @BeforeEach
    void setUp() throws IOException {
        app = new RegistrationApp();
        
        
        subjectsFile = tempDir.resolve("Subjects.txt").toString();
        professionsFile = tempDir.resolve("Professions.txt").toString();
        examsFile = tempDir.resolve("Exams.txt").toString();

        
        Files.writeString(Path.of(subjectsFile), 
            "CS101/Intro to CS/3.0\n" +
            "MATH201/Calculus I/4.0\n" +
            "EL202/Electives/2.0\n"
        );

        Files.writeString(Path.of(professionsFile),
            "CS/Computer Science\n" +
            "EE/Electrical Engineering\n"
        );

       
        Files.writeString(Path.of(examsFile),
            "CS21A001/CS101/96\n" +
            "CS21A001/MATH201/74\n" +
            "EE21B002/CS101/50\n" +
            "EE21B002/MATH201/50\n" +
            "CS22C003/CS101/59\n" +
            "CS22C003/MATH201/59\n" +
            "CS22C003/EL202/59\n"
        );
    }
    
   
    @Test
    void testLoadDataFromFiles_Success() {
        app.loadDataFromFiles(subjectsFile, professionsFile, examsFile);

        
        assertEquals(3, app.subjectList.size());
        assertEquals("CS101", app.subjectList.get(0).code);
        assertEquals(4.0f, app.subjectList.get(1).credit);

       
        assertEquals(2, app.majorList.size());
        assertEquals("EE", app.majorList.get(1).code);

      
        assertEquals(3, app.studentList.size());
        
        
        assertEquals("CS21A001", app.studentList.get(0).code);
        assertEquals(2.857f, app.studentList.get(0).GPA, 0.001f);
        
        
        assertEquals("CS22C003", app.studentList.get(2).code);
        assertEquals(0.0f, app.studentList.get(2).GPA, 0.001f);
    }
    
   
    @Test
    void testLoadDataFromFiles_FileNotFound() {
        
        String nonExistentFile = tempDir.resolve("non_existent.txt").toString();
        
    }

    @Test
    void testStudentsForExclusionLogic() {
        app.loadDataFromFiles(subjectsFile, professionsFile, examsFile);
        
      
        long fCountForCS22C003 = app.studentList.stream()
                .filter(s -> s.code.equals("CS22C003"))
                .findFirst()
                .orElseThrow()
                .lessons.stream()
                .filter(l -> l.getGrade().equals("F"))
                .count();
                
        assertEquals(3, fCountForCS22C003, "Student CS22C003 should have 3 F grades.");

        long fCountForEE21B002 = app.studentList.stream()
                .filter(s -> s.code.equals("EE21B002"))
                .findFirst()
                .orElseThrow()
                .lessons.stream()
                .filter(l -> l.getGrade().equals("F"))
                .count();
                
        assertEquals(2, fCountForEE21B002, "Student EE21B002 should have 2 F grades.");
    }
}