# Getting Started

### Reference Documentation

For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/4.1.0/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/4.1.0/maven-plugin/build-image.html)
* [Spring for Apache Kafka](https://docs.spring.io/spring-boot/4.1.0/reference/messaging/kafka.html)
* [Spring Web](https://docs.spring.io/spring-boot/4.1.0/reference/web/servlet.html)

### Guides

The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM. While most of the inheritance is
fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent. To prevent this, the
project POM contains empty overrides for these elements. If you manually switch to a different parent and actually want
the inheritance, you need to remove those overrides.

https://developer.confluent.io/confluent-tutorials/kafka-on-docker/
https://www.confluent.io/blog/kafka-listeners-explained/
https://medium.com/@afdulrohmat03/building-a-simple-kafka-producer-consumer-in-spring-boot-with-docker-compose-66c082404a09
https://www.geeksforgeeks.org/java/spring-boot-kafka-consumer-example/
https://www.geeksforgeeks.org/java/spring-boot-kafka-producer-example/

### KAFKA DETAILS
```
1. 
Execute the docker compose
2.
docker exec -it -w /opt/kafka/bin broker sh
./kafka-topics.sh --create --topic my-topic --bootstrap-server broker:29092
Created topic my-topic.
3.
./kafka-console-producer.sh  --topic my-topic --bootstrap-server broker:29092
All streams
lead to Kafka
4.
./kafka-console-consumer.sh --topic my-topic --from-beginning --bootstrap-server broker:29092
All streams
lead to Kafka
```