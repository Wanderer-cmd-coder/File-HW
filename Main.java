import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    static void main() {
        StringBuilder log = new StringBuilder();


        File folder = new File("C:/Users/Alan/Desktop/Games");
        File srcDir = new File(folder, "src");
        if (srcDir.mkdir()) {
            log.append("src created\n");
        } else {
            log.append("Can't create src\n");
        }

        File resDir = new File(folder, "res");
        if (resDir.mkdir()) {
            log.append("res created\n");
        } else {
            log.append("Can't create res\n");
        }

        File saveDir = new File(folder, "savegame");
        if (saveDir.mkdir()) {
            log.append("savegame created\n");
        }  else {
            log.append("Can't create savegame\n");
        }

        File tempDir = new File(folder, "temp");
        if (tempDir.mkdir()) {
            log.append("temp created\n");
        }  else {
            log.append("Can't create temp\n");
        }

        File mainDir = new File(srcDir, "main");
        if (mainDir.mkdir()) {
            log.append("main created\n");
        } else {
            log.append("Can't create main\n");
        }

        File testDir = new File(srcDir, "test");
        if (testDir.mkdir()) {
            log.append("test created\n");
        } else {
            log.append("Can't create test\n");
        }

        File drawDir = new File(resDir, "drawables");
        if (drawDir.mkdir()) {
            log.append("drawables created\n");
        } else {
            log.append("Can't create drawables\n");
        }

        File vectorDir = new File(resDir, "vectors");
        if (vectorDir.mkdir()) {
            log.append("vectors created\n");
        } else {
            log.append("Can't create vectors\n");
        }

        File iconsDir = new File(resDir, "icons");
        if (iconsDir.mkdir()) {
            log.append("icons created\n");
        } else {
            log.append("Can't create icons\n");
        }
        //************************************************************************

        File tempText = new File (tempDir, "temp.txt");

        try {
            File mainJ = new File(mainDir, "Main.java");
            log.append(mainJ.createNewFile() ? "Main.java has been created\n" : "Can't create Main.java\n");
            File utils = new File (mainDir, "Utils.java");
            log.append(utils.createNewFile() ? "Utils.java has been created\n" : "Can't create Utils.java\n");

            log.append(tempText.createNewFile() ? "temp.txt has been created\n" : "Can't create temp.txt file\n");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        String text = log.toString();

        try (FileWriter writer = new FileWriter(tempText)) {
            writer.write(text);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
