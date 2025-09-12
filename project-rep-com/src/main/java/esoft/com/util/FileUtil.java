package esoft.com.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.stream.Stream;

/**
 *
 * @author 
 */
public class FileUtil {

    public static void write(String path, String info) {
        try (FileWriter myWriter = new FileWriter(path)) {
            myWriter.write(info);
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public static void mkdir(final String path) {
        String p = Stream.of(path.replace(File.separatorChar, '`').split("`")).reduce("", (acumulador, elemento) -> {
            String retorno = acumulador + elemento + File.separatorChar;
            File javadoc = new File(retorno);
            if (!elemento.endsWith(".puml") && !javadoc.exists()) {
                javadoc.mkdir();
            }
            return retorno;
        });
        System.out.println(p);
    }
    
}
