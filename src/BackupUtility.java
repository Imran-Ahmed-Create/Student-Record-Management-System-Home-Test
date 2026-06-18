import java.io.*;

public class BackupUtility {
    public static void backupFile(String sourcePath, String backupPath) {
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sourcePath));
             BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(backupPath))) {

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }
            System.out.println("Backup created successfully: " + backupPath);
        } catch (IOException e) {
            System.out.println("Error creating backup: " + e.getMessage());
        }
    }
}
