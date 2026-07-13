public class Main {
    public static void main(String[] args) {
        System.out.println("Ti gia mac dinh: " + CurrencyConverter.getRate());

        int vndAmount = 500000;
        double usdAmount = CurrencyConverter.toUSD(vndAmount);
        System.out.println(vndAmount + " VND = " + CurrencyConverter.formatUSD(usdAmount));

        CurrencyConverter.setRate(25500.5);
        System.out.println("Ti gia sau khi cap nhat: " + CurrencyConverter.getRate());

        usdAmount = CurrencyConverter.toUSD(vndAmount);
        System.out.println(vndAmount + " VND = " + CurrencyConverter.formatUSD(usdAmount));
    }
}