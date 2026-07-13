public class CurrencyConverter {
    private static double exchangeRate = 25000.0;

    public static void setRate(double r) {
        if (r > 0) {
            exchangeRate = r;
        } else {
            System.out.println("Ti gia phai lon hon 0");
        }
    }

    public static double getRate() {
        return exchangeRate;
    }

    public static double toUSD(int vnd) {
        if (vnd < 0) {
            System.out.println("So tien VND khong hop le");
            return 0.0;
        }
        return (double) vnd / exchangeRate;
    }

    public static String formatUSD(double usd) {
        return String.format("%,.2f USD", usd);
    }


}