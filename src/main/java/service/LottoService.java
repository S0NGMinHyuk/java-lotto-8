package service;

import camp.nextstep.edu.missionutils.Randoms;
import constant.ErrorConstant;
import constant.NumberConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.Lotto;
import validation.PurchaseValidation;

public class LottoService {

    private final ConsoleService consoleService = new ConsoleService();
    private final PurchaseValidation purchaseValidation = new PurchaseValidation();

    public Integer getPurchaseAmount() {
        consoleService.printPurchaseAmount();
        while (true) {
            String input = consoleService.readLine();
            if (!purchaseValidation.isPositiveInteger(input)) {
                consoleService.printError(ErrorConstant.INVALID_PURCHASE_AMOUNT);
                continue;
            }
            consoleService.printBlank();
            return Integer.parseInt(input);
        }
    }

    public List<Lotto> createLottos(int purchaseAmount) {
        int amount = purchaseAmount / NumberConstant.LOTTO_PRICE;
        Set<Lotto> lottos = new HashSet<>();    // 같은 로또를 방지하기 위해 Set 자료형 사용
        while (lottos.size() < amount) {
            lottos.add(createNewLotto());
        }
        consoleService.printLottos(lottos);
        return new ArrayList<>(lottos);
    }

    private Lotto createNewLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                NumberConstant.LOTTO_NUMBER_MIN,
                NumberConstant.LOTTO_NUMBER_MAX,
                NumberConstant.LOTTO_NUMBER_LENGTH
        );
        Collections.sort(numbers);
        return new Lotto(numbers);
    }
}
