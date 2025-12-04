package com.pms.analytics;

import com.pms.analytics.config.KafkaConfig;
import com.pms.analytics.proto.TransactionEvent;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.ImportAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;

@SpringBootTest
@ImportAutoConfiguration(exclude = KafkaConfig.class)
class AnalyticsApplicationTests {
    @Test
    void contextLoads() {}
}
