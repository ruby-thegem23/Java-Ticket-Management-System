# 🎭 NEAT Loyalty Ticket System

A Java coursework project developed for CSC8019 at Newcastle University.
Achieved a grade of **94 / 100**.

---

## 📝 Project Overview

An interactive console-based ticket management system for the North East Arts Trust (NEAT) loyalty scheme.
Members can purchase and cancel tickets for shows, with all business rules enforced automatically.

---

## ✨ Features

- **Interactive Menu** — Staff can list tickets, view members, buy, or cancel tickets
- **Sorted Display** — Tickets sorted alphabetically by name; members sorted by surname then first name
- **Purchase Rules** — Max 3 different ticket types per member; stock checked before purchase
- **Cancellation** — Members can return any quantity of a ticket type they hold
- **Letter Generation** — Automatically writes to `letters.txt` when tickets are unavailable
- **Input Validation** — Handles invalid names, ticket names, negative quantities, and non-integer input

---

## 🧱 Design Highlights

- **`SortedLinkedList<E>`** — Generic subclass of `LinkedList<E>` that maintains ascending order using `Comparable<E>`; no built-in sort methods used
- **`Comparable<E>`** — `Member` sorts by surname then first name; `Ticket` sorts by name
- **Unmodifiable collections** — `Member.getHaving()` returns a read-only map to protect internal state
- **File I/O** — Reads member and ticket data from `input_data.txt`; appends unavailability letters to `letters.txt`
- **Javadoc** — All public classes and methods documented

---

## 🛠️ Tech Stack

- Java (Generics, Inheritance, Comparable, Collections, File I/O)
- No external libraries

---

## 📁 Project Structure

```
├── MainProgram.java        # Entry point — menu loop, purchase, cancel logic
├── Member.java             # Member class with ticket holdings
├── Ticket.java             # Ticket class with stock management
├── SortedLinkedList.java   # Generic sorted linked list (Task 1)
├── input_data.txt          # Sample input file (members + tickets)
├── letters.txt             # Auto-generated unavailability letters
└── clerk.txt               # Sample program output log
```

---

## ▶️ How to Run

```bash
# Compile
javac *.java

# Run (input_data.txt must be in the same directory)
java MainProgram
```

Then use the menu:
- `t` — List all tickets and availability
- `m` — List all members and their ticket holdings
- `b` — Buy tickets
- `c` — Cancel tickets
- `f` — Finish

---

## 🏫 Academic Context

Developed as assessed coursework for **CSC8023 — Object Oriented Programming**
at Newcastle University(November 2025).

> *AI tools were used only for brainstorming and debugging, in accordance with the module policy.*
