package service;

import camp.nextstep.edu.missionutils.Console;
import constant.ErrorConstant;
import constant.MessageConstant;
import constant.NumberConstant;
import java.util.List;
import java.util.Set;
import lotto.Lotto;

public class ConsoleService {
    public void requestPurchaseAmount() {
        System.out.println(MessageConstant.REQUEST_PURCHASE_AMOUNT);
    }

    public String readLine() {
        return Console.readLine();
    }

    public void printError(String message) {
        System.out.println(ErrorConstant.HEADER + message);
    }

    public void printLottos(Set<Lotto> lottos) {
        System.out.println(lottos.size() + MessageConstant.BUY_LOG);
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void requestAnswerNumbers() {
        System.out.println(MessageConstant.REQUEST_ANSWER_NUMBER);
    }

    public void requestBonusNumber() {
        System.out.println(MessageConstant.REQUEST_BONUS_NUMBER);
    }

    public void printTotalYield(float yield) {
        System.out.print(MessageConstant.FORMAT_YIELD_RESULT_FRONT);
        System.out.printf(MessageConstant.FORMAT_YIELD_RESULT_MIDDLE, yield);
        System.out.println(MessageConstant.FORMAT_YIELD_RESULT_BACK);
    }

    public void printLottoStatisticHeader() {
        System.out.println(MessageConstant.LOTTO_STAT_HEADER);
    }

    public void printLottpStatistic(List<Integer> rankCounts) {
        for (int i = 3; i < rankCounts.size(); i++) {
            printRankAndCount(i, rankCounts.get(i));
        }
    }

    private void printRankAndCount(int i, Integer count) {
        Integer reward = NumberConstant.RANK_REWARD.get(i);
        if (i == 6) {
            System.out.println("5개 일치, 보너스 볼 일치 (" + String.format("%,d원", reward) + ") - " + count + "개");
            return;
        }
        if (i == 7) {
            i--;
        }
        System.out.println(i + "개 일치 (" + String.format("%,d원", reward) + ") - " + count + "개");
    }
}
