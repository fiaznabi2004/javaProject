bank/
├── config.properties
├── README.md
├── data/                          # created at runtime
│   ├── customers.csv
│   ├── accounts.csv
│   ├── transactions.csv
│   └── bank.log
├── src/
│   └── bank/
│       ├── Main.java
│       ├── model/
│       │   ├── Account.java               # sealed interface
│       │   ├── SavingsAccount.java
│       │   ├── CurrentAccount.java
│       │   ├── Customer.java              # record
│       │   ├── Transaction.java           # record
│       │   ├── TransactionType.java       # enum
│       │   └── Role.java                  # enum: CUSTOMER, ADMIN
│       ├── exception/
│       │   ├── BankException.java         # base class
│       │   ├── InsufficientFundsException.java
│       │   ├── InvalidAmountException.java
│       │   ├── AccountNotFoundException.java
│       │   ├── AccountFrozenException.java
│       │   └── AuthenticationException.java
│       ├── store/
│       │   ├── AccountRepository.java     # interface
│       │   ├── InMemoryAccountRepository.java   # Week 2
│       │   ├── FileAccountRepository.java       # Week 4
│       │   ├── CustomerRepository.java
│       │   └── TransactionRepository.java
│       ├── service/
│       │   ├── AccountService.java
│       │   ├── TransferService.java       # Week 5: locking + atomic transfer
│       │   ├── AuthService.java           # Week 6
│       │   └── PasswordHasher.java        # PBKDF2
│       ├── ui/
│       │   ├── ConsoleUI.java
│       │   ├── Menu.java                  # text blocks
│       │   └── InputReader.java           # validated Scanner wrapper
│       └── util/
│           ├── Config.java                # loads config.properties
│           └── AtomicFileWriter.java      # tmp file + ATOMIC_MOVE
├── test/
│   └── bank/
│       ├── TestRunner.java                # reflection-based runner
│       ├── Test.java                      # your own @Test annotation
│       ├── AccountTests.java
│       ├── AccountServiceTests.java
│       ├── TransferTests.java             # failure injection + 1000 threads
│       ├── AuthTests.java
│       └── PersistenceIntegrationTests.java   # uses temp dir
└── out/                           # compiled classes (gitignored)





CSV
CSV stands for Comma-Separated Values. It’s a plain text file where each line is one record, and the values on that line are separated by commas. You can open it in Notepad, a code editor, or Excel.


id,name
C-1,Fiaz
C-2,Rahim
C-3,Karim


id,type,customerId,balance
S-1,SAVINGS,C-1,1000.00
A-2,CURRENT,C-1,-250.00
S-3,SAVINGS,C-2,500.00