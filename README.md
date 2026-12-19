# CG_GLA_ExcellerEdge_Program

## Day 01: Problem Statements and Specifications

This repository contains the problem statements, business rules, and sample test cases for Day 01 of the CG GLA ExcellerEdge Program.

---

### Table of Contents
- [Question 01: Annual Personal Income Tax Progressive Slab Calculator](#question-01-annual-personal-income-tax-progressive-slab-calculator)
- [Question 02: Freight Cargo Multi-Zone Distance and Hazard Tariff](#question-02-freight-cargo-multi-zone-distance-and-hazard-tariff)
- [Question 03: Calendar Next-Day Date Rollover Calculator](#question-03-calendar-next-day-date-rollover-calculator)
- [Question 04: Angle Between Hour Hand and Minute Hand](#question-04-angle-between-hour-hand-and-minute-hand)
- [Question 05: Quadratic Equation Roots Nature and Value Finder](#question-05-quadratic-equation-roots-nature-and-value-finder)
- [Question 06: Hotel Room Tariff With Season, Weekend & Breakfast Rules](#question-06-hotel-room-tariff-with-season-weekend--breakfast-rules)
- [Question 07: Three-Factor Loan Approval Risk Tier Screener](#question-07-three-factor-loan-approval-risk-tier-screener)

---

## Question 01: Annual Personal Income Tax Progressive Slab Calculator

### Scenario
At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, `annualTaxableIncome` is taxed according to the following rules:

| Annual Taxable Income Band | Tax Rate |
| :--- | :--- |
| Up to Rs 300,000 | 0% (Tax-free) |
| Rs 300,001 to Rs 700,000 | 5% |
| Rs 700,001 to Rs 1,200,000 | 10% |
| Above Rs 1,200,000 | 15% |

A 4% health-and-education cess applies on top of the calculated base tax.

### Problem Requirement
Calculate the progressive annual taxable income tax across four slabs, add the 4% cess, and report the base tax, cess, total tax, and net annual take-home pay for a client earning Rs 1,400,000.00.

### Rules Summary
- **Progressive Bands:** 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
- **Cess:** Add 4% cess on the computed base tax.
- **Report:** Print base tax, cess, total tax, and net take-home income.

### Sample Input
```text
Annual Taxable annualTaxableIncome: Rs 1400000.00
```

### Sample Output
```text
Base Tax       : Rs 100000.00
Cess (4%)      : Rs 4000.00
Total Tax      : Rs 104000.00
Net Take-Home  : Rs 1296000.00
```

---

## Question 02: Freight Cargo Multi-Zone Distance and Hazard Tariff

### Scenario
At Continental Haulage, dispatchers price shipments using destination zones. Additional fees apply based on weight, cargo type, and delivery priority.

| Zone Code | Region | Rate (Rs/kg) |
| :---: | :--- | :--- |
| `'N'` | North | Rs 12/kg |
| `'S'` | South | Rs 15/kg |
| `'E'` | East | Rs 18/kg |
| `'W'` | West | Rs 14/kg |

- Shipments weighing over 50 kg carry a 10% heavy-load handling fee.
- Hazardous cargo adds a flat Rs 500.00 safety escort surcharge.
- Priority overnight service multiplies the combined charge by 1.25.

### Problem Requirement
Compute the total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier. Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone `'E'`.

### Rules Summary
- **Zone Base:** Multiply weight by zone rate (N:12, S:15, E:18, W:14).
- **Surcharges:** Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
- **Priority Multiplier:** Multiply combined total by 1.25 when overnight priority is selected.

### Sample Input
```text
Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
```

### Sample Output
```text
Zone Base Charge  : Rs 1080.00
Heavy Fee (10%)   : Rs 108.00
Hazard Escort Fee : Rs 500.00
Priority Total    : Rs 2110.00
```

---

## Question 03: Calendar Next-Day Date Rollover Calculator

### Scenario
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.

### Problem Requirement
Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover. Compute tomorrow's exact date starting from `28-02-2024` and verify it rolls smoothly to `29-02-2024`.

### Rules Summary
- **Month Length Rule:** Handle 31-day months, 30-day months, and leap-aware February.
- **Year Rollover:** December 31 moves to `01-01` of `(year + 1)`.

### Sample Input
```text
Current Date: 28-02-2024
```

### Sample Output
```text
Next Date: 29-02-2024
```

---

## Question 04: Angle Between Hour Hand and Minute Hand

### Problem Requirement
Calculate the angle between the hour hand and the minute hand of a standard analog clock for a given time.

---
