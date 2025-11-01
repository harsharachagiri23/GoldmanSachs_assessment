# Balancing Teams ⚖️

## Problem Description

A sports coach must ensure that two teams in a competition, **Team A** and **Team B**, are equally strong.

Team A has **n** players and Team B has **m** players, with skill levels stored in arrays `teamA` and `teamB`, respectively. A value of **0** indicates that the team lacks a player in that position.

The coach wants to add players in every empty position (skill level of 0) such that the teams achieve an **equal total skill sum**.

### Function Task

Return the **minimum possible equal sum** of total skill. If such a sum is not possible, return **-1**.

---

## Function Details

### `equalTeamSkill`

Complete the function `equalTeamSkill` in the editor.

**Signature:**
```java
public static int equalTeamSkill(List<Integer> teamA, List<Integer> teamB)
```

# Team Formation 🏆

## Problem Description

You need to select a team of employees based on their evaluation scores. The selection process follows a specific set of rules, which must be repeated until the required team size is reached.

### Selection Rules

1.  **Select** the employee with the **highest score** from either the **first $k$ employees** or the **last $k$ employees** in the current score list.
2.  **Remove** the selected employee from the list.
3.  **Repeat** this process until `team_size` employees have been selected.

### Tie-Breaking Rule

* If multiple employees have the same highest score, select the one with the **lowest index** (i.e., the one closest to the beginning of the list).
* **Note:** If there are fewer than $k$ employees remaining in the list, consider the entire remaining list for both the "first $k$" and "last $k$" segments.

### Goal

Return the **sum of the scores** of all members selected for the team.

---

## Function Details

### `teamFormation`

Complete the function `teamFormation`.

**Signature:**
```java
public static long teamFormation(List<Integer> score, int team_size, int k)
```