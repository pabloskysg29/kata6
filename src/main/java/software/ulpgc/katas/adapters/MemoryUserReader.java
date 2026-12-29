package software.ulpgc.katas.adapters;

import software.ulpgc.katas.domain.model.Gender;
import software.ulpgc.katas.domain.model.User;
import software.ulpgc.katas.ports.UserReader;

import java.util.List;

public class MemoryUserReader implements UserReader {

    @Override
    public List<User> read() {
        return List.of(
                new User("Alba", Gender.female, 26),
                new User("Bruno", Gender.male, 16),
                new User("Carla", Gender.female, 34),
                new User("Diego", Gender.male, 18)
        );
    }
}
