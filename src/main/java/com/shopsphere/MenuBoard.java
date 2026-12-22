package com.shopsphere;

public class MenuBoard {
    public static void main(String[] args) {
        // arrays (ஒரே மாதிரி டப்பாக்களை வரிசையா அடுக்குறது)
        String[] menuItems = {"Dosa", "Idli", "Poori", "Tea"};
        int[] stockCounts = {5, 12, 0, 20};
        double[] prices = {40.0, 15.0, 35.0, 12.0};

        System.out.println("=== ShopSphere Menu Board ===");

        // loops (வரிசைல இருக்குற ஒவ்வொரு பொருளையும் ஒண்ணொண்ணா செக் பண்றது)
        for (int i = 0; i < menuItems.length; i++) {
            String status = (stockCounts[i] > 0) ? "Available" : "Sold Out";
            System.out.println((i + 1) + ". " + menuItems[i]
                    + " - Rs. " + prices[i]
                    + " | Stock: " + stockCounts[i]
                    + " (" + status + ")");
        }
    }
}

// --------------------------------------------------------------------------------
// படி 3: வரி வரியா புரிஞ்சுக்கோ (25 நிமிடம்)
// --------------------------------------------------------------------------------
// - String[] menuItems = {"Dosa", "Idli", "Poori", "Tea"};
//   -> 4 பொருள் பேரை வரிசையா அடுக்குற பெட்டி (index 0=Dosa, 1=Idli, 2=Poori, 3=Tea).
// - int[] stockCounts = {5, 12, 0, 20};
//   -> ஒவ்வொரு பொருளுக்கும் இருக்குற ஸ்டாக் எண்ணிக்கை (Poori = 0, அதனால Sold Out).
// - double[] prices = {40.0, 15.0, 35.0, 12.0};
//   -> ஒவ்வொரு பொருளுக்கும் விலை.
// - for (int i = 0; i < menuItems.length; i++)
//   -> i = 0-ல தொடங்கி, menuItems.length (4)-க்கு கீழ இருக்குற வரை (0,1,2,3)
//      ஒவ்வொரு தடவையும் i-ஐ 1 கூட்டிக்கிட்டு (i++) உள்ளே இருக்குற வேலையை செய்.
// - String status = (stockCounts[i] > 0) ? "Available" : "Sold Out";
//   -> சுருக்கமான if-else: stock 0-க்கு மேல இருந்தா "Available", இல்லாட்டி "Sold Out".
// - (i + 1)
//   -> கஸ்டமருக்கு 0-னு சொல்லாம 1, 2, 3, 4-னு காட்டுறது.
