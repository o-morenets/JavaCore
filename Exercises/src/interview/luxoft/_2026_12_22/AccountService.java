package interview.luxoft._2026_12_22;

/*
 * Context: This is a typical Spring service that applies
 * a monthly maintenance fee to customer accounts
 * applyFee(...) and allows searching accounts by client
 * name getAll(...).
 *
 * - AccountRepository extends Spring Data JpaRepository
 * - AccountEventQueue is an external messaging queue
 * that sends notifications to users
 *
 * Your Task: Refactor the code below to fix any issues
 * you find before release. Please modify the code
 * directly so we can review and evaluate your final
 * version.
 *
 * - Focus on: Business logic bugs, system
 * design/performance, and code style/best practices.
 *
 * - Ignore: Strict compilation, missing imports, or
 * exact library syntax.
 *
 * Feel free to assume standard Spring/Java methods
 * exist or leave brief comments if you change
 * surrounding interfaces.
 */
/*
@Slf4j
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private AccountEventQueue AccountEventQueue;

    // apply fee for accounts
    public void applyFee(List<AccountDto> accountDtos) {
        for (AccountDto accountDto : accountDtos) {
            applyFee(accountDto.getId());
        }
    }

    // apply fee for account
    private void applyFee(UUID accountId) {
        Account account = accountRepository
                .findAll()
                .stream()
                .filter(a -> a.getId().equals(accountId))
                .findFirst()
                .orElse(null);

        double balance = account.getBalance();
        account.setBalance(balance - 2.0);

        AccountEventQueue.push(new AccountFeeEvent(account.getId(), 2.0));

        if (balance < 2.0) {
            throw new InsufficientFundsException(
                    "Account has insufficient balance to pay fee."
            );
        }

        accountRepository.save(account);
    }

    // get accounts by part of client name
    public List<Account> getAll(String query) {
        return accountRepository
                .findAll()
                .stream()
                .filter(a -> a.getClient().getName().contains(query))
                .toList();
    }
}
*/
