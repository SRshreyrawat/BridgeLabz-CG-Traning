# CG GLA ExcellerEdge Program

This repository contains Java problem statements and implementations completed as part of the CG GLA ExcellerEdge training program.

## Contents

- [Day 01](#day-01)
- [Day 02](#day-02)
- [Day 03](#day-03)
- [Day 04](#day-04)
- [Day 05](#day-05)
- [Day 06](#day-06)

---

## Day 01

### 1. Annual Personal Income Tax Progressive Slab Calculator

#### Scenario
At Summit Advisory, tax consultant Priya calculates annual tax estimates for salaried clients using a four-band progressive tax schedule.

| Annual Taxable Income Band | Tax Rate |
| :--- | :--- |
| Up to Rs 300,000 | 0% |
| Rs 300,001 to Rs 700,000 | 5% |
| Rs 700,001 to Rs 1,200,000 | 10% |
| Above Rs 1,200,000 | 15% |

#### Requirement
Calculate the progressive base tax, add a 4% health-and-education cess, and report the total tax and net annual take-home pay.

#### Sample Input
```text
Annual taxable income: Rs 1,400,000
```

#### Sample Output
```text
Base Tax: Rs 100,000.00
Cess (4%): Rs 4,000.00
Total Tax: Rs 104,000.00
Net Take-Home: Rs 1,296,000.00
```

#### Rules
- 0 to Rs 300,000 is tax-free.
- Calculate tax progressively for each applicable slab.
- Add 4% cess on the computed base tax.
- Print the base tax, cess, total tax, and net take-home income.

---

### 2. Freight Cargo Multi-Zone Distance and Hazard Tariff

#### Scenario
At Continental Haulage, shipment charges depend on the destination zone, cargo weight, hazardous status, and delivery priority.

| Zone | Rate |
| :---: | :--- |
| N | Rs 12 per kg |
| S | Rs 15 per kg |
| E | Rs 18 per kg |
| W | Rs 14 per kg |

#### Requirement
Calculate the total tariff for a 60 kg hazardous priority shipment heading to Zone E.

#### Rules
- Calculate the base charge by multiplying weight by the zone rate.
- Add a 10% heavy-load fee if weight is greater than 50 kg.
- Add a Rs 500 hazardous-cargo escort fee.
- Multiply the combined charge by 1.25 for overnight priority service.

#### Sample Input
```text
Zone: E
Weight: 60 kg
Hazardous: Yes
Priority: Overnight
```

#### Sample Output
```text
Zone Base Charge: Rs 1,080.00
Heavy Fee (10%): Rs 108.00
Hazard Escort Fee: Rs 500.00
Priority Total: Rs 2,110.00
```

---

### 3. Calendar Next-Day Date Rollover Calculator

#### Scenario
At Meridian Bank, clerks need to determine the exact next calendar date while handling month lengths, February in leap years, and year rollover.

#### Requirement
Calculate tomorrow's date from a given day, month, and year.

#### Rules
- Handle 28-day and 29-day February.
- Handle both 30-day and 31-day months.
- Roll December 31 forward to January 1 of the next year.

#### Sample Input
```text
Current Date: 28-02-2024
```

#### Sample Output
```text
Next Date: 29-02-2024
```

---

### 4. Angle Between Hour and Minute Hands

#### Scenario
Calculate the smaller angle between the hour and minute hands of an analog clock for a given time.

#### Requirement
Use the clock positions to calculate the absolute angle and return the smaller angle not exceeding 360 degrees.

#### Formula
```text
Angle = Absolute difference of
        (30 x hour position) and (5.5 x minute position)
Smaller angle = minimum(angle, 360 - angle)
```

#### Sample Input
```text
Hour: 3
Minute: 15
```

#### Sample Output
```text
Angle between hour and minute hand: 7.5
```

---

## Day 02

### 1. Quadratic Equation Roots and Nature Finder

#### Scenario
Engineering tutor Kabir evaluates quadratic equations in the form `ax^2 + bx + c = 0`, where `a != 0`.

#### Requirement
Calculate the discriminant, classify the nature of the roots, and display real roots to two decimal places when available.

#### Formula
```text
Discriminant D = b^2 - 4ac
Root 1 = (-b + sqrt(D)) / (2a)
Root 2 = (-b - sqrt(D)) / (2a)
```

#### Rules
- `D > 0`: Two distinct real roots.
- `D = 0`: One repeated real root.
- `D < 0`: Complex roots with no real value.

#### Sample Input
```text
a = 1
b = -5
c = 6
```

#### Sample Output
```text
Discriminant: 1.00 | Nature: Two Real Roots
Root 1: 3.00 | Root 2: 2.00
```

---

### 2. Hotel Room Tariff Calculator

#### Scenario
LakeView Resort calculates room charges using room tier, peak season, weekend charges, and breakfast.

| Room Code | Room Type | Base Nightly Rate |
| :---: | :--- | :--- |
| S | Standard | Rs 2,500 |
| D | Deluxe | Rs 4,000 |
| U | Suite | Rs 7,000 |

#### Requirement
Calculate the total bill for a 3-night Peak-season Weekend Deluxe booking with breakfast.

#### Rules
- Add 25% to the base room rate during peak season.
- Add Rs 500 per night for a weekend stay.
- Add Rs 350 per night for breakfast.
- Multiply the final nightly rate by the number of nights.

#### Sample Input
```text
Room: D
Nights: 3
Peak Season: Yes
Weekend: Yes
Breakfast: Yes
```

#### Sample Output
```text
Nightly Rate: Rs 5,850.00
3-Night Total: Rs 17,550.00
```

---

### 3. Three-Factor Loan Approval Risk Screener

#### Scenario
ApexCredit Bank evaluates credit score, annual income, and debt-to-income ratio before assigning a loan decision.

#### Requirement
Classify an application as Prime, Standard, Manual Review, or Rejected.

#### Rules
1. Reject applications with a credit score below 600.
2. Approve at 9.0% for scores of 750 or above and debt ratios up to 40%.
3. Approve at 11.5% for scores from 600 to 749, debt ratios up to 35%, and income of at least Rs 400,000.
4. Use Manual Review for all other combinations.

#### Sample Input
```text
Credit Score: 780
Annual Income: Rs 900,000
Debt Ratio: 32%
```

#### Sample Output
```text
Loan Decision: Approved (Prime 9.0%)
```

---

### 4. Overlap Rectangle Checker

#### Scenario
MegaBay Storage verifies whether two axis-aligned rectangular floor zones overlap and determines the overlap area.

#### Requirement
Calculate overlap width and height for two rectangles, report whether they overlap, and print the overlap area.

#### Rules
- `overlap width = min(x2, x4) - max(x1, x3)`
- `overlap height = min(y2, y4) - max(y1, y3)`
- Rectangles overlap only when width and height are both greater than zero.
- Overlap area equals overlap width multiplied by overlap height.

#### Sample Input
```text
Zone 1: (0,0) to (5,5)
Zone 2: (3,3) to (8,8)
```

#### Sample Output
```text
Zones Overlap: Yes | Overlap Area: 4 sq.m
```

---

## Day 03

### 1. Smart Thermostat Seasonal Energy Mode Selector

#### Scenario
The GreenTower facility panel selects an HVAC mode from the season and room temperature.

| Season | Temperature | Mode |
| :--- | :--- | :--- |
| Summer | Above 28 C | High Cool |
| Summer | 23 C to 28 C | Eco Cool |
| Summer | Below 23 C | Fan Only |
| Winter | Below 16 C | High Heat |
| Winter | 16 C to 22 C | Eco Heat |
| Winter | Above 22 C | Fan Only |

#### Requirement
Select the thermostat mode using the season and temperature thresholds.

#### Sample Input
```text
Season: S
Room Temperature: 26 C
```

#### Sample Output
```text
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

---

### 2. Combined Access Rights Checker

#### Scenario
ArchiveVault encodes View, Edit, and Delete permissions in a compact numeric mask.

| Permission | Flag |
| :--- | :---: |
| View | 1 |
| Edit | 2 |
| Delete | 4 |

#### Requirement
Decode a permission code and report whether each right is enabled.

#### Rules
- Use independent bitwise checks for View, Edit, and Delete.
- Print `Yes` when `(code & flag) == flag`; otherwise print `No`.

#### Sample Input
```text
Permission Code: 5
```

#### Sample Output
```text
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

---

### 3. University Ending Score and Honors Standing Converter

#### Scenario
Meridian Institute combines three subject marks into a percentage and 10-point score, then assigns an academic standing.

#### Requirement
Calculate the average percentage and score, and assign the appropriate standing.

#### Rules
- Any subject below 40: Fail.
- Score at least 8.5 and every subject at least 50: First Division with Distinction.
- Score at least 6.0: First Division.
- Score at least 4.0: Pass.
- Otherwise: Fail.

#### Sample Input
```text
Marks: 92, 88, 90
```

#### Sample Output
```text
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
```

---

### 4. Water Supply Meter Tiered Commercial Bill

#### Scenario
CityWater applies progressive usage slabs to commercial water consumption.

| Usage Slab | Rate |
| :--- | :--- |
| 0 to 20 kL | Rs 15 per kL |
| 21 to 50 kL | Rs 28 per kL |
| Above 50 kL | Rs 42 per kL |

#### Requirement
Calculate the usage charge and apply the applicable rebate or levy.

#### Rules
- Deduct Rs 100 if usage is below 15 kL.
- Add a 12% levy if usage is above 60 kL.
- Do not apply both a rebate and a levy to the same bill.

#### Sample Input
```text
Usage: 65 kL
```

#### Sample Output
```text
Usage Charge: Rs 1,770.00 | Levy (12%): Rs 212.40 | Total: Rs 1,982.40
```

---

## Day 04

### 1. Exact Change Coin and Note Minimum Breakdown

#### Scenario
Central Metro Vending must return exact change using the fewest standard Indian currency denominations.

#### Requirement
Calculate the change and break it into notes and coins from Rs 500 down to Re 1.

#### Rules
- Change equals the paid amount minus the ticket fare.
- Process denominations from largest to smallest.
- Display the count of each denomination used.

#### Sample Input
```text
Paid: Rs 2,000
Ticket Fare: Rs 637
```

#### Sample Output
```text
Change Owed: Rs 1,363
500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1
```

---

### 2. Train Arrival 24-Hour Time Addition with Day Rollover

#### Scenario
At a railway station, Meera calculates the arrival time after adding a journey duration to a 24-hour departure time.

#### Requirement
Return the wrapped arrival time and the number of days after departure.

#### Rules
- Convert departure time and duration to total minutes.
- Divide total minutes by 1440 to determine day rollover.
- Convert the remaining minutes to hours and minutes.

#### Sample Input
```text
Departure: 22:45
Travel Duration: 195 minutes
```

#### Sample Output
```text
Arrival Time: 02:00 (+1 day)
```

---

### 3. Parcel Delivery Priority Lane Score Assigner

#### Scenario
Before dispatch, a supervisor assigns a numeric priority score to each parcel.

| Attribute | Points |
| :--- | :---: |
| Fragile | 40 |
| Perishable | 50 |
| Express | 30 |
| Distance above 200 km | 20 |

#### Requirement
Calculate the priority score and assign an urgency tier.

#### Rules
- Score at least 80: Tier-1 Urgent.
- Score from 40 to 79: Tier-2 Fast.
- Score below 40: Tier-3 Standard.

#### Sample Input
```text
Fragile: Yes
Perishable: No
Express: Yes
Distance: 250 km
```

#### Sample Output
```text
Priority Score: 90 | Tier: Tier-1 Urgent
```

---

## Day 05

### 1. Spiral Clockwise 3x3 Warehouse Shelf Walk

#### Scenario
An inventory drone traverses a rectangular warehouse shelf grid in clockwise inward spiral order.

#### Requirement
Print all grid values in spiral order from the top-left boundary inward.

#### Rules
- Traverse the top row left to right.
- Traverse the right column top to bottom.
- Traverse the bottom row right to left.
- Traverse the left column bottom to top.
- Repeat with narrowed boundaries until every cell is visited.

#### Sample Input
```text
Grid:
1 2 3
4 5 6
7 8 9
```

#### Sample Output
```text
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

---

### 2. Grid 90-Degree Clockwise Floor Plan Rotator

#### Scenario
Architect Diya rotates a square floor-plan grid 90 degrees clockwise.

#### Requirement
Transpose the grid, reverse each row, and print the rotated result.

#### Sample Input
```text
1 2 3
4 5 6
7 8 9
```

#### Sample Output
```text
Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]
```

---

### 3. Terrain Map Saddle Point Lookout Spotter

#### Scenario
Hiker Arjun searches an elevation grid for a saddle point: the minimum value in its row and the maximum value in its column.

#### Requirement
Find and print the saddle point, if it exists, using 1-based row and column numbers.

#### Rules
- The value must be the minimum of its row.
- The value must be the maximum of its column.
- Print `No saddle point found.` if no valid point exists.

#### Sample Input
```text
3 7 8
9 11 13
15 16 17
```

#### Sample Output
```text
Saddle Point: 15 at (Row 3, Col 1)
```

---

## Day 06

### 1. Number Triangle Pascal Rows Builder

#### Scenario
A mathematics teacher creates Pascal's triangle on a chalkboard.

#### Requirement
Generate and print the first five rows.

#### Rules
- The first and last element of every row is 1.
- Each inner element equals the sum of the two elements above it.

#### Sample Output
```text
1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
```

---

### 2. Daily Profit Best Unbroken Streak Total

#### Scenario
Shop owner Harish records daily profit and loss values and wants the largest sum across any contiguous period.

#### Requirement
Use a running streak sum to find the maximum contiguous subarray sum.

#### Rules
- Start a new streak at the current value if it is greater than the previous streak plus the current value.
- Preserve the highest streak total encountered.

#### Sample Input
```text
Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
```

#### Sample Output
```text
Best Unbroken Streak Total: 6
```

---

### 3. Grid Row and Column Zero Cleaner

#### Scenario
A status sheet contains `0` values representing failed sectors. The complete row and column of every original zero must be cleared.

#### Requirement
Perform the zeroing operation without chain reactions.

#### Rules
- Record all rows containing an original zero.
- Record all columns containing an original zero.
- In a second pass, set those recorded rows and columns to zero.

#### Sample Input
```text
1 1 1
1 0 1
1 1 1
```

#### Sample Output
```text
[1, 0, 1]
[0, 0, 0]
[1, 0, 1]
```

---

### 4. Stock Price Single Buy-and-Sell Best Profit

#### Scenario
Investor Neha identifies the maximum profit from one stock purchase followed by a later sale.

#### Requirement
Track the lowest previous price and calculate the potential profit for each subsequent price.

#### Rules
- Buy and sell on different days.
- The sell day must occur after the buy day.
- Print Rs 0 when no profitable transaction is possible.

#### Sample Input
```text
Daily Prices: [70, 15, 50, 30, 65, 40]
```

#### Sample Output
```text
Best Profit: Rs 50 (Buy at Rs 15, Sell at Rs 65)
```

---

### 5. Number Line Longest Consecutive Run Spotter

#### Scenario
A race coordinator receives mixed badge numbers and needs the longest consecutive whole-number sequence.

#### Requirement
Find the length of the longest sequence of consecutive integers, ignoring duplicates.

#### Rules
- Sort or otherwise organize the numbers.
- Ignore repeated values.
- Increment the run only when the next value equals the current value plus one.

#### Sample Input
```text
Badge Numbers: [100, 4, 200, 1, 3, 2]
```

#### Sample Output
```text
Longest Consecutive Run Length: 4
```
