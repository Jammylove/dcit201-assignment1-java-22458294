# Q1 Encapsulation: MoMoWallet

## How encapsulation is used
- All fields (ownerName, phoneNumber, pin, balance) are private, so outside code cannot change them directly.
- There is no setBalance or setPin method. Balance only changes through deposit, withdraw, and transfer, which validate the amount, PIN, and available funds first.
- The PIN is never returned by any getter, and toString masks the phone number.
- Invalid operations return false and leave the balance unchanged.

## How to run
Run WalletTest.java. It creates two wallets, tests deposit, withdraw, and transfer, then tests invalid operations and changePin.