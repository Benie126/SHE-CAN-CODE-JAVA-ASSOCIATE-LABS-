# Exercise 1.2: Collections Comparison

## Overview
This program compares performance of different Java collections:
- ArrayList
- LinkedList
- HashSet
- TreeSet

## Operations tested
- Insertion of 1000 SKUs
- Lookup of an element
- Iteration through all elements

## Findings
- HashSet had the fastest lookup
- ArrayList performed well in iteration
- LinkedList was slower in lookup
- TreeSet had overhead due to sorting

## Conclusion
For a "recently viewed products" feature, ArrayList is the best choice because it preserves order and allows fast iteration.