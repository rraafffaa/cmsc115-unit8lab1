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

   The tests showed exactly which inputs gave the wrong answer and what the correct answer should have been. For getGrade, the failure messages (like "expected: <Exceeds> but was: <Meets>") made it obvious the labels were swapped, and the test for a score of exactly 80 showed the boundary was wrong. For sumEvenNumbers, every test threw an ArrayIndexOutOfBoundsException, which pointed straight to the loop condition. For sumRange, the normal cases passed, so only the reversed-bounds test revealed the problem, which is an edge case I would not have thought to check by hand.

2. How did committing after each fix help you track your progress?

   Each commit holds exactly one fix, so the history on GitHub shows a clear step-by-step record of what changed and why. If a later change broke something, I could compare it against the previous commit or go back to it. It also made it easy to see that each task was finished before moving on to the next one.

3. What was the most challenging bug to fix, and why?

   sumRange was the most challenging because the code looked correct and passed most of its tests. The bug only appeared when start was greater than end, where the loop never ran and the method quietly returned 0 instead of crashing. Since there was no error message, I had to think about what the loop condition does on the first check to understand why it returned 0.

4. What would you do differently next time?

   I would run all the tests before changing anything and read every failure message first, so I understand all the bugs before fixing them. I would also think about edge cases like empty arrays, boundary values, and reversed inputs while writing code, instead of only testing the typical case.
