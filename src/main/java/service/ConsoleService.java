package service;

import camp.nextstep.edu.missionutils.Console;
import constant.ErrorConstant;
import constant.MessageConstant;

public class ConsoleService {
    public void printPurchaseAmount() {
        System.out.println(MessageConstant.REQUEST_PURCHASE_AMOUNT);
    }

    public String readLine() {
        return Console.readLine();
    }

    public void printError(String message) {
        System.out.println(ErrorConstant.HEADER + message);
    }
}
