package systementor.integrationtestdemo;

import org.apache.catalina.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceIT {


    /*


    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;


    @Test
    void shouldReturnUserName() {
        when(userRepository.findById(1))
                .thenReturn(Optional.of(new User("Sara")));

        String name = userService.getUserName(1);

        assertEquals("Sara", name);
    }


     */
}
