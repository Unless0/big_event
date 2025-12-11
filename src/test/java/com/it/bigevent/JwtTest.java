//package com.it.bigevent;
//
//import com.auth0.jwt.JWT;
//import com.auth0.jwt.JWTVerifier;
//import com.auth0.jwt.algorithms.Algorithm;
//import com.auth0.jwt.interfaces.Claim;
//import com.auth0.jwt.interfaces.DecodedJWT;
//import org.junit.jupiter.api.Test;
//
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Map;
//
//// 单元测试
//public class JwtTest {
//    @Test
//    public void testGen() {
//        // 创建一个HashMap来存储自定义声明
//        HashMap<String, Object> claims = new HashMap<>();
//        claims.put("id", 1);
//        claims.put("name", "zhangsan");
///**
// * JWT.create() 创建JWT对象
// * .withPayload(claims) 使用HashMap作为payload 载荷
// * .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) 设置过期时间
// * System.currentTimeMillis() 获取当前时间戳 1000 * 60 * 60 * 24 一天的时间戳 毫秒
// */
//        // 生成JWT的代码
//        String token = JWT.create()
//                .withClaim("user",claims) // 使用HashMap作为payload 载荷
//                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 设置过期时间
//                .sign(Algorithm.HMAC256("secret")); // 指定算法，配置秘钥
//
//        System.out.println(token);
//    }
//    @Test
//    public void testParse() {
////        定义字符串 模拟用户传递过来的token
//        String token="eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9" +
//                ".eyJ1c2VyIjp7Im5hbWUiOiJ6aGFuZ3NhbiIsImlkIjoxfSwiZXhwIjoxNzQwMTA0OTI3fQ" +
//                ".Xb59ThhC0yXmiVWligFIbvvya4_80NKaV9qt2Shr9sY";
//        // 创建JWTVerifier对象 验证器
//        JWTVerifier jwtVerifier = JWT.require(Algorithm.HMAC256("secret")).build();
//        // 验证token 生成一个解析后的JWT对象
//        DecodedJWT decodedJWT = jwtVerifier.verify(token);
//        // 获取解析后的JWT对象中的 载荷
//        Map<String, Claim> claims = decodedJWT.getClaims();
//        // 获取载荷中的数据
//        System.out.println(claims);
//        /**
//         * 如果篡改了头部和有效载荷，那么在验证的时候就会抛出异常
//         * 如果更改了密钥，那么在验证的时候也会抛出异常
//         * 如果过期了，那么在验证的时候也会抛出异常
//         */
//    }
//}