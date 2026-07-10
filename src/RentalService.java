import java.util.Scanner;

public class RentalService {

    public void rent(
            Scanner sc,
            int visitorIndex,
            Vistor v,
            DVD[] d,
            BookKind book,
            DvdPrice price,
            AiManager ai
          //Aiが全部書いてくれた(引数)
    ) {
        int count = book.print();

        v.v1(visitorIndex);
        int borrowCount = sc.nextInt();

        d[visitorIndex] = new DVD();
        String[] grade = d[visitorIndex].DvdValue(borrowCount);

        int j = 0;
        while (j < borrowCount) {
            v.v2(count);

            int row = sc.nextInt() - 1;
            int col = sc.nextInt() - 1;

            book.see(row, col, borrowCount);
            j++;
        }

        int sales = price.showPrice(grade);
        ai.sell(sales);
        AiManager.sales = price.sum;
    }
}