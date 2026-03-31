# Parking Lot System - Class Diagrams

## System Overview
This is a low-level design implementation of a Parking Lot Management System that handles vehicle parking, ticket generation, and fee calculation.

---

## Class Diagram

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        ParkingLotSystem                                     │
├─────────────────────────────────────────────────────────────────────────────┤
│ - parkingFloors: List<ParkingFloor>                                         │
│ - parkingStratagy: ParkingStratagy                                          │
│ - feeStratagy: FeeStratagy                                                  │
│ - parkingLotSystem: ParkingLotSystem                                        │
│ - activeTickets: List<ParkingTicket>                                        │
├─────────────────────────────────────────────────────────────────────────────┤
│ + addFloor(ParkingFloor): void                                              │
│ + parkVehicle(Vehicle): ParkingTicket                                       │
│ + unparkVehicle(String): Double                                             │
└─────────────────────────────────────────────────────────────────────────────┘
         │
         │ uses
         ├──────────────────────────┬─────────────────────────────┐
         │                          │                             │
         ▼                          ▼                             ▼
    ┌──────────────┐      ┌──────────────────┐      ┌──────────────────┐
    │ ParkingFloor │      │ ParkingStratagy  │      │  FeeStratagy     │
    ├──────────────┤      │   <<interface>>  │      │  <<interface>>   │
    │ - parkingSpots│      ├──────────────────┤      ├──────────────────┤
    │ - floorNumber│      │+ findSpot(...)   │      │+ calculateParkingFee│
    ├──────────────┤      │  : Optional      │      │  (ParkingTicket) │
    │+ displayAvail│      └──────────────────┘      │  : double        │
    │  ableSpots() │               ▲                 └──────────────────┘
    │+ findAvailable│              │                          ▲
    │  Spot()      │              │ implements              │ implements
    └──────────────┘              │                          │
         │                        │                          │
         │ contains               └──┐             ┌─────────┘
         │            ┌─────────────┐│             │
         ▼            │             ││             │
    ┌──────────────┐  │   ┌─────────────────────┐  │
    │ ParkingSpot  │  │   │ NearestFirstStratagy│  │
    ├──────────────┤  │   ├─────────────────────┤  │
    │ - spotSize   │  │   │+ findSpot(...)      │  │
    │ - spotId     │  │   │  : Optional         │  │
    │ - parkedVehicle││   └─────────────────────┘  │
    │ - isOccupied │  │                            │
    ├──────────────┤  │    ┌──────────────────────┐
    │+ canFitVehicle││    │VehicleBasedFeeStratagy
    │+ parkVehicle()││    ├──────────────────────┤
    │+ unparkVehicle│└───→│ - HOURLY_RATE        │
    │+ isAvailable()│     │+ calculateParkingFee()
    └──────────────┘      └──────────────────────┘
         │
         │ contains
         ▼
    ┌──────────────────┐
    │   ParkingTicket  │
    ├──────────────────┤
    │ - vehicle        │
    │ - spotId         │
    │ - ticketId       │
    │ - entryTime      │
    │ - existTime      │
    └──────────────────┘
         │
         │ references
         ▼
    ┌──────────────┐
    │  Vehicle     │
    │ <<abstract>> │
    ├──────────────┤
    │ - size       │
    │ - licenseNo. │
    └──────────────┘
         ▲
         │ extends
         ├────┬─────────┬─────────┐
         │    │         │         │
         ▼    ▼         ▼         ▼
       ┌──┐ ┌──┐     ┌──┐     ┌──────┐
       │Car│ │Bike│   │Truck│ │VehicleSize│
       └──┘ └──┘     └──┘    │<<enum>>   │
                            ├───────────┤
                            │SMALL      │
                            │MEDIUM     │
                            │LARGE      │
                            └───────────┘
```

---

## Entity Relationship Diagram

```
                    ParkingLotSystem
                          │
                ┌─────────┼─────────┐
                │         │         │
            manages    manages   manages
                │         │         │
         ┌──────▼──┐  ┌───▼────────┐  ┌────▼──────┐
         │ParkingFloor│  │Strategies     │Tickets     │
         └──────────┘  └────────────┘  └────────────┘
                │            │
            contains      implements
                │            │
                ▼            ▼
          ParkingSpot    ┌────────────────┐
                │        │Parking/Fee     │
            contains      │Strategy        │
                │        └────────────────┘
                ▼
            ParkingTicket
                │
            references
                │
                ▼
            Vehicle
                │
        ┌───────┼───────┐
        │       │       │
        ▼       ▼       ▼
       Car    Bike    Truck
