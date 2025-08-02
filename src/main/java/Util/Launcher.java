package Util;

import java.util.Collections;

import org.testng.TestNG;

public class Launcher {
    public static void main(String[] args) {
        TestNG testng = new TestNG();
        testng.setTestSuites(Collections.singletonList("src/main/resources/testng.xml")); // will be picked from JAR root
        testng.run();
    }
}