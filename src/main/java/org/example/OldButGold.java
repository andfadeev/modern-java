package org.example;

import java.io.IOException;
import java.util.ArrayList;

import java.io.*;
import java.util.*;

public class OldButGold {
  public static void main(String[] args) throws IOException {
    BufferedReader br = null;
    List<Person> people = new ArrayList<>();
    String filePath = "/Users/andrey.fadeev/git/personal/modern-java/people.txt";

    try {
      br = new BufferedReader(new FileReader(filePath));
      String line;
      while ((line = br.readLine()) != null) {
        String[] parts = line.split(",");
        String name = parts[0];
        int age = Integer.parseInt(parts[1]);
        people.add(new Person(name, age));
      }
    } finally {
      if (br != null) br.close();
    }

    for (Person p : people) {
      if (p.getAge() >= 18) {
        System.out.println(p.getName() + " is an adult.");
      }
    }
  }

  static class Person {
    private final String name;
    private final int age;

    public Person(String name, int age) {
      this.name = name;
      this.age = age;
    }

    public String getName() {
      return name;
    }

    public int getAge() {
      return age;
    }
  }
}
