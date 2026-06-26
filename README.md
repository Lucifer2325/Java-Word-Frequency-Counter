<div align="center">

# 📖 Java Word Frequency Counter

### Reads a large text file and counts how many times each word appears

[![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![File I/O](https://img.shields.io/badge/File%20I%2FO-FileReader%20%2B%20BufferedReader-5382a1?style=for-the-badge)]()
[![License: MIT](https://img.shields.io/badge/License-MIT-purple?style=for-the-badge)](LICENSE)

> Demonstrates efficient line-by-line file reading using `FileReader` and `BufferedReader`, with word frequency analysis and a formatted report.

</div>

---

## ✨ Features

| Feature | Description |
|---|---|
| 📂 **File Reading** | Reads any `.txt` file line-by-line using `FileReader` + `BufferedReader` |
| 📊 **Word Counting** | Counts every unique word using a `HashMap<String, Integer>` |
| 🏆 **Top 20 Report** | Displays the 20 most frequent words with rank, count, and % |
| 🔤 **Full Word List** | Lists all unique words alphabetically with their counts |
| 📈 **Visual Bar** | Inline bar chart (█) for frequency visualization |
| 🛡️ **Error Handling** | Graceful `FileNotFoundException` and `IOException` handling |
| 📝 **Auto Sample** | Creates a sample `article.txt` automatically if not found |

---

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or higher — [Download here](https://adoptium.net/)

### Compile & Run

```bash
# Clone the repo
git clone https://github.com/Lucifer2325/Java-Word-Frequency-Counter.git
cd Java-Word-Frequency-Counter

# Compile
javac WordFrequencyCounter.java

# Run (auto-creates article.txt if not found)
java WordFrequencyCounter
```

### Use Your Own File

Place any `.txt` file in the same directory and update line 22 in `WordFrequencyCounter.java`:

```java
String filePath = "your-file.txt";   // change this
```

---

## 📤 Sample Output

```
=======================================================
        WORD FREQUENCY COUNTER
=======================================================
Reading file: article.txt

FILE STATISTICS
-------------------------------------------------------
  Total Lines     : 15
  Total Words     : 163
  Unique Words    : 67

TOP 20 MOST FREQUENT WORDS
-------------------------------------------------------
  RANK   WORD                  COUNT
  ----------------------------------------
  1      java                  14     (8.59%)  ███████
  2      and                   8      (4.91%)  ████
  3      a                     5      (3.07%)  ██
  4      is                    5      (3.07%)  ██
  5      for                   4      (2.45%)  ██
  ...

ALL WORDS (Alphabetical Order)
-------------------------------------------------------
  a                         → 5
  allows                    → 1
  android                   → 1
  ...
```

---

## 🧠 How FileReader + BufferedReader Work

```
  ┌──────────────────────────┐
  │   DISK  (article.txt)    │
  └────────────┬─────────────┘
               │ raw bytes
               ▼
  ┌──────────────────────────┐
  │       FileReader         │  ← Opens file, converts bytes → chars
  └────────────┬─────────────┘
               │ character stream
               ▼
  ┌──────────────────────────┐
  │    BufferedReader        │  ← Adds 8KB buffer + readLine()
  │  [ 8KB internal buffer ] │
  └────────────┬─────────────┘
               │ one String per line
               ▼
  ┌──────────────────────────┐
  │    Your Java Program     │  ← Process each line
  └──────────────────────────┘
```

### Key Code

```java
try (
    FileReader     fr = new FileReader("article.txt");
    BufferedReader br = new BufferedReader(fr)
) {
    String line;
    while ((line = br.readLine()) != null) {
        // process each line
    }
} // streams auto-closed by try-with-resources
```

| Class | Role |
|---|---|
| `FileReader` | Opens the file; reads raw characters one at a time |
| `BufferedReader` | Wraps FileReader; adds 8KB buffer + `readLine()` method |
| `readLine()` | Returns one line as `String`; returns `null` at end of file |

---

## 🗺️ Word Counting Logic

```
Line:  "Java is a powerful Java language!"
         ↓  toLowerCase()
       "java is a powerful java language!"
         ↓  replaceAll("[^a-z\\s]", "")   ← removes punctuation
       "java is a powerful java language"
         ↓  split("\\s+")                 ← split by whitespace
       ["java", "is", "a", "powerful", "java", "language"]
         ↓  HashMap.put(word, count + 1)
       { java→2, is→1, a→1, powerful→1, language→1 }
```

---

## 📁 Project Structure

```
Java-Word-Frequency-Counter/
│
├── WordFrequencyCounter.java   # Main program
├── article.txt                 # Auto-generated sample input file
├── .gitignore                  # Java ignores
└── README.md                   # This file
```

---

## 📄 License

MIT License — see [LICENSE](LICENSE) for details.

---

## 👨‍💻 Author

**Suraj Burkul** — [@Lucifer2325](https://github.com/Lucifer2325)

> Demonstrates Java File I/O best practices using `FileReader`, `BufferedReader`, `HashMap`, and `try-with-resources`.

---

<div align="center">⭐ Star this repo if it helped you! ⭐</div>
