package service;

import constant.ErrorConstant;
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
            return Integer.parseInt(input);
        }
    }
}
