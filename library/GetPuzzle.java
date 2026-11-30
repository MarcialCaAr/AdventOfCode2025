package library;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class GetPuzzle {

    private static final int DAY = 2;

    public static void main(String[] args) throws IOException {
        int day = DAY;
        if (day < 1 || day > 25) {
            throw new IllegalArgumentException("DAY must be between 1 and 25.");
        }
        Path directory = Path.of("day" + day);

        Files.createDirectories(directory);
        createFileIfMissing(directory.resolve("Day" + day + ".java"), partSource(day, false));
        createFileIfMissing(directory.resolve("Day" + day + "_2.java"), partSource(day, true));

        System.out.println("Puzzle " + day + " starter classes are ready in " + directory + "/");
    }

    private static void createFileIfMissing(Path path, String contents) throws IOException {
        try {
            Files.writeString(path, contents, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
        } catch (FileAlreadyExistsException ignored) {
            // Keep existing puzzle work and input files untouched.
        }
    }

    private static String partSource(int day, boolean secondPart) {
        String className = "Day" + day + (secondPart ? "_2" : "");
        return "package day" + day + ";\n\n"
                + "import java.time.Duration;\n"
                + "import java.time.Instant;\n"
                + "import java.util.LinkedList;\n\n"
                + "import library.FileOpener;\n\n"
                + "public class " + className + " {\n\n"
                + "    private static LinkedList<String> data = new LinkedList<>();\n\n"
                + "    private static void run() {\n"
                + "        String dataArray[] = FileOpener.opener(" + day + ", true).nextLine().split(\" \");\n\n"
                + "        for (String dat : dataArray) {\n"
                + "            data.add(dat);\n"
                + "        }\n"
                + "\n"
                + "        IO.println(dataArray);\n"
                + "    }\n\n"
                + "    public static void main(String[] args) {\n"
                + "        Instant start = Instant.now();\n"
                + "        run();\n"
                + "        Instant end = Instant.now();\n"
                + "        System.out.println(\"Runtime: \" + Duration.between(start, end).toMillis() + \" ms.\");\n"
                + "    }\n"
                + "}\n";
    }
}
