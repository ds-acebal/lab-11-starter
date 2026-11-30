package es.uniovi.eii.ds.editor;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import es.uniovi.eii.ds.editor.model.Document;

public class Editor {

    private final Scanner in = new Scanner(System.in);
    private final Document document = new Document();

    public void run() {
        drawLogo();
        showHelp();

        while (true) {
            UserInput input = promptUser();
            String[] args = input.args();

            switch (input.name()) {
                case "open" -> open(args[0]);
                case "insert" -> document.insert(String.join(" ", args));
                case "delete" -> document.delete();
                case "replace" -> document.replace(args[0], args[1]);
                case "record" -> {
                }
                case "stop" -> {
                }
                case "play" -> {
                }
                case "help" -> showHelp();
                case "exit" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> {
                    System.out.println("Unknown command");
                    continue;
                }
            }

            System.out.println(document.getText());
        }
    }

    private void open(String filename) {
        try {
            document.setText(Files.readString(Path.of(filename)));
        } catch (IOException e) {
            System.out.println("---> ERROR: Could not open file '" + filename + "'");
        }
    }

    // Auxiliary methods

    private record UserInput(String name, String[] args) {}

    // Prompts the user and reads a line of input, returning a record containing
    // the command name and its arguments. Blank lines are ignored.
    // If EOF is reached, the program exits.
    // If there are no arguments, the args array is empty.
    //
    // Examples:
    //
    //   > insert no quiero acordarme --> returns UserInput("insert", ["no", "quiero", "acordarme"])
    //   > delete                     --> returns UserInput("delete", [])
    //
    private UserInput promptUser() {
        while (true) {
            System.out.print("> ");

            if (!in.hasNextLine())
                System.exit(0);

            String line = in.nextLine().strip();

            if (line.isEmpty())
                continue;

            String[] parts = line.split("\\s+");
            return new UserInput(parts[0], Arrays.copyOfRange(parts, 1, parts.length));
        }
    }

    private void drawLogo() {
        System.out.println(LOGO);
    }

    private void showHelp() {
        System.out.println(HELP);
    }

    private static final String LOGO = """
            ███╗   ███╗ █████╗  ██████╗████████╗███████╗██╗  ██╗
            ████╗ ████║██╔══██╗██╔════╝╚══██╔══╝██╔════╝╚██╗██╔╝
            ██╔████╔██║███████║██║        ██║   █████╗   ╚███╔╝
            ██║╚██╔╝██║██╔══██║██║        ██║   ██╔══╝   ██╔██╗
            ██║ ╚═╝ ██║██║  ██║╚██████╗   ██║   ███████╗██╔╝ ██╗
            ╚═╝     ╚═╝╚═╝  ╚═╝ ╚═════╝   ╚═╝   ╚══════╝╚═╝  ╚═╝
            """;

    private static final String HELP = """
            ┌──────────────────────┬─────────────────────────────────────────────┐
            │ open <file>          │ open a document                             │
            │ insert <text>        │ append text to the end                      │
            │ delete               │ delete the last word                        │
            │ replace <a> <b>      │ replace <a> with <b> in the whole document  │
            ├──────────────────────┼─────────────────────────────────────────────┤
            │ record <macro>       │ start recording a macro                     │
            │ stop                 │ stop recording                              │
            │ play <macro>         │ play back the specified macro               │
            ├──────────────────────┼─────────────────────────────────────────────┤
            │ help                 │ show available commands                     │
            │ exit                 │ exit the editor                             │
            └──────────────────────┴─────────────────────────────────────────────┘
            """;
}