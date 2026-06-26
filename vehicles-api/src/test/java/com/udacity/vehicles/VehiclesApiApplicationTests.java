package com.udacity.vehicles;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "spring.cloud.discovery.enabled=false"
})
public class VehiclesApiApplicationTests {

    @Test
    public void contextLoads() {
    }

}
