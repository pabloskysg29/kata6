package software.ulpgc.katas;

import software.ulpgc.katas.adapters.MemoryUserReader;
import software.ulpgc.katas.adapters.SqliteUserReader;
import software.ulpgc.katas.domain.model.UserReport;
import software.ulpgc.katas.domain.service.UserService;
import software.ulpgc.katas.ports.UserReader;

import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {

        UserReader reader = args.length > 0
                && args[0].equals("--memory")
                ? new MemoryUserReader()
                : new SqliteUserReader(Path.of("users.db"));

        try {
            UserReport report = new UserService(reader).report();

            System.out.println("Usuarios: " + report.users().size());
            System.out.println("Mayores de edad: " + report.summary().total());
            System.out.println("Nombres: " + report.summary().names());

        } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}