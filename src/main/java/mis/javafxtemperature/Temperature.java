package mis.javafxtemperature;

/**
 * 計算類別：負責溫度換算與體感判斷，不含任何畫面元件。
 */
public class Temperature {

    private double celsius;

    /** 設定攝氏溫度 */
    public void setCelsius(double c) {
        celsius = c;
    }

    /** 傳回華氏溫度：華氏 = 攝氏 × 9 ÷ 5 + 32 */
    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    /** 傳回體感：低於 15 度是「冷」，15～27 度是「舒適」，28 度以上是「熱」 */
    public String suggest() {
        if (celsius < 15) {
            return "冷";
        } else if (celsius < 28) {
            return "舒適";
        } else {
            return "熱";
        }
    }
}
