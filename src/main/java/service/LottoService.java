package service;

import camp.nextstep.edu.missionutils.Randoms;
import constant.ErrorConstant;
import constant.MessageConstant;
import constant.NumberConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lotto.Lotto;
import validation.NumberValidation;
import validation.PurchaseValidation;

public class LottoService {

    private final ConsoleService consoleService = new ConsoleService();
    private final PurchaseValidation purchaseValidation = new PurchaseValidation();
    private final NumberValidation numberValidation = new NumberValidation();

    public Integer getPurchaseAmount() {
        consoleService.requestPurchaseAmount();
        while (true) {
            String input = consoleService.readLine();
            if (!purchaseValidation.isPositiveInteger(input)) {
                consoleService.printError(ErrorConstant.INVALID_PURCHASE_AMOUNT);
                continue;
            }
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
        List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(
                NumberConstant.LOTTO_NUMBER_MIN,
                NumberConstant.LOTTO_NUMBER_MAX,
                NumberConstant.LOTTO_NUMBER_LENGTH
        ));
        Collections.sort(numbers);
        return new Lotto(numbers);
    }

    public List<Integer> getAnswerNumbers() {
        consoleService.requestAnswerNumbers();
        while (true) {
            List<String> input = List.of(consoleService.readLine().split(MessageConstant.COMMA));
            if (!numberValidation.checkAnswerNumber(input)) {
                consoleService.printError(ErrorConstant.INVALID_ANSWER_NUMBER);
                continue;
            }
            return input.stream().map(Integer::parseInt).collect(Collectors.toList());
        }
    }

    public int getBonusNumber(List<Integer> answerNumbers) {
        consoleService.requestBonusNumber();
        while (true) {
            String input = consoleService.readLine();
            if (!numberValidation.checkBonusNumber(input, answerNumbers)) {
                consoleService.printError(ErrorConstant.INVALID_BONUS_NUMBER);
                continue;
            }
            return Integer.parseInt(input);
        }
    }

    public List<Integer> getLottoResult(List<Lotto> myLottos, List<Integer> answerNumber, int bonusNumber) {
        int[] results = new int[NumberConstant.LOTTO_NUMBER_LENGTH + 2];
        for (Lotto lotto : myLottos) {
            results[getResult(lotto, answerNumber, bonusNumber)]++;
        }
        return Arrays.stream(results).boxed().collect(Collectors.toList());
    }

    public float getYield(List<Integer> results, int seedMoney) {
        float income = (float) getIncome(results);
        return Math.round(income / seedMoney * 1000) / 10.0F;
    }

    private Integer getIncome(List<Integer> results) {
        int income = 0;
        HashMap<Integer, Integer> rankReward = NumberConstant.RANK_REWARD;
        for (int i = 3; i < results.size(); i++) {
            income += results.get(i) * rankReward.get(i);
        }
        return income;
    }

    private int getResult(Lotto lotto, List<Integer> answerNumber, int bonusNumber) {
        int count = 0;
        for (Integer number : answerNumber) {
            if (lotto.getNumbers().contains(number)) {
                count++;
            }
        }
        if (count == answerNumber.size()) {
            count++;
        }
        if (lotto.getNumbers().contains(bonusNumber)) {
            count++;
        }
        return count;
    }

    public void showResult(List<Integer> rankCounts, float yield) {
        consoleService.printLottoStatisticHeader();
        consoleService.printLottpStatistic(rankCounts);
        consoleService.printTotalYield(yield);
    }
}
