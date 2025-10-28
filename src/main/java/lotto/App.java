package lotto;

import service.LottoService;

public class App {

    private final LottoService lottoService;

    public App() {
        this.lottoService = new LottoService();
    }

    public void run() {
        int purchaseAmount = lottoService.getPurchaseAmount();
    }
}
