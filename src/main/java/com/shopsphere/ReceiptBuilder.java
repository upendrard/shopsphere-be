package com.shopsphere;

public class ReceiptBuilder {
    public static void main(String[] args) {
        String requestedItem = " dosa ";
        String cleanItem = requestedItem.trim();

        // .equalsIgnoreCase() -> பெரிய/சின்ன எழுத்து வித்தியாசம் இல்லாம ஒப்பிடுறது
        boolean isDosa = "Dosa".equalsIgnoreCase(cleanItem);

        // StringBuilder -> பில் சீட்டுல வரிவரியா ஒட்டுற கம்-பாக்ஸ்
        StringBuilder receipt = new StringBuilder();
        receipt.append("=== ShopSphere Receipt ===\n");
        receipt.append("Requested: ").append(cleanItem).append("\n");
        receipt.append("Matches Dosa? ").append(isDosa).append("\n");
        receipt.append("Amount: Rs. 40.0\n");

        System.out.println(receipt.toString());
    }
} 



// - String requestedItem = " dosa ";
//   -> முன்னாடியும் பின்னாடியும் இடைவெளியோட (space) வந்த எழுத்துப் பட்டி.
// - requestedItem.trim()
//   -> ஓரத்துல இருக்குற தேவையில்லாத இடைவெளியை வெட்டி சுத்தம் பண்றது ("dosa").
// - "Dosa".equalsIgnoreCase(cleanItem)
//   -> "Dosa"வும் "dosa"வும் ஒரே பொருளா-னு பாக்குறது (null வந்தாலும் crash ஆகாது).
// - StringBuilder receipt = new StringBuilder();
//   -> புதுசா ஒரு கம்-பாக்ஸ்/பில் நோட்டு எடுக்குறது.
// - receipt.append(...)
//   -> அதே நோட்டுல புது வரியை ஒட்டுறது (புதுசா 10 நோட்டு வாங்க வேண்டியதில்லை).
// - receipt.toString()
//   -> ஒட்டின மொத்த பில் சீட்டையும் ஒரே எழுத்தா மாத்தி தர்றது.