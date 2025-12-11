//package com.it.bigevent;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.data.redis.core.StringRedisTemplate;
//import org.springframework.data.redis.core.ValueOperations;
//
//import java.util.concurrent.TimeUnit;
//
//
//@SpringBootTest  //在测试类上添加该注解，表示在单元测试执行之前，会先初始化Spring容器
//public class RedisTest {
//    @Autowired
//    private StringRedisTemplate stringRedisTemplate;
//
//    @Test
//    public void testRedis() {
////存储一个键值对  StringRedisTemplate
//
//        ValueOperations<String, String> operations = stringRedisTemplate.opsForValue();
//        operations.set("name", "zhangsan");
//
////取出数据
//        String name = operations.get("name");
//        System.out.println("name = " + name);
//
//    }
//
//    @Test
//    public void testExpire() {
//        ValueOperations<String, String> operations = stringRedisTemplate.opsForValue();
//        operations.set("name", "zhangsan", 10, TimeUnit.SECONDS);
//    }
//}
