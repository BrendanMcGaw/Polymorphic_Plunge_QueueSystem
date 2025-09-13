# Assignment 1 for Data Structures @ University of Newcastle (2025)

## Application Purpose:
The task was to create a simulated queue system for the rides at a theme park.
This meant implementing 2 Guest types (Standard and FastPass) with an additional type for FastPass to have a Gold status giving them full priority.

The queue system needed to be able to prioritise GoldFastPass --> FastPass --> Standard in the order of processing who would get to ride first.

## Technical Side:
To accomplish this task we were required to create a custom Doubly LinkedList with conrete methods from a provided ListADT (Abstract Data Type) as well as a LinkedQueue and LinkedDeque both having been provided a QueueADT and DequeADT that required concrete methods also.
> So we were unable to use the collections from the Java standard library.

Which after building my LinkedList class was able to use my methods from the LinkedList to complete the LinkedQueue and LinkedDeque.

The LinkedQueue would be in charge of managing the standard guest.

The LinkedDeque would be in charge of managing the fast pass guests.


We built our Iterator class in the LinkedList class which was extended in our ADTs for traversal of our lists.

## Program in Action:

<img width="553" height="803" alt="image" src="https://github.com/user-attachments/assets/a2676851-23bc-4397-810c-24f2b6295fbd" />

