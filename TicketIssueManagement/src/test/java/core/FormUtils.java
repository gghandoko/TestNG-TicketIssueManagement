package core;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;
import java.util.UUID;

public class FormUtils {
    public static String generateDescriptions(){
        String randUUID = UUID.randomUUID().toString();
        return "Lorem ipsum sit amet, helo jamet " + randUUID;
    }

    public static String generateTitle(){
        int randomDigits = new Random().nextInt(999);
        return "Ggmadz" + randomDigits;
    }

    public static String generateFile(){
        return Paths.get("src/test/resources/testdata/testfile.jpg").toAbsolutePath().toString();
    }

    public static String generateUnsupportedFile(){
        return Paths.get("src/test/resources/testdata/testdata.xlsx").toAbsolutePath().toString();
    }

    public static String generateBigSizeFile(){
        return Paths.get("/home/gghandoko/Downloads/Appium-Inspector-2025.8.2-linux-x86_64.AppImage").toString();
    }

}
