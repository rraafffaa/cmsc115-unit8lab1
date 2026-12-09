# CMSC 115 – Unit 8 Lab 1: GitHub and JUnit

## Student Name
Rafeal Girma

## GitHub Repository URL
https://github.com/rraafffaa/cmsc115-unit8lab1

## Commit 1: Initial commit
Starter BuggyProgram with JUnit tests (Task1Test, Task2Test, Task3Test).

## Commit 2: Task 1 (getGrade)
- **Failing tests:** highScoreExceeds, middleScoreMeets, eightyIsMeets
- **Bug(s) found:** The "Exceeds" and "Meets" labels were swapped, so high scores returned "Meets" and middle scores returned "Exceeds". The boundaries also used `>` instead of `>=`, so a score of exactly 80 fell into "Does Not Meet" (and exactly 90 fell into the wrong category).
- **Fix:** Swapped the two return values and changed the conditions to `score >= 90` and `score >= 80`.

## Commit 3: Task 2 (sumEvenNumbers)
- **Failing tests:** mixedValues, noEvenNumbers, emptyArray, negativeEvens (all threw ArrayIndexOutOfBoundsException)
- **Bug(s) found:** The loop condition `i <= values.length` ran one step past the last index, causing ArrayIndexOutOfBoundsException. Once that was fixed, every result was still 1 too high because `sum` started at 1 instead of 0.
- **Fix:** Changed the loop condition to `i < values.length` and initialized `sum` to 0.

## Commit 4: Task 3 (sumRange)
- **Failing tests:** reversedBounds
- **Bug(s) found:** When `start` was greater than `end`, the loop condition `i <= end` was false immediately, so the loop never ran and the method returned 0 instead of the sum of the range.
- **Fix:** Used `Math.min` and `Math.max` to find the lower and upper bounds, then looped from the lower bound to the upper bound (inclusive), so the range is summed correctly in either order.

## Overall Reflection
1. How did the JUnit tests help you find the bugs?

2. How did committing after each fix help you track your progress?

3. What was the most challenging bug to fix, and why?

4. What would you do differently next time?

