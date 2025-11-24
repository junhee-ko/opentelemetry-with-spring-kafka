package me.jko.opentelemetrywithspringkafka

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class OpentelemetryWithSpringKafkaApplication

fun main(args: Array<String>) {
    runApplication<OpentelemetryWithSpringKafkaApplication>(*args)
}
