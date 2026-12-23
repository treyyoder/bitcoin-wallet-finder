Disclaimer
---------------------------
This isn't intended to be used, but rather a thought experiment.

Problem
---------------------------
Running 24/7 at ~2 wallet tests per second (about the most I can do before getting a 429 response code :( ), how long will it take to find a wallet with coin in it?

second = 2

minute = second * 60 = 120

hour = minute * 60 = 7200

day = hour * 24 = 172800

year = day * 365.25 = 63115200 = 6.3115 * 10^7

Assumptions
---------------------------
1. 28.4 million (2.84 * 10^7) Bitcoin addresses with a balance > 0 (as of January 2020 [source](https://research.glassnode.com/bitcoin_holders/)). A wallet can hold many addresses, so addresses are what count here.
1. All of them are the type this generates (P2PKH, the ones starting with 1).
1. No more addresses will be funded... ever. 

Results
---------------------------
While there are 2^256 possible private keys, there are only 2^160 == (1.4615 * 10^48) possible P2PKH addresses.

Probability of hitting a funded address: (2.84 * 10^7) / (1.4615 * 10^48) = 1 in 5.146 * 10^40

Average time to find one: (5.146 * 10^40) / (6.3115 * 10^7) = ~(8.2 * 10^32) = ~820000000000000000000000000000000 years

That's the average, not a guarantee. You'd have a 50% chance after ln(2) times that, or ~(5.7 * 10^32) years.

So if the universe is ~ [13.8 billion years old](https://en.wikipedia.org/wiki/Age_of_the_universe), how many universe lifetimes would it take to find a wallet?
(8.2 * 10^32) / (13.8 * 10^9) = ~(5.9 * 10^22) = ~59000000000000000000000 universe lifetimes.

All of these are approximations, do your own math.

tl;dr
You'll never find a wallet with coin in it.

Running it
---------------------------
Needs Java 25, or just Docker:

```
./gradlew run
```

```
docker build -t bitcoin-wallet-finder .
docker run --rm bitcoin-wallet-finder
```

Credits to [https://blockchain.info](https://blockchain.info/), Google for the Base58 encoder, and https://en.wikipedia.org/wiki/RIPEMD
