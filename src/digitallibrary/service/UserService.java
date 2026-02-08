package digitallibrary.service;

import digitallibrary.domain.LibraryUser;
import digitallibrary.exceptions.InvalidRequestException;
import digitallibrary.repository.UserRepository;

import java.util.List;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void registerUser(LibraryUser user) {
        if (user == null) {
            throw new InvalidRequestException("User cannot be null");
        }
        userRepository.add(user);
    }

    public List<LibraryUser> getAllUsers() {
        return userRepository.findAll();
    }
}
