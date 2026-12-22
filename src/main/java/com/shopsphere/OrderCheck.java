package com.shopsphere;

public class OrderCheck {
    public static void main(String[] args) {
        String itemName = "Dosa";
        int stockCount = 5;
        int orderQty = 8;
        double pricePerItem = 40.0;
        boolean shopOpen = false;

        if (!shopOpen) {
            System.out.println("Kadai moodiyirukku. Naalai vaanga!");
        } else if (orderQty <= stockCount) {
            double totalBill = orderQty * pricePerItem;
            int remainingStock = stockCount - orderQty;
            System.out.println("Order OK: " + orderQty + " " + itemName);
            System.out.println("Total Bill: Rs. " + totalBill);
            System.out.println("Remaining Stock: " + remainingStock);
        } else {
            System.out.println("Stock pathala! Available: " + stockCount);
        }
    }
}


// --------------------------------------------------------------------------------
// - String itemName = "Dosa";
//   -> "Dosa" என்ற பேரை itemName டப்பால வை.
// - int stockCount = 5;
//   -> கடையில இருக்குற 5 தோசையை stockCount டப்பால வை.
// - int orderQty = 3;
//   -> கஸ்டமர் கேட்ட 3 தோசையை orderQty டப்பால வை.
// - double pricePerItem = 40.0;
//   -> ஒரு தோசை விலை 40.0 ரூபாயை pricePerItem டப்பால வை.
// - boolean shopOpen = true;
//   -> கடை திறந்திருக்கா? ஆமா (true).
// - if (!shopOpen)
//   -> கடை மூடியிருந்தா (! = இல்லை), "Kadai moodiyirukku"னு சொல்லு.
// - else if (orderQty <= stockCount)
//   -> கடை திறந்திருக்கு; கஸ்டமர் கேட்டது (3) இருக்குறதை விட (5) குறைவா/சமமா இருந்தா:
//      * totalBill = 3 * 40.0 = 120.0
//      * remainingStock = 5 - 3 = 2
//      * மூணு வரியையும் screen-ல காட்டு.
// - else
//   -> மேல ரெண்டும் இல்லாட்டி (உதாரணம்: 8 தோசை கேட்டா), "Stock pathala!"னு சொல்லு.
