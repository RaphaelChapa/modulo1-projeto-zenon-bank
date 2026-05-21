package br.com.zenon.fraud;

import br.com.zenon.fraud.domain.Statistics;
import br.com.zenon.fraud.service.*;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class ReportMain {
    static void main(String[] args) {

        IO.println("Args: " + args.length);
        IO.println("Args: " + (args.length > 0 ? args[0] : ""));

        String strLocale = args.length > 0 ? args[0] : "pt";

        var locale = Locale.of(strLocale);
        var intFormatter = NumberFormat.getIntegerInstance(locale);
        var curFormatter = DecimalFormat.getCurrencyInstance(locale);
        curFormatter.setCurrency(java.util.Currency.getInstance("USD"));

        ResourceBundle.getBundle("report", locale);
        var resourceBundle = ResourceBundle.getBundle("report", locale);

        String msgTotalTransactions = resourceBundle.getString("label.total.linhas");
        String msgTotalFrauds = resourceBundle.getString("label.total.fraudes");
        String msgTotalTransactional = resourceBundle.getString("label.total.transacionado");

        var transactionReport = new TransactionReport();
        Statistics statistics = transactionReport.generateReport("data/PS_20174392719_1491204439457_log.csv");

        String fmtTotalTransactions = intFormatter.format(statistics.totalTransaction());
        String fmtTotalFrauds = intFormatter.format(statistics.totalFrauds());
        String fmtTotalAmounts = curFormatter.format(statistics.totalAmount());

        IO.println("""
                    %s: %s
                    %s: %s
                    %s: %s
                    """.formatted(
                            msgTotalTransactions, fmtTotalTransactions,
                            msgTotalFrauds, fmtTotalFrauds,
                            msgTotalTransactional, fmtTotalAmounts));

    }
}
