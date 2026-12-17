# ATM Cash Dispensing – Algorithm Analysis

An algorithm analysis project that explores the Saudi Riyal ATM cash dispensing problem by implementing and comparing three algorithmic approaches: Brute Force, Greedy, and Dynamic Programming.

## Overview

The project investigates how different algorithm design techniques can solve the ATM cash dispensing problem.

The objective is to determine the optimal combination of Saudi Riyal banknotes required to fulfill a withdrawal amount while minimizing the total number of banknotes dispensed.

The three approaches are evaluated based on correctness, optimality, theoretical time complexity, space complexity, and experimental execution time.

## Problem Description

Given a withdrawal amount and a set of available Saudi Riyal denominations, the goal is to find a combination of banknotes that exactly matches the requested amount using the minimum possible number of notes.

**Available Denominations:**
- 1 SAR
- 5 SAR
- 10 SAR
- 50 SAR
- 100 SAR
- 500 SAR

**Objective:** Minimize the total number of banknotes used for each withdrawal.

## Algorithms Implemented

### 1. Brute Force

Uses recursive backtracking to explore all possible combinations of banknotes and find the solution with the minimum number of notes.

- Guarantees an optimal solution by examining all possible combinations.
- Becomes computationally expensive as the withdrawal amount increases.
- Serves as a baseline for comparing algorithm performance.

### 2. Greedy Algorithm

Selects the largest available denomination that does not exceed the remaining withdrawal amount at each step.

- Simple and fast to execute.
- Produces optimal results for the Saudi Riyal denomination system.
- Does not guarantee an optimal solution for all possible denomination systems.

### 3. Dynamic Programming

Uses a bottom-up approach to solve the problem by breaking it into smaller subproblems and storing previously computed results to avoid redundant calculations.

- Guarantees an optimal solution for valid positive denomination systems with unlimited availability of each denomination.
- Avoids repeated calculations.
- Requires additional memory to store intermediate results.

## Algorithm Comparison

| Criterion | Brute Force | Greedy | Dynamic Programming |
|---|---|---|---|
| Optimality | Always optimal | Optimal for SAR denominations | Always optimal |
| Approach | Recursive Backtracking | Greedy Selection | Bottom-Up DP |
| Time Complexity | O(n^d) | O(d) | O(n × d) |
| Space Complexity | O(d) | O(d) | O(n) |
| Main Advantage | Explores all possible combinations | High efficiency | Guarantees optimality |

## Complexity Analysis

The theoretical time and space complexities of the implemented algorithms are:

| Algorithm | Time Complexity | Space Complexity |
|---|---|---|
| Brute Force | O(n^d) | O(d) |
| Greedy | O(d) | O(d) |
| Dynamic Programming | O(n × d) | O(n) |

Where:
- **n:** Represents the withdrawal amount.
- **d:** Represents the number of available denominations.

*Note: The Brute Force time complexity represents an upper bound for the recursive search. The actual execution time depends on the input amount and the number of possible combinations.*

## Experimental Results

The algorithms were evaluated by measuring their execution time using Java's `System.nanoTime()` method.

The experimental comparison focuses on the time required by each algorithm to calculate the banknote combination for a given withdrawal amount.

The results illustrate the performance differences between the three approaches and their practical efficiency.

## Key Findings

- All three algorithms produce optimal results for the tested Saudi Riyal denominations.
- Greedy provides an efficient solution with low execution time.
- Dynamic Programming guarantees optimality while avoiding redundant calculations.
- Brute Force guarantees an optimal solution but becomes computationally expensive as the withdrawal amount increases.

## Technologies Used

- **Programming Language:** Java

## Project Objectives

- Understand and implement different algorithm design techniques.
- Compare algorithmic efficiency through theoretical and experimental analysis.
- Evaluate the trade-offs between execution time, memory usage, and optimality.
- Apply algorithm design concepts to a practical ATM cash dispensing problem.

## Results Visualization

The following figures present the experimental results and algorithm performance comparison.

![Execution Results](z-result.jpeg)

![Results Figure](z-result_figure.jpeg)
