//package com.it.bigevent;
//
//import org.junit.jupiter.api.Test;
//
//
//public class ThreadLocalTest {
//    @Test
//    public void testThreadLocalSetAndGet(){
////        提供一个ThreadLocal对象
//        ThreadLocal threadLocal = new ThreadLocal();
//
////        开启两个线程，分别给ThreadLocal对象设置值
//        new Thread(()->{
//            threadLocal.set("小天");
//            System.out.println(Thread.currentThread().getName()+":"+threadLocal.get());
//            System.out.println(Thread.currentThread().getName()+":"+threadLocal.get());
//            System.out.println(Thread.currentThread().getName()+":"+threadLocal.get());
//        },"线程1").start();
//
//        new Thread(()->{
//            threadLocal.set("小刚");
//            System.out.println(Thread.currentThread().getName()+":"+threadLocal.get());
//            System.out.println(Thread.currentThread().getName()+":"+threadLocal.get());
//            System.out.println(Thread.currentThread().getName()+":"+threadLocal.get());
//        },"线程2").start();
//    }
//}
