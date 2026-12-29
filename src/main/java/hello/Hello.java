package hello;

import main.Main;
import main.Mains;
import static java.lang.System.*;

import java.beans.*;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.DateFormat.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.Optional;
import java.util.Random;
import java.util.StringJoiner;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import java.util.*;
import java.io.*;
import java.util.Properties;
import java.time.*;
import java.time.format.*;
import java.util.concurrent.*;

enum Color {
  RED,
  BLUE;
}

enum Weekday {
  MON, TUE, WED, THU, FRI, SAT, SUN;
}

public class Hello {
  public static void main(String[] args) throws InterruptedException {

    // 创建一个固定大小的线程池:
    // ExecutorService es = Executors.newFixedThreadPool(4);
    // for (int i = 0; i < 6; i++) {
    //   es.submit(new Task("" + i));
    // }
    // // 关闭线程池:
    // es.shutdown();

  }

}

class Task implements Runnable {
  private final String name;

  public Task(String name) {
    this.name = name;
  }

  @Override
  public void run() {
    System.out.println("start task " + name);
    try {
      Thread.sleep(1000);
    } catch (InterruptedException e) {
    }
    System.out.println("end task " + name);
  }
}

class TaskQueue {
  Queue<String> queue = new LinkedList<>();

  public synchronized void addTask(String s) {
    this.queue.add(s);
    this.notifyAll();
  }

  public synchronized String getTask() throws InterruptedException {
    while (queue.isEmpty()) {
      this.wait();
    }
    return queue.remove();
  }
}

class Counter {
  public static final Object lock = new Object();
  public static int count = 0;
}

class AddThread extends Thread {
  public void run() {
    for (int i = 0; i < 10000; i++) {
      synchronized (Counter.lock) {
        Counter.count += 1;
      }
    }
  }
}

class DecThread extends Thread {
  public void run() {
    for (int i = 0; i < 10000; i++) {
      synchronized (Counter.lock) {
        Counter.count -= 1;
      }
    }
  }
}