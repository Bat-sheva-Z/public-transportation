package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * נקודת הכניסה הראשית של האפליקציה
 * 
 * @SpringBootApplication - אנוטציה שמאחדת 3 אנוטציות:
 * 1. @Configuration - מסמן שזה קובץ הגדרות
 * 2. @EnableAutoConfiguration - מאפשר הגדרות אוטומטיות של Spring Boot
 * 3. @ComponentScan - סורק את כל הקבצים בחבילה ומזהה @Component, @Service, @Controller
 * 
 * Spring Boot אוטומטית:
 * - יוצר את השרת (Tomcat)
 * - מתחבר ל-H2 Database
 * - סורק את כל ה-Entities ויוצר טבלאות
 * - רושם את כל ה-Controllers כ-endpoints
 */
@SpringBootApplication
public class DemoApplication {

    /**
     * פונקציית main - נקודת ההתחלה
     * 
     * @param args - ארגומנטים משורת הפקודה (לא בשימוש כרגע)
     */
    public static void main(String[] args) {
        // מפעיל את Spring Boot Application
        SpringApplication.run(DemoApplication.class, args);
        
        // אחרי ההרצה, תראי בקונסול:
        // "Started DemoApplication in X seconds"
        // "Tomcat started on port(s): 8080"
        
        System.out.println("\n" +
                "==============================================\n" +
                "🚀 השרת רץ בהצלחה!\n" +
                "==============================================\n" +
                "📍 API: http://localhost:8080\n" +
                "📊 H2 Console: http://localhost:8080/h2-console\n" +
                "   JDBC URL: jdbc:h2:file:./data/transport_db\n" +
                "   Username: sa\n" +
                "   Password: (ריק)\n" +
                "==============================================\n"
        );
    }
}