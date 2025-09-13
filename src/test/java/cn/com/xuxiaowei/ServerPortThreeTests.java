package cn.com.xuxiaowei;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.test.LocalServerPort;
import org.springframework.test.context.TestPropertySource;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * @author xuxiaowei
 * @since 0.0.1
 */
@TestPropertySource(properties = "a=1")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ServerPortThreeTests {

    @LocalServerPort
    private int serverPort;

    @Test
    void start() {
        String url = "http://127.0.0.1:" + serverPort;
        RestTemplate restTemplate = new RestTemplate();
        assertThrows(HttpClientErrorException.NotFound.class, () -> restTemplate.getForObject(url, String.class));
    }

}
