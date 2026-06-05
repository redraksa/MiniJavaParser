# MiniJava Syntax & Lexical Analyzer

A robust syntax analyzer (parser) for the **MiniJava** programming language built using **C++17, Flex (Lexer), and Bison (Parser)**. 

The primary focus of this project is **fault-tolerant parsing**. Instead of crashing on the first syntax error, the parser utilizes intelligent panic-mode error recovery (`yyerrok`) to skip malformed code blocks (e.g., inside statements, class bodies, or blocks) and continue validation.

## Features
* **Full Lexical Validation:** Detects unknown characters and properly tracks token lines/columns for accurate error reporting.
* **Intelligent Error Recovery:** Parses past errors in statements, expressions, and class definitions to find all compilation problems in a single run.
* **Automated Testing Suite:** Includes a shell script to automatically run benchmarks against `.java` test files.

## Prerequisites
Before building, ensure you have the following tools installed in your environment (e.g., MinGW64/MSYS2 on Windows, or native Linux):
* `g++` (with C++17 support)
* `make`
* `flex`
* `bison`

## Installation & Building

To build the project from scratch, simply run `make` in the repository root directory:

```bash
make
