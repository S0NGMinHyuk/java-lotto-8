package service;

import camp.nextstep.edu.missionutils.Console;
import constant.ErrorConstant;
import constant.MessageConstant;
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
        System.out.println(ErrorConstant.HEADER + message + ErrorConstant.FOOTER);
    }

    public void printLottos(Set<Lotto> lottos) {
        System.out.println(lottos.size() + MessageConstant.BUY_LOG);
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
        System.out.println();
    }

    public void printBlank() {
        System.out.println();
    }

    public void requestAnswerNumbers() {
        System.out.println(MessageConstant.REQUEST_ANSWER_NUMBER);
    }

    public void requestBonusNumber() {
        System.out.println(MessageConstant.REQUEST_BONUS_NUMBER);
    }
}
