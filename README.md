<div align="center">

# ☕ Java SE 17 — Part 12: Java Module System (JPMS)

### Master module-info.java, exports, requires, services, jdeps, jlink & migration and prepare for the OCP 1Z0-829 certification

**Source code for the video course by _ADC with Mounir_**

[![Java](https://img.shields.io/badge/Java-SE%2017-58A6FF?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://tinyurl.com/java17fundamental)

</div>

---

## 📖 About this repository

This repository contains **all the code examples** shown in **Part 12 — Java Module System (JPMS)** of the *Java SE 17 Full Course* on the **ADC with Mounir** YouTube channel.

Every folder matches one video. Open the folder, follow along with the video, run the code, break it, fix it — that is the fastest way to really learn Java.

All examples are built around the same **streaming-platform project** as the rest of the course (catalog, player, ratings, recommendations…), so every module has a real job: the catalog shares its movies, the player uses them, and new features plug in without touching the application.

---

## 🎯 Who is this for?

| | Profile | How to use this repo |
|---|---|---|
| 🟢 | **Learners who finished Parts 1 to 11** — comfortable with packages, interfaces and exceptions | Follow the folders in order, one video at a time |
| 🔵 | **Developers coming from JavaScript, Python, C# or Kotlin** | Jump to the topics you need — `module-info.java`, `ServiceLoader` and the module path are specific to Java |
| 🟠 | **OCP 1Z0-829 candidates** | Focus on the 🎓 exam traps and practice questions in each video — the command options, `exports` vs `opens`, services and automatic module names are heavily tested |

---

## 🗂️ Course content

| # | Folder | Video topic | What you'll learn | Status |
|:-:|---|---|---|:-:|
| 1 | `Part_12_1_Java_Module_System` | **Why Java needed modules** | What a module is, JAR hell, public but not shared, the modules of the JDK, `getModule` | ✅ |
| 2 | `Part_12_2_Java_Module_System` | **Your first module, from code to JAR** | The smallest `module-info.java`, compiling, running and packaging a module, `-p`, `-m` and `-d` | ✅ |
| 3 | `Part_12_3_Java_Module_System` | **Making modules work together** | `exports` and `requires`, compiling in the right order, running several modules | ✅ |
| 4 | `Part_12_4_Java_Module_System` | **Choosing what your module shares** | `exports … to`, `requires transitive`, `opens`, open modules | ✅ |
| 5 | `Part_12_5_Java_Module_System` | **Adding features with services** | `ServiceLoader`, `uses`, `provides … with`, a new provider without recompiling | ✅ |
| 6 | `Part_12_6_Java_Module_System` | **Looking inside any module** | Describing a module with `java` and `jar`, `jdeps`, `jmod`, `jlink` | ✅ |
| 7 | `Part_12_7_Java_Module_System` | **Old JAR files in a modular world** | Named, automatic and unnamed modules, automatic names, class path and module path together | ✅ |
| 8 | `Part_12_8_Java_Module_System` | **Moving a real application to modules** | Bottom-up and top-down migration, splitting a project, cyclic dependencies | ✅ |
| 9 | NO LABS (see the video) | **Chapter Review & Practice Questions** | Summary, exam essentials and OCP-style practice questions | ✅ |

> ✅ Available · 🔜 Coming soon — the repo is updated as new videos are released.

---

## 🎓 OCP 1Z0-829 objectives covered

- **Packaging and deploying Java code and using the Java Platform Module System**
  - Define modules and their dependencies, expose module content including for reflection. Define services, producers, and consumers
  - Compile Java code, produce modular and non-modular jars, runtime images, and implement migration using unnamed and automatic modules

---

## 🛠️ Prerequisites

- **JDK 17** installed ([Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17))
- A code editor — the course uses **VS Code** with the *Extension Pack for Java*, but any IDE works (IntelliJ IDEA, Eclipse…)
- The **basics of Java**: syntax (covered in [Part 1](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax)), packages and access modifiers (covered in [Part 6](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics)), and interfaces (covered in [Part 7](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types))

Check your installation:

```bash
javac -version   # should print 17.x
java  -version   # should print 17.x
```

---

## 🚀 Getting started

```bash
# 1. Clone the repository
git clone https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System.git
cd Java17_Part_12_Java_Module_System

# 2. Open the folder of the video you are watching
cd Part_12_1_Java_Module_System
```

Each folder is independent, with one sub-folder for each module. Open it in VS Code and use the terminal, because the commands are the subject of this part. For example, in `Part_12_2_Java_Module_System`:

```bash
# Compile the module
javac -d out catalog/module-info.java catalog/adc/catalog/*.java

# Run it: module path, then module/class
java -p out -m adc.catalog/adc.catalog.CatalogApp
```

> On Windows, the separator between two paths is `;` instead of `:`. The folders `out`, `mods` and `mini` are created by the commands, so they are not in the repository.

---

## 📺 Watch the course

| Resource | Link |
|---|---|
| 📃 Part 12 playlist | [Java SE 17 (Part 12) Java Module System (JPMS)](https://www.youtube.com/playlist?list=PLV9fIkForBW4) |
| 📃 Part 1 playlist (start here if you're new) | [tinyurl.com/java17fundamental](https://tinyurl.com/java17fundamental) |
| 📃 All the course playlists | [youtube.com/@ADCWithMounir/playlists](https://www.youtube.com/@ADCWithMounir/playlists) |
| 💻 Source code (this repo) | [github.com/adcwithmounir/Java17_Part_12_Java_Module_System](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) |

---

## 🧭 Course roadmap

This repository is **Part 12** of a complete Java SE 17 course. Each part has its own repository.

| Part | Topic | Status |
|:-:|---|:-:|
| 1 | [Java Fundamentals / Core Syntax](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax) | ✅ |
| 2 | [Expressions & Computations](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations) | ✅ |
| 3 | [Control Flow & Conditionals](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals) | ✅ |
| 4 | [Essential Java Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) | ✅ |
| 5 | [Functions & Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) | ✅ |
| 6 | [Object-Oriented Basics](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics) | ✅ |
| 7 | [Interfaces & Abstract Types](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types) | ✅ |
| 8 | [Functional Programming](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) | ✅ |
| 9 | [Data Structures & Type Safety](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety) | ✅ |
| 10 | [Data Processing Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) | ✅ |
| 11 | [Error Handling & i18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) | ✅ |
| 12 | [Java Module System (JPMS)](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) | ✅ |
| 13 | [Multithreading & Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) | ✅ |
| 14 | [File & Stream Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) | ✅ |
| 15 | [Database Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) | ✅ |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

---

## 📚 Recommended reading

This course is inspired by, and complements, the official study guide:

> **OCP Oracle Certified Professional Java SE 17 Developer Study Guide: Exam 1Z0-829**
> Scott Selikoff & Jeanne Boyarsky — Sybex

The course does not replace the book. All code, explanations and practice questions in this repository are original.

---

## 🤝 Contributing

Found a typo, a bug, or have an idea for a better example?
Feel free to [open an issue](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System/issues) or submit a pull request. Questions about the videos are welcome in the YouTube comments too.

---

## 📄 License

This project is licensed under the [MIT License](./LICENSE) — use the code freely to learn and practice.

---

<div align="center">

**⭐ If this repository helps you learn Java, give it a star — it helps other learners find it!**

Made with ☕ by **ADC with Mounir**

</div>
