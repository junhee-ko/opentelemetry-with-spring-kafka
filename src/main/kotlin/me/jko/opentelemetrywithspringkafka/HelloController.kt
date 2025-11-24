package me.jko.opentelemetrywithspringkafka

import org.apache.kafka.clients.CommonClientConfigs
import org.springframework.kafka.core.ProducerFactory
import org.apache.kafka.clients.producer.ProducerConfig
import org.apache.kafka.common.serialization.StringSerializer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.core.DefaultKafkaProducerFactory
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.kafka.support.serializer.JsonSerializer
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RestController
import kotlin.random.Random

@RestController
class HelloController(
    private val kafkaTemplate: KafkaTemplate<String, MyMessage>,
) {

    @PostMapping("/hello")
    fun hello() {
        val topic = "my-topic"
        val data = MyMessage(id = Random.nextLong())

        kafkaTemplate.send(topic, data)
    }
}

@Configuration
class KafkaProducerConfig {

    // ASIS
    @Bean
    fun kafkaTemplate(): KafkaTemplate<String, MyMessage> {
        val producerConfigs = mapOf(
            CommonClientConfigs.BOOTSTRAP_SERVERS_CONFIG to "localhost:9092",
            ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG to StringSerializer::class.java,
            ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG to JsonSerializer::class.java,
        )
        val producerFactory = DefaultKafkaProducerFactory<String, MyMessage>(producerConfigs)

        return KafkaTemplate(producerFactory)
    }

    // TOBE
//    @Bean
//    fun kafkaTemplate(producerFactory: ProducerFactory<String, MyMessage>): KafkaTemplate<String, MyMessage> {
//        val producerConfigs = mapOf(
//            CommonClientConfigs.BOOTSTRAP_SERVERS_CONFIG to "localhost:9092",
//            ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG to StringSerializer::class.java,
//            ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG to JsonSerializer::class.java,
//        )
//        val producerFactoryCopy = producerFactory.copyWithConfigurationOverride(producerConfigs)
//
//        return KafkaTemplate(producerFactoryCopy)
//    }
}

data class MyMessage(
    val id: Long,
)