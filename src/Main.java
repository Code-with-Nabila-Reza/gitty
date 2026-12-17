import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
public class Main {
    public static void main(String[] args) throws IOException{
        if (args.length == 0) {
            System.out.println("Usage: gitty <command>");
            return;
        }

        String command = args[0];

        switch (command) {
            case "init":
                init();
                break;
            default:
                System.out.println("Unknown command: " + command);
        }
    }

    static void init() throws IOException {
        //this might throw an exception
       new File(".gitty/objects").mkdirs();
       /* mkdirs--creates the parent .gitty folder along w
        the objects folder inside it
        */
       new File(".gitty/refs").mkdirs();

       new File(".gitty/HEAD").createNewFile(); 

       new FileWriter(".gitty/HEAD").append("ref: refs/heads/main\n").close(); 
        // HEAD needs to know which branch we're on, even before any commits exist

       System.out.println("Initialized empty gitty repository in .gitty/"); 


    }
}
