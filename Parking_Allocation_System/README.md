# ParkEngine - Parking Lot Allocation System

A console-based, multi-floor parking lot system written in **Core Java**. It is built to show how common **OOP principles** and **design patterns** fit together in a small, realistic low-level design (LLD) project.

## Features

- Park bikes, cars and trucks across multiple floors
- Automatic spot allocation based on vehicle type
- Ticket generation with a unique ticket number and entry time
- Exit flow with duration calculation, billing and payment
- Multiple payment methods: Cash, UPI, Card
- Live display board per floor showing available spots
- Search a vehicle by its number
- Duplicate parking prevention (the same vehicle cannot be parked twice)
- Menu-driven console interface

## Design Patterns Used

| Pattern | Where it is used | Purpose |
|---|---|---|
| **Singleton** | `ParkingLot` | One central controller for the whole system |
| **Factory** | `VehicleFactory` | Centralised creation of `Bike`, `Car`, `Truck` objects |
| **Strategy** | `ParkingStrategy`, `PricingStrategy`, `PaymentStrategy` | Swap spot-selection, pricing and payment logic without changing core code |
| **Observer** | `ParkingFloor` (subject), `ParkingDisplayBoard` (observer) | Display boards update automatically when availability changes |

## OOP Concepts Demonstrated

- **Abstraction**: abstract `Vehicle` and `ParkingSpot` classes
- **Inheritance**: `Bike`/`Car`/`Truck` extend `Vehicle`; `BikeSpot`/`CarSpot`/`TruckSpot` extend `ParkingSpot`
- **Polymorphism**: `display()` and `canFitVehicle()` are overridden per subclass
- **Encapsulation**: private fields with getters
- **Composition**: `ParkingLot` has `ParkingFloor`s, which have `ParkingSpot`s

## Class Overview

```
ParkingLot (Singleton)
 ├── ParkingFloor (Subject)
 │    ├── ParkingSpot (abstract) -> BikeSpot | CarSpot | TruckSpot
 │    └── ParkingObserver -> ParkingDisplayBoard
 ├── ParkingStrategy -> FirstAvailableParkingStrategy
 ├── PricingStrategy -> NormalPricingStrategy | WeekEndPricingStrategy
 ├── ParkingTicket
 ├── EntryGate
 └── ExitGate  (uses PaymentStrategy -> UPIpayments | Cardpayments | Cashpayments)

Vehicle (abstract) -> Bike | Car | Truck      created via VehicleFactory
Enums: VehicleType, SpotType, TicketStatus
```

## Parking Flow

1. Check the vehicle is not already parked
2. Find an available spot using the parking strategy
3. Identify the floor that owns the spot
4. Occupy the spot (display board is notified)
5. Generate a ticket at the entry gate
6. Store the ticket in the active ticket maps

## Exit Flow

1. Find the active ticket by ticket number
2. Close the ticket and calculate parking hours (rounded up)
3. Calculate charges using the pricing strategy
4. Take payment using the chosen payment strategy
5. Release the spot (display board is notified)
6. Remove the ticket records

## Pricing (per hour)

| Vehicle | Normal | Weekend |
|---|---|---|
| Bike | Rs 20 | Rs 40 |
| Car | Rs 50 | Rs 100 |
| Truck | Rs 100 | Rs 200 |

Parking time is rounded up to the next full hour, with a minimum of 1 hour. The default is `NormalPricingStrategy`; use `setPricingStrategy()` to switch.

## Default Setup

- 2 floors, each with 2 bike spots, 2 car spots and 2 truck spots
- 1 entry gate and 1 exit gate

## Getting Started

### Prerequisites

- JDK 17 or later


### Sample Menu

```
===================ParkEngine===================
1.Park Vehicle
2.Exit Vehicle
3.Search Vehicle
4.Display Parking Lot
5.Exit
Enter Your Choice:
```

## Extending the Project

- **New parking strategy**: implement `ParkingStrategy` (e.g. `NearestAvailableParkingStrategy`)
- **New pricing rule**: implement `PricingStrategy` (e.g. peak-hour or monthly pass)
- **New payment method**: implement `PaymentStrategy`
- **New observer**: implement `ParkingObserver` (e.g. a website or mobile notification)
- **New vehicle type**: add to the enums, create the `Vehicle` and `ParkingSpot` subclasses, and update the factory

## Future Improvements

- Persist data with a database (JDBC / Spring Boot + JPA)
- REST API layer using Spring Boot
- Multiple entry and exit gates with concurrency handling
- Automatic weekend pricing selection
- Unit tests with JUnit

## Author

**Atharva Kandhare**
