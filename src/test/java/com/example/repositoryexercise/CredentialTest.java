package com.example.repositoryexercise;

import com.example.repositoryexercise.Api.ApiException;
import com.example.repositoryexercise.Model.User;
import com.example.repositoryexercise.Repository.UserRepository;
import com.example.repositoryexercise.Service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CredentialTest {
    @Test
    void hashesCredentialsAndRejectsInvalidLogins() throws Exception {
        UserRepository repository = mock(UserRepository.class);
        UserService service = new UserService(repository);
        User user = new User();
        user.setUsername("tester");
        user.setPassword("synthetic-only");
        service.addUser(user);
        verify(repository).save(user);
        assertNotEquals("synthetic-only", user.getPassword());
        assertFalse(new ObjectMapper().valueToTree(user).has("password"));
        when(repository.findByUsername("tester")).thenReturn(user);
        service.checkLogin("tester", "synthetic-only");
        assertThrows(ApiException.class, () -> service.checkLogin("tester", "incorrect"));
        assertThrows(ApiException.class, () -> service.checkLogin("missing", "incorrect"));
    }
}
