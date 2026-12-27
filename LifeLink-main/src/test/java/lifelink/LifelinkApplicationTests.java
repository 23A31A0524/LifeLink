package lifelink;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "LIFELINK_ADMIN_USERNAME=testadmin",
    "LIFELINK_ADMIN_PASSWORD=TestOnlyPassword123!"
})
class LifelinkApplicationTests {

    @Test
    void contextLoads() {
    }
}