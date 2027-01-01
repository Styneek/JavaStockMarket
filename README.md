# Stock Market Simulator

A Java library that models an investment portfolio: buying assets, selling them by the FIFO method, queuing orders and saving the portfolio to a file.

**Stack:** Java 17, Maven, JUnit 5

## Features

- Three asset types with their own costs: shares (handling fee), commodities (storage cost) and currencies (spread)
- FIFO sales: the oldest purchase lots are sold first, and profit or loss is calculated per lot
- Order queue that puts the highest limit price first
- Save and load from a text file, with a check that lot quantities match the declared total
- Dedicated exceptions for insufficient funds and damaged files

## Versions

The project was built in three stages, each in its own folder:

1. `ProjektGielda`: portfolio with shares
2. `ProjektGielda2`: asset hierarchy and polymorphism
3. `ProjektGielda3`: FIFO lots, orders and file storage (**start here**)

## Run the tests

```bash
git clone https://github.com/Styneek/JavaStockMarket.git
cd JavaStockMarket/ProjektGielda3
mvn test
```

The project has no user interface; the unit tests show how it is used.

All 37 tests pass in the current version:

<img src="docs/tests.png" alt="JUnit results: 37 tests passed" width="480">
