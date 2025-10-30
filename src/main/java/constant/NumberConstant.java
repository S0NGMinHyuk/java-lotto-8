package constant;

import java.util.HashMap;

public class NumberConstant {
    public static final int LOTTO_PRICE = 1000;
    public static final int LOTTO_NUMBER_MIN = 1;
    public static final int LOTTO_NUMBER_MAX = 45;
    public static final int LOTTO_NUMBER_LENGTH = 6;
    public static final HashMap<Integer, Integer> RANK_REWARD = new HashMap<>() {{
        put(3, 5000);
        put(4, 50000);
        put(5, 1500000);
        put(6, 30000000);
        put(7, 2000000000);
    }};
}
