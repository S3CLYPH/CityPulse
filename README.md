# CityPulse - Smart Citizen Service Portal

> A Java console application for municipal citizen billing - property tax, water charges, records and revenue insights, in one menu-driven program.

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Type](https://img.shields.io/badge/Type-Console%20Application-blue)
![License](https://img.shields.io/badge/License-MIT-green)

Built as a **1st semester B.Tech CSE project at KL University**, CityPulse grows step by step through six Java modules - from a simple bill calculator to a complete service portal with file storage, searching, sorting and an analytics dashboard.

## Contents

- [Features](#features)
- [Demo](#demo)
- [Billing Logic](#billing-logic)
- [Getting Started](#getting-started)
- [Project Structure](#project-structure)
- [Modules Overview](#modules-overview)
- [Concepts Used](#concepts-used)
- [Future Improvements](#future-improvements)
- [About](#about)
- [License](#license)

## Features

- Register a citizen and generate a formatted service statement
- Property tax, water charge and fixed service charge calculation
- **Senior rebate** - 10% off property tax for citizens aged 60+
- **Late fee calculator** - 2% per month, calculated recursively
- Records saved to and reloaded from `citizens.txt`, malformed lines skipped safely
- Search citizens by name, sorted reports by amount and by zone
- **Analytics dashboard** - total citizens, senior citizens, total revenue, citizens by zone, top 3 payers
- Input validation throughout: age 1-120, zone 1-5, non-negative values, custom exceptions

## Demo

![CityPulse Analytics Dashboard](docs/dashboard.png)

Registering a citizen (sample data loaded from `sample-data/citizens.txt`):

```text
========================================
          CITYPULSE SERVICE STATEMENT
========================================
Citizen[name=Meera Shah, age=42, zone=4]
----------------------------------------
Property Tax                      :  15000.00
Water Charge                      :    900.00
Service Charge                    :    100.00
----------------------------------------
TOTAL AMOUNT                      :  16000.00
========================================
```

Analytics dashboard:

```text
====== CITYPULSE ANALYTICS DASHBOARD ======
Total citizens   : 4
Senior citizens  : 2
Total revenue    : 61600.00
Average amount   : 15400.00
Citizens by zone : {1=1, 2=1, 3=1, 4=1}
Top payers:
  Anita Rao        21350.00
  Ravi Kumar       16900.00
  Meera Shah       16000.00
===========================================
```

Full run: [docs/sample-output.txt](docs/sample-output.txt)

## Billing Logic

| Item | Formula |
|---|---|
| Property Tax | `(property value x tax rate) / 100` |
| Senior Rebate | `10% of property tax` (age >= 60) |
| Water Charge | `water usage x 5.0` |
| Service Charge | `100.0` (fixed) |
| Total | `property tax - rebate + water charge + service charge` |
| Late Fee | `amount x 1.02 ^ months late` |

## Getting Started

**Prerequisite:** JDK 17 or newer - check with `javac -version`.

### Run the integrated project

```bash
cd src
javac CityPulse.java
java CityPulse
```

Or use the helper script from the project root: `run.bat` on Windows, `./run.sh` on Linux/macOS.

On first run the program creates `citizens.txt`. To try search, reports and the dashboard straight away, copy `sample-data/citizens.txt` into the `src` folder before starting.

### Run an individual module

Each module runs on its own. Compile modules **separately** - while learning OOP, some modules reuse simple class names like `Citizen`, so they are not meant to be compiled together:

```bash
cd modules/Module1
javac Module1.java
java Module1
```

## Project Structure

```text
CityPulse/
|-- README.md
|-- LICENSE
|-- CONTRIBUTING.md
|-- run.sh / run.bat          # One-step compile & run helpers
|-- src/
|   `-- CityPulse.java        # Integrated final project (Modules 1-6)
|-- modules/
|   |-- Module1/Module1.java  # Foundations: variables, constants, Scanner, printf
|   |-- Module2/Module2.java  # Control flow: if/else, switch, loops
|   |-- Module3/Module3.java  # Methods, overloading, recursion, arrays
|   |-- Module4/Module4.java  # OOP & exceptions: classes, inheritance, interfaces
|   |-- Module5/Module5.java  # Strings, sorting, file I/O
|   `-- Module6/Module6.java  # Collections & streams, dashboard analytics
|-- sample-data/
|   `-- citizens.txt          # Sample records
`-- docs/
    `-- sample-output.txt     # Output of a full verified run
```

## Modules Overview

| Module | Topic | What it adds |
|---|---|---|
| 1 | Foundations | Variables, data types, constants, operators, `Scanner`, formatted output |
| 2 | Control Flow | `if / else`, `switch`, loops, senior rebate, usage categories |
| 3 | Methods & Arrays | Methods, overloading, recursion for late fee, 1D / 2D arrays |
| 4 | OOP & Exceptions | `Citizen` class, encapsulation, constructors, inheritance, `Billable` interface, custom exception |
| 5 | Strings & Files | `split()` / `trim()`, `StringBuilder`, sorting & searching, file I/O |
| 6 | Collections & Streams | Filtering, grouping, reducing, zone-wise revenue, top payers |

## Concepts Used

Classes and objects, encapsulation, inheritance (hierarchical and multilevel), polymorphism, interfaces, method overloading and overriding, custom checked exceptions, `try-catch-finally` and multi-catch, recursion, collections (`ArrayList`, `Map`, `TreeMap`), streams and lambdas, `Comparable` / `Comparator`, and file handling with `BufferedReader` / `BufferedWriter`.

## Future Improvements

- Update / delete a saved citizen record from the menu
- Unit tests for the billing formulas
- A simple GUI version of the statement screen

## About

Built as a 1st semester B.Tech CSE project.

**University:** KL University - Freshman Engineering Department

## References

- Schildt - *Java: The Complete Reference*
- Horstmann - *Core Java, Volume I*
- Oracle Java Tutorials

## License

Released under the [MIT License](LICENSE).
