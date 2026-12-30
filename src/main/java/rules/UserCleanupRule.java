package rules;

import clients.UserApiClient;
import helpers.TestDataGenerator;
import lombok.Getter;
import models.User;
import org.junit.rules.ExternalResource;

@Getter
public class UserCleanupRule extends ExternalResource {

    private final UserApiClient apiClient = new UserApiClient();

    private User user;

    @Override
    protected void before() {
        this.user = TestDataGenerator.uniqueUser();
    }

    public void createViaApi() {
        apiClient.create(user);
    }

    @Override
    protected void after() {
        apiClient.delete();
    }
}