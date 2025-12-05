package app;
import java.io.File;

public class TestImageLoader {
    public static void main(String[] args) {
        System.out.println("=== TEST IMAGE LOCATION ===");
        
        // Cek working directory
        String workingDir = System.getProperty("user.dir");
        System.out.println("Working Directory: " + workingDir);
        
        // Cek file gambar
        String[] imageFiles = {
            "logo.png",
            "soto_betawi.jpeg", 
            "kerak-telor.jpg"
        };
        
        String[] pathsToCheck = {
            "src/images/",
            "images/",
            "bin/images/",
            "src/main/resources/images/"
        };
        
        for (String imageName : imageFiles) {
            System.out.println("\n--- Checking: " + imageName + " ---");
            
            for (String basePath : pathsToCheck) {
                String fullPath = basePath + imageName;
                File file = new File(fullPath);
                
                System.out.println("Path: " + fullPath);
                System.out.println("  Exists: " + file.exists());
                System.out.println("  Absolute: " + file.getAbsolutePath());
                System.out.println("  Can read: " + file.canRead());
                
                if (file.exists()) {
                    System.out.println("  >>> FOUND! <<<");
                    break;
                }
            }
        }
        
        System.out.println("\n=== END TEST ===");
    }
}