```

---

## Component Interaction Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                     PARKING LOT SYSTEM                      │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌──────────────────┐                                      │
│  │  Vehicle Entry   │                                      │
│  └────────┬─────────┘                                      │
│           │                                                │
│           │ parkVehicle(vehicle)                           │
│           ▼                                                │
│  ┌────────────────────────┐                               │
│  │ ParkingLotSystem       │                               │
│  │ + Searches for spot    │                               │
│  │   using Strategy       │                               │
│  └────────┬───────────────┘                               │
│           │                                                │
│           ├─────────────┬──────────────────┐              │
│           │             │                  │              │
│      uses ParkingStratagy                  │ uses FeeStratagy
│           │             │                  │              │
│           │             │                  │              │
│           ▼             ▼                  ▼              │
│  ┌──────────────┐ ┌──────────────┐ ┌──────────────────┐ │
│  │NearestFirst  │ │(Other        │ │VehicleBasedFee   │ │
│  │Stratagy      │ │Strategies)   │ │Stratagy          │ │
│  └──────────────┘ └──────────────┘ └──────────────────┘ │
│           │                          │                   │
│           │ finds                    │ calculates        │
│           ▼                          ▼                   │
│  ┌──────────────────────────────────────────┐            │
│  │ ParkingFloor                             │            │
│  │ ┌────────────────────────────────────┐  │            │
│  │ │ ParkingSpot 1: [vehicle parked]   │  │            │
│  │ │ ParkingSpot 2: [empty]            │  │            │
│  │ │ ParkingSpot 3: [vehicle parked]   │  │            │
│  │ │ ...                               │  │            │
│  │ └────────────────────────────────────┘  │            │
│  └──────────────────────────────────────────┘            │
│                                                           │
│  ┌──────────────────────────────────────────┐            │
│  │ ParkingTicket                            │            │
│  │ + Vehicle reference                      │            │
│  │ + Entry/Exit time                        │            │
│  │ + Fee amount                             │            │
│  └──────────────────────────────────────────┘            │
│           ▲                                               │
│           │                                               │
│           │ unparkVehicle(licenseNumber)                  │
│           │ returns fee                                   │
│  ┌────────┴─────────┐                                    │
│  │  Vehicle Exit    │                                    │
│  └──────────────────┘                                    │
└─────────────────────────────────────────────────────────┘
```

---

## Class Hierarchy - Vehicle Types

```
            Vehicle (Abstract)
                 │
        ┌────────┼────────┐
        │        │        │
        ▼        ▼        ▼
       Car     Bike     Truck

VehicleSize (Enum):
    ├─ SMALL
    ├─ MEDIUM
    └─ LARGE
```

---

## Strategy Pattern Implementation

### Parking Strategy
```
         ParkingStratagy (Interface)
              ▲
              │ implements
              │
    ┌─────────┴────────┐
    │                  │
    ▼                  ▼
NearestFirstStratagy  [Other Strategies]
    - Finds closest    - Future implementations
      available spot
```

### Fee Strategy
```
         FeeStratagy (Interface)
              ▲
              │ implements
              │
    ┌─────────┴────────┐
    │                  │
    ▼                  ▼
VehicleBasedFeeStratagy  [Other Strategies]
 - Calculates fee based   - Future implementations
   on vehicle size and
   parking duration
```

---

## Data Flow

### Parking Vehicle Flow
```
User with Vehicle
        │
        ▼
parkVehicle(vehicle)
        │
        ├─→ parkingStratagy.findSpot(parkingFloors, vehicle)
        │        │
        │        └─→ NearestFirstStratagy evaluates spots
        │            └─→ returns Optional<ParkingSpot>
        │
        ├─→ parkingSpot.parkVehicle(vehicle)
        │
        ├─→ Create ParkingTicket
        │        - Set entryTime
        │        - Reference vehicle & spot
        │
        └─→ Return ParkingTicket to User
```

### Unparking Vehicle Flow
```
User with ParkingTicket
        │
        ▼
unparkVehicle(licenseNumber)
        │
        ├─→ Find vehicle & spot
        │
        ├─→ Set exitTime on ParkingTicket
        │
        ├─→ parkingSpot.unparkVehicle(vehicle)
        │
        ├─→ feeStratagy.calculateParkingFee(parkingTicket)
        │        │
        │        └─→ VehicleBasedFeeStratagy calculates
        │            based on vehicle size & duration
        │
        └─→ Return Double (parking fee)
```

---

## Key Design Patterns Used

| Pattern | Where Used | Purpose |
|---------|-----------|---------|
| **Strategy Pattern** | ParkingStratagy, FeeStratagy | Encapsulates different parking/fee algorithms |
| **Facade Pattern** | ParkingLotSystem | Single interface for complex subsystem |
| **Abstract Factory** | Vehicle hierarchy | Create different vehicle types |
| **Composition** | ParkingFloor → ParkingSpot | Build complex structures |

---

## Summary

- **ParkingLotSystem**: Main entry point managing floors, strategies, and tickets
- **ParkingFloor**: Collection of parking spots on each floor
- **ParkingSpot**: Individual parking space with size constraints
- **Vehicle**: Abstract base for Car, Bike, and Truck
- **ParkingTicket**: Represents a parking session with entry/exit times
- **Strategies**: Flexible algorithms for finding spots and calculating fees

