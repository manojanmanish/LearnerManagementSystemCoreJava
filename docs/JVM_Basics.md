# JVM Basics

## JDK, JRE, and JVM
- **JVM (Java Virtual Machine)** runs Java bytecode.
- **JRE (Java Runtime Environment)** includes JVM + libraries needed to run Java applications.
- **JDK (Java Development Kit)** includes JRE + tools like `javac` to develop and compile Java code.

In short, you use **JDK** to build Java programs and **JRE/JVM** to run them.

## What Is Bytecode?
When Java source code (`.java`) is compiled with `javac`, it becomes `.class` files containing **bytecode**. Bytecode is not machine code for one OS; it is an intermediate format that the JVM understands.

## Write Once, Run Anywhere
Java source is compiled once into bytecode. Any system with a compatible JVM can execute that bytecode, which is why Java is known for "write once, run anywhere".

