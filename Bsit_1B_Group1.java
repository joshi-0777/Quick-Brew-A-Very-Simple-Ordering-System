
package com.mycompany.Bsit_1B_Group1;
import java.util.Scanner;


public class Bsit_1B_Group1 {
public static void main(String[] args) {
  
        

        Scanner scanir = new Scanner(System.in);

        //menu
        String[] drinks = {"Iced Coffee", "Espresso", "Spanish Latte", "Cappuccino", "Matcha Latte", "Velvet Americano"};
        double[] prices = {50, 90, 99, 110, 100, 120};

        // PRICE SA SIZE
        double[] sizePrice = {0, 15, 30};

        // DRINK [6] UG SIZES [3]
        int[][] Sizes = new int[6][3]; // sizes ni bai

        /* MAO NI IYANG SULOD PERO 0 PANI TANAN EXAMPLE RANI
                    1                  2                  3
                SMALL (0)           MEDIUM (1)         LARGE (2)
    1  (0) | Iced coffee      | Iced coffee      | Iced coffee      |
    2  (1) | Espresso         | Espresso         | Espresso         |
    3  (2) | Spanish Latte    | Spanish Latte    | Spanish Latte    |
    4  (3) | Cappuccino       | Cappuccino       | Cappuccino       |
    5  (4) | Matcha Latte     | Matcha Latte     | Matcha Latte     |
    6  (5) | Velvet Americano | Velvet Americano | Velvet Americano |
         */
        // ADD ONS 
        String addOns[] = {"Whipped Cream", "Extra Shot", "Caramel", "Oat Milk", "Choco Syrup"};
        double[] addOnsPrice = {25, 40, 25, 25, 35};
        int pilaKaAddOn[] = new int[5]; //pila kabuok, kung pila iya na order

        int choice; // KUNG UNSA IYA PILION SA MAIN MENU
        int itemNo; // KUNG UNSA NA DRINK IYA PILION
        int qtyOfOrder; // PAG MAG ORDER = Pila kabuok iya i order. KUNG MAG REMOVE UG ITEM = pila kabuok iya i remove
        double total; //TOTAL SA TANAN BAYRUNON
        double pay; // BAYAD NIYA
        int addOnNo; // KUNG UNSA NA ADD ON IYA PILION
        int addOnQty; // KUNG PILA KA ADD ON {for input rani}
       
        int sizeNo;// KUNG UNSA NA SIZE IYA PILION

        do {// DO WHILE PARA MAG BALIK BALIK ANG MENU UNLESS MAG ENTER UG 0 ANG USER 
            System.out.println("\n=== QUICK BREW ===");
            System.out.println("1. View Menu");
            System.out.println("2. Add Order");
            System.out.println("3. View Order");
            System.out.println("4. Remove Item");
            System.out.println("5. Add-Ons");
            System.out.println("6. Checkout");
            System.out.println("0. Exit");
            System.out.println("------------------");
            System.out.print("Choose: ");
            choice = 0;

            //checking sa input
            if (scanir.hasNextInt()) {
                choice = scanir.nextInt(); // pag number i read niya
            } else {
                scanir.next();   //if mag type ang user ug words i next niya or i ignore/throw = invalid
                choice = -1; // if mag type ang user ug number na wala sa choices = invalid 
                // gi negative 1 nako ang choice para ma initialize ang choic para sa switch
            }

            // STEP 3: choices
            switch (choice) {

                case 1: // VIEW MENU

                    System.out.println("\n========== QUICK BREW MENU ===========");
                    System.out.printf("%-5s %-20s - P%.2f\n", "1.", drinks[0], prices[0]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "2.", drinks[1], prices[1]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "3.", drinks[2], prices[2]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "4.", drinks[3], prices[3]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "5.", drinks[4], prices[4]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "6.", drinks[5], prices[5]);
                    System.out.println("--------------------------------------");

                    System.out.println("SIZE:");
                    System.out.println("1. SMALL  - Original Price");
                    System.out.println("2. MEDIUM - +P15.00");
                    System.out.println("3. LARGE  - +P30.00");
                    System.out.println("--------------------------------------");
                    break;

                case 2: // ADD ORDER
                   
                    System.out.println("--------------------------------------");
                    System.out.printf("%-5s %-20s - P%.2f\n", "1.", drinks[0], prices[0]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "2.", drinks[1], prices[1]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "3.", drinks[2], prices[2]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "4.", drinks[3], prices[3]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "5.", drinks[4], prices[4]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "6.", drinks[5], prices[5]);
                    System.out.printf("%-5s %-20s\n", "0.", "Back");
                    System.out.println("--------------------------------------");

                    System.out.print("Item number: ");

                    if (!scanir.hasNextInt()) {// if dili int kay invalid input
                        scanir.next();
                        System.out.println("Invalid input.");
                        break;
                    }

                    itemNo = scanir.nextInt();

                    if (itemNo == 0) {// if 0 back
                        System.out.println("Order Cancelled!");
                        break;
                    }

                    if (itemNo < 1 || itemNo > 6) {// pag wala sa choices iya gi enter
                        System.out.println("Invalid item number.");
                        break;
                    }

                    System.out.println("\n========== SELECT SIZE ==========");// selsect ug size
                    System.out.println("1. SMALL  (+P0.00)");
                    System.out.println("2. MEDIUM (+P15.00)");
                    System.out.println("3. LARGE  (+P30.00)");
                    System.out.println("0. CANCEL");
                    System.out.println("-----------------------------------");
                    System.out.print("Choose size: ");

                    if (!scanir.hasNextInt()) {//dapat int
                        scanir.next();
                        System.out.println("Invalid input.");
                        break;
                    }

                    sizeNo = scanir.nextInt();

                    if (sizeNo == 0) {// if 0=cancel
                        System.out.println("Size selection cancelled.");
                        break;
                    }

                    if (sizeNo < 1 || sizeNo > 3) {// dapat naa sa choices iya input
                        System.out.println("Invalid size.");
                        break;
                    }

                    System.out.print("Quantity: ");// quantity na

                    if (!scanir.hasNextInt()) {// dapat int ang input
                        scanir.next();
                        System.out.println("Invalid input.");
                        break;
                    }

                    qtyOfOrder = scanir.nextInt();

                    if (qtyOfOrder > 0) {// dapat greater zero ang ibutang na quantity sa order nimo lain sad
                        Sizes[itemNo - 1][sizeNo - 1] = Sizes[itemNo - 1][sizeNo - 1] + qtyOfOrder;
                        // minus 1 tanan diri kay sugod zero man ang counting kada array, minus 1 para ma call out ang naa sa array

                        System.out.println("Added Successfully!");
                    } else {
                        System.out.println("Invalid quantity.");
                    }

                    break;

                case 3: // VIEW ORDER

                    System.out.println("\n========== YOUR ORDER ==========");

                    // ICED COFFEE
                    // SMALL
                    if (Sizes[0][0] > 0) { // if naay gi order na iced coffee=  display item, qty tas calculate price+price sa size then i multiply sa quantity
                        System.out.printf("%s SMALL x%d = P%.2f\n", drinks[0], Sizes[0][0], (prices[0] + sizePrice[0]) * Sizes[0][0]);
                    }
                    //MEDIUM
                    if (Sizes[0][1] > 0) {
                        System.out.printf("%s MEDIUM x%d = P%.2f\n", drinks[0], Sizes[0][1], (prices[0] + sizePrice[1]) * Sizes[0][1]);
                    }
                    //LARGE
                    if (Sizes[0][2] > 0) {
                        System.out.printf("%s LARGE x%d = P%.2f\n", drinks[0], Sizes[0][2], (prices[0] + sizePrice[2]) * Sizes[0][2]);
                    }

                    //SAME PROCESS SA ICED COFfEE SO ON AND SO FAR
                    // ESPRESSO
                    if (Sizes[1][0] > 0) {
                        System.out.printf("%s SMALL x%d = P%.2f\n", drinks[1], Sizes[1][0], (prices[1] + sizePrice[0]) * Sizes[1][0]);
                    }

                    if (Sizes[1][1] > 0) {
                        System.out.printf("%s MEDIUM x%d = P%.2f\n", drinks[1], Sizes[1][1], (prices[1] + sizePrice[1]) * Sizes[1][1]);
                    }

                    if (Sizes[1][2] > 0) {
                        System.out.printf("%s LARGE x%d = P%.2f\n", drinks[1], Sizes[1][2], (prices[1] + sizePrice[2]) * Sizes[1][2]);
                    }

                    // SPANISH LATTE
                    if (Sizes[2][0] > 0) {
                        System.out.printf("%s SMALL x%d = P%.2f\n", drinks[2], Sizes[2][0], (prices[2] + sizePrice[0]) * Sizes[2][0]);
                    }

                    if (Sizes[2][1] > 0) {
                        System.out.printf("%s MEDIUM x%d = P%.2f\n", drinks[2], Sizes[2][1], (prices[2] + sizePrice[1]) * Sizes[2][1]);
                    }

                    if (Sizes[2][2] > 0) {
                        System.out.printf("%s LARGE x%d = P%.2f\n", drinks[2], Sizes[2][2], (prices[2] + sizePrice[2]) * Sizes[2][2]);
                    }

                    // CAPPUCCINO
                    if (Sizes[3][0] > 0) {
                        System.out.printf("%s SMALL x%d = P%.2f\n", drinks[3], Sizes[3][0], (prices[3] + sizePrice[0]) * Sizes[3][0]);
                    }

                    if (Sizes[3][1] > 0) {
                        System.out.printf("%s MEDIUM x%d = P%.2f\n", drinks[3], Sizes[3][1], (prices[3] + sizePrice[1]) * Sizes[3][1]);
                    }

                    if (Sizes[3][2] > 0) {
                        System.out.printf("%s LARGE x%d = P%.2f\n", drinks[3], Sizes[3][2], (prices[3] + sizePrice[2]) * Sizes[3][2]);
                    }

                    // MATCHA LATTE
                    if (Sizes[4][0] > 0) {
                        System.out.printf("%s SMALL x%d = P%.2f\n", drinks[4], Sizes[4][0], (prices[4] + sizePrice[0]) * Sizes[4][0]);
                    }

                    if (Sizes[4][1] > 0) {
                        System.out.printf("%s MEDIUM x%d = P%.2f\n", drinks[4], Sizes[4][1], (prices[4] + sizePrice[1]) * Sizes[4][1]);
                    }

                    if (Sizes[4][2] > 0) {
                        System.out.printf("%s LARGE x%d = P%.2f\n", drinks[4], Sizes[4][2], (prices[4] + sizePrice[2]) * Sizes[4][2]);
                    }

                    // VELVET AMERICANO
                    if (Sizes[5][0] > 0) {
                        System.out.printf("%s SMALL x%d = P%.2f\n", drinks[5], Sizes[5][0], (prices[5] + sizePrice[0]) * Sizes[5][0]);
                    }

                    if (Sizes[5][1] > 0) {
                        System.out.printf("%s MEDIUM x%d = P%.2f\n", drinks[5], Sizes[5][1], (prices[5] + sizePrice[1]) * Sizes[5][1]);
                    }

                    if (Sizes[5][2] > 0) {
                        System.out.printf("%s LARGE x%d = P%.2f\n", drinks[5], Sizes[5][2], (prices[5] + sizePrice[2]) * Sizes[5][2]);
                    }

                    // ADD-ONS
                    // WHIPPED CREAM
                    if (pilaKaAddOn[0] > 0) {// if naay order na WHIPPED CREAM then display ang addon, quantity then calculate ang price ug quantity sa add on
                        System.out.printf("+ %s x%d = P%.2f\n", addOns[0], pilaKaAddOn[0], addOnsPrice[0] * pilaKaAddOn[0]);
                    }
                    //EXTRA SHOT
                    if (pilaKaAddOn[1] > 0) {
                        System.out.printf("+ %s x%d = P%.2f\n", addOns[1], pilaKaAddOn[1], addOnsPrice[1] * pilaKaAddOn[1]);
                    }
                    //CARAMEL
                    if (pilaKaAddOn[2] > 0) {
                        System.out.printf("+ %s x%d = P%.2f\n", addOns[2], pilaKaAddOn[2], addOnsPrice[2] * pilaKaAddOn[2]);
                    }
                    //OATMILK
                    if (pilaKaAddOn[3] > 0) {
                        System.out.printf("+ %s x%d = P%.2f\n", addOns[3], pilaKaAddOn[3], addOnsPrice[3] * pilaKaAddOn[3]);
                    }
                    //CHOCO SYRUP
                    if (pilaKaAddOn[4] > 0) {
                        System.out.printf("+ %s x%d = P%.2f\n", addOns[4], pilaKaAddOn[4], addOnsPrice[4] * pilaKaAddOn[4]);
                    }

                    // TOTAL
                    //    price sa drink + price sa size * pila kabuok drinks
                    total = (prices[0] + sizePrice[0]) * Sizes[0][0]
                            + (prices[0] + sizePrice[1]) * Sizes[0][1]
                            + (prices[0] + sizePrice[2]) * Sizes[0][2]
                            + (prices[1] + sizePrice[0]) * Sizes[1][0]
                            + (prices[1] + sizePrice[1]) * Sizes[1][1]
                            + (prices[1] + sizePrice[2]) * Sizes[1][2]
                            + (prices[2] + sizePrice[0]) * Sizes[2][0]
                            + (prices[2] + sizePrice[1]) * Sizes[2][1]
                            + (prices[2] + sizePrice[2]) * Sizes[2][2]
                            + (prices[3] + sizePrice[0]) * Sizes[3][0]
                            + (prices[3] + sizePrice[1]) * Sizes[3][1]
                            + (prices[3] + sizePrice[2]) * Sizes[3][2]
                            + (prices[4] + sizePrice[0]) * Sizes[4][0]
                            + (prices[4] + sizePrice[1]) * Sizes[4][1]
                            + (prices[4] + sizePrice[2]) * Sizes[4][2]
                            + (prices[5] + sizePrice[0]) * Sizes[5][0]
                            + (prices[5] + sizePrice[1]) * Sizes[5][1]
                            + (prices[5] + sizePrice[2]) * Sizes[5][2]
                            //          price sa add ons * pila kabuook add ons
                            + (addOnsPrice[0] * pilaKaAddOn[0])
                            + (addOnsPrice[1] * pilaKaAddOn[1])
                            + (addOnsPrice[2] * pilaKaAddOn[2])
                            + (addOnsPrice[3] * pilaKaAddOn[3])
                            + (addOnsPrice[4] * pilaKaAddOn[4]);

                    System.out.println("--------------------------------");

                    if (total == 0) {// IF WALAY ORDER 
                        System.out.println("(no items yet)");
                    } else {
                        System.out.printf("TOTAL: P%.2f\n", total);// IF NAA THEN DISPLAY AND TOTAL PRICE SA ORDER
                    }

                    break;

                case 4: // REMOVE ITEM

                    // i check sa kung naa ba siyay gi order na drink
            boolean hasDrink = Sizes[0][0] > 0 || Sizes[0][1] > 0 || Sizes[0][2] > 0
                            || Sizes[1][0] > 0 || Sizes[1][1] > 0 || Sizes[1][2] > 0
                            || Sizes[2][0] > 0 || Sizes[2][1] > 0 || Sizes[2][2] > 0
                            || Sizes[3][0] > 0 || Sizes[3][1] > 0 || Sizes[3][2] > 0
                            || Sizes[4][0] > 0 || Sizes[4][1] > 0 || Sizes[4][2] > 0
                            || Sizes[5][0] > 0 || Sizes[5][1] > 0 || Sizes[5][2] > 0;

                    if (!hasDrink) {
                        System.out.println("No Order Yet, Please order at least one drink.");
                        break;
                    }

                    System.out.println("\n============ Remove Item: ============");
                    System.out.println("");
                    System.out.println("---------------DRINKS-----------------");
                    System.out.printf("%-5s %-20s - P%.2f\n", "1.", drinks[0], prices[0]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "2.", drinks[1], prices[1]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "3.", drinks[2], prices[2]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "4.", drinks[3], prices[3]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "5.", drinks[4], prices[4]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "6.", drinks[5], prices[5]);
                    System.out.println("--------------ADD-ONS-----------------");
                    System.out.printf("%-5s %-20s - P%.2f\n", "7.", addOns[0], addOnsPrice[0]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "8.", addOns[1], addOnsPrice[1]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "9.", addOns[2], addOnsPrice[2]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "10.", addOns[3], addOnsPrice[3]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "11.", addOns[4], addOnsPrice[4]);
                    System.out.printf("%-5s %-20s\n", "0.", "CANCEL");
                    System.out.println("--------------------------------------");
                    System.out.print("Item number to remove: ");

                    if (!scanir.hasNextInt()) { // same rajapon dapat int ang input
                        scanir.next();// pang ignore or skip 
                        System.out.println("Invalid input.");
                        break;
                    }
                    itemNo = scanir.nextInt();// input

                    if (itemNo == 0) {// if 0 then cancel then end loop
                        System.out.println("Remove Item Cancelled");
                        break;
                    }
                    // REMOVE UG DRINKS
                    if (itemNo >= 1 && itemNo <= 6) {

                        System.out.println("\n========== SELECT SIZE ==========");
                        System.out.println("1. SMALL");
                        System.out.println("2. MEDIUM");
                        System.out.println("3. LARGE");
                        System.out.println("0. CANCEL");
                        System.out.println("-----------------------------------");
                        System.out.print("Choose size: ");

                        if (!scanir.hasNextInt()) {// if dili int then invalid input
                            scanir.next();
                            System.out.println("Invalid input.");
                            break;
                        }
                        sizeNo = scanir.nextInt();

                        if (sizeNo == 0) {// same japon if zero then cancekk
                            System.out.println("Remove Item Cancelled");
                            break;
                        }
                        if (sizeNo < 1 || sizeNo > 3) {// dapat less than 1 or 
                            System.out.println("Invalid size.");
                            break;
                        }

                        if (Sizes[itemNo - 1][sizeNo - 1] == 0) {// If iya gipili na item or size is dili mao saiya gi order then not in your order mugawas
                            System.out.println("This item is not in your order.");
                            break;
                        }
                        // pila kabuok i remove tas ipakita imo order kung pila
                        System.out.print("How many to remove? (you have " + Sizes[itemNo - 1][sizeNo - 1] + "): ");

                        if (!scanir.hasNextInt()) {// same japun, dapat int ang input
                            scanir.next();
                            System.out.println("Invalid input.");
                            break;
                        }
                        qtyOfOrder = scanir.nextInt();//PILA IYANG I REMOVE
//                          if less than 1 or mas daghan pa saiyang order iyang i remove then invalid sha
                        if (qtyOfOrder < 1 || qtyOfOrder > Sizes[itemNo - 1][sizeNo - 1]) {
                            System.out.println("Invalid quantity.");
                            break;
                        }
//                          order niya - kung pila iyang gi remove
                        Sizes[itemNo - 1][sizeNo - 1] = Sizes[itemNo - 1][sizeNo - 1] - qtyOfOrder;
                        System.out.println("Removed!");

                        /* AFTER GI REMOVE SA USER ANG IYANG DRINKS, DAPAT I REMOVE SAD ANG ADD ONS 
                        KAY ANG LOGIC KAY DAPAT MAG ORDER SA UG DRINKS BAG O MAG ADD ONS 
                         */
                        // DIRI I CHECK KUNG NAG ORDER BA SIYA UG DRINKS
                        hasDrink = Sizes[0][0] > 0 || Sizes[0][1] > 0 || Sizes[0][2] > 0
                                || Sizes[1][0] > 0 || Sizes[1][1] > 0 || Sizes[1][2] > 0
                                || Sizes[2][0] > 0 || Sizes[2][1] > 0 || Sizes[2][2] > 0
                                || Sizes[3][0] > 0 || Sizes[3][1] > 0 || Sizes[3][2] > 0
                                || Sizes[4][0] > 0 || Sizes[4][1] > 0 || Sizes[4][2] > 0
                                || Sizes[5][0] > 0 || Sizes[5][1] > 0 || Sizes[5][2] > 0;

                        if (!hasDrink) { // IF NA REMOVE NA ANG DRINKS THEN  I SET TO ZERO NA ANG MGA ADD ONS 

                            pilaKaAddOn[0] = 0; // WHIPPED CREAM
                            pilaKaAddOn[1] = 0; //EXTRA SHOT
                            pilaKaAddOn[2] = 0; // CARAMEL
                            pilaKaAddOn[3] = 0; // OAT MILK
                            pilaKaAddOn[4] = 0; // CHOCO SYRUP
                        }

                        //REMOVE UG ADD ON
                    } else if (itemNo >= 7 && itemNo <= 11) {

                        // -7 kay para makuha ang value na naa sa array 
                        if (pilaKaAddOn[itemNo - 7] > 0) {

                            System.out.print("How many to remove? (you have " + pilaKaAddOn[itemNo - 7] + "): ");

                            if (!scanir.hasNextInt()) {// if dili int ang input then invalid nasad
                                scanir.next();
                                System.out.println("Invalid input.");
                                break;
                            }
                            qtyOfOrder = scanir.nextInt();

                            // same japon if negative iya i remove or mas dako iyang i remove kaysa saiya order then invalid
                            if (qtyOfOrder < 1 || qtyOfOrder > pilaKaAddOn[itemNo - 7]) {
                                System.out.println("Invalid quantity.");
                                break;
                            }

                            //bag ong qty = old qty - pila iyang i remove
                            pilaKaAddOn[itemNo - 7] = pilaKaAddOn[itemNo - 7] - qtyOfOrder;
                            System.out.println("ADD-ONs removed!");

                        } else {// KUNG IYANG GI PILI SA ADD ONS KAY WALA saiyang order kay mugawas ni:
                            System.out.println("This item is not in your ADD-ONs order.");
                        }
                    } else {//IF WALA SA CHOICES SA 7-11 IYANG GI INPUT = INVALID
                        System.out.println("Invalid item number.");
                    }
                    break;

                case 5: // ADD ONS

                    // DAPAT NAAY ORDER 
                    hasDrink = Sizes[0][0] > 0 || Sizes[0][1] > 0 || Sizes[0][2] > 0
                            || Sizes[1][0] > 0 || Sizes[1][1] > 0 || Sizes[1][2] > 0
                            || Sizes[2][0] > 0 || Sizes[2][1] > 0 || Sizes[2][2] > 0
                            || Sizes[3][0] > 0 || Sizes[3][1] > 0 || Sizes[3][2] > 0
                            || Sizes[4][0] > 0 || Sizes[4][1] > 0 || Sizes[4][2] > 0
                            || Sizes[5][0] > 0 || Sizes[5][1] > 0 || Sizes[5][2] > 0;

                    if (!hasDrink) {
                        System.out.println("No Order yet. Please order a drink first.");
                        break;
                    }

                    // display ang menu sa add ons
                    System.out.println("--------------ADD-ONS-----------------");
                    System.out.printf("%-5s %-20s - P%.2f\n", "1.", addOns[0], addOnsPrice[0]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "2.", addOns[1], addOnsPrice[1]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "3.", addOns[2], addOnsPrice[2]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "4.", addOns[3], addOnsPrice[3]);
                    System.out.printf("%-5s %-20s - P%.2f\n", "5.", addOns[4], addOnsPrice[4]);
                    System.out.printf("%-5s %-20s\n", "0.", "CANCEL");
                    System.out.println("--------------------------------------");

                    System.out.print("Add-on number: ");

                    if (!scanir.hasNextInt()) {// same rajapon dapat int ang input
                        scanir.next();
                        System.out.println("Invalid input.");
                        break;
                    }

                    addOnNo = scanir.nextInt();

                    if (addOnNo == 0) {// if 0 = cancel tas balik menu
                        System.out.println("ADD-ON Selection Cancelled!");
                        break;
                    }

                    if (addOnNo < 1 || addOnNo > 5) {// dapat naa sa choices anf i input sa user
                        System.out.println("Invalid add-on number.");
                        break;
                    }

                    System.out.print("Quantity: ");

                    if (!scanir.hasNextInt()) {// dapat int ang input
                        scanir.next();
                        System.out.println("Invalid input.");
                        break;
                    }

                    addOnQty = scanir.nextInt();

                    if (addOnQty > 0) { // dapat more than 0 ang quantity saiya add on na order, if yes then add on + pila kabuok akong i add

                   //                   old value         +       new value           +    input sa user kung pila kabuok = mao na ang ma store sa pilaKaAddOn nga variable
                        pilaKaAddOn[addOnNo - 1] = pilaKaAddOn[addOnNo - 1] + addOnQty;
                        System.out.println("Add-on added!");
                    } else {// if less than or equal to 0 then invalid
                        System.out.println("Invalid quantity.");
                    }

                    break;

                case 6: { // CHECKOUT

                    // DAPAT NAA SIYAY GI ORDER 
                    hasDrink = Sizes[0][0] > 0 || Sizes[0][1] > 0 || Sizes[0][2] > 0
                            || Sizes[1][0] > 0 || Sizes[1][1] > 0 || Sizes[1][2] > 0
                            || Sizes[2][0] > 0 || Sizes[2][1] > 0 || Sizes[2][2] > 0
                            || Sizes[3][0] > 0 || Sizes[3][1] > 0 || Sizes[3][2] > 0
                            || Sizes[4][0] > 0 || Sizes[4][1] > 0 || Sizes[4][2] > 0
                            || Sizes[5][0] > 0 || Sizes[5][1] > 0 || Sizes[5][2] > 0;

                    if (!hasDrink) {
                        System.out.println("Please order at least one drink.");
                        break;
                    }

                    //   (PRICE SA DRINK + PRICE SA SIZE) I TIMES SA QTY KUNG PILA KABUOK + (ADD ONS+ QUANTITY SA ADD ONS) 
                    total = (prices[0] + sizePrice[0]) * Sizes[0][0]
                            + (prices[0] + sizePrice[1]) * Sizes[0][1]
                            + (prices[0] + sizePrice[2]) * Sizes[0][2]
                            + (prices[1] + sizePrice[0]) * Sizes[1][0]
                            + (prices[1] + sizePrice[1]) * Sizes[1][1]
                            + (prices[1] + sizePrice[2]) * Sizes[1][2]
                            + (prices[2] + sizePrice[0]) * Sizes[2][0]
                            + (prices[2] + sizePrice[1]) * Sizes[2][1]
                            + (prices[2] + sizePrice[2]) * Sizes[2][2]
                            + (prices[3] + sizePrice[0]) * Sizes[3][0]
                            + (prices[3] + sizePrice[1]) * Sizes[3][1]
                            + (prices[3] + sizePrice[2]) * Sizes[3][2]
                            + (prices[4] + sizePrice[0]) * Sizes[4][0]
                            + (prices[4] + sizePrice[1]) * Sizes[4][1]
                            + (prices[4] + sizePrice[2]) * Sizes[4][2]
                            + (prices[5] + sizePrice[0]) * Sizes[5][0]
                            + (prices[5] + sizePrice[1]) * Sizes[5][1]
                            + (prices[5] + sizePrice[2]) * Sizes[5][2]
                            + (addOnsPrice[0] * pilaKaAddOn[0])
                            + (addOnsPrice[1] * pilaKaAddOn[1])
                            + (addOnsPrice[2] * pilaKaAddOn[2])
                            + (addOnsPrice[3] * pilaKaAddOn[3])
                            + (addOnsPrice[4] * pilaKaAddOn[4]);

                    System.out.println("\n========== CHECKOUT ==========");
                    System.out.printf("TOTAL: P%.2f\n", total);

                    System.out.print("Split among how many people? (1 = no split): ");// pang split

                    if (!scanir.hasNextInt()) {// checking sa input
                        scanir.next();
                        System.out.println("Invalid input. No split.");
                    } else {
                        int people = scanir.nextInt();

                        if (people >= 1) {//greater=1 nga people
                            if (people > 1) { // if daghan mag split = padayon
                                System.out.printf("Each person pays: P%.2f (Total: P%.2f)\n", total / people, total);
                            } else { // if dili no payment split
                                System.out.println("No payment split.");
                            }
                        } else { // if <1 ang people = invalid
                            System.out.println("Invalid number of people. No split.");
                        }
                    }
                    System.out.println("-----------------------------");
                    System.out.print("Enter payment (0 = CANCEL): ");

                    if (!scanir.hasNextDouble()) {//double ang bayad
                        scanir.next();
                        System.out.println("Invalid input. Order not completed.");
                        break;
                    }

                    pay = scanir.nextDouble();

                    if (pay < 0) {// pag negative ang bayad 
                        System.out.println("Invalid payment.");
                        break;
                    }
                    if (pay == 0) {
                        System.out.println("CHECKOUT CANCELED!");
                        break;
                    }

                    if (pay >= total) {// pag tama or sobra imong bayad

                        System.out.println("\n==============================");
                        System.out.println("         QUICK BREW");
                        System.out.println("      OFFICIAL RECEIPT");
                        System.out.println("==============================");

                        // ICED COFFEE
                        if (Sizes[0][0] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[0], "SMALL", Sizes[0][0], (prices[0] + sizePrice[0]) * Sizes[0][0]);
                        }
                        if (Sizes[0][1] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[0], "MEDIUM", Sizes[0][1], (prices[0] + sizePrice[1]) * Sizes[0][1]);
                        }
                        if (Sizes[0][2] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[0], "LARGE", Sizes[0][2], (prices[0] + sizePrice[2]) * Sizes[0][2]);
                        }

                        // ESPRESSO
                        if (Sizes[1][0] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[1], "SMALL", Sizes[1][0], (prices[1] + sizePrice[0]) * Sizes[1][0]);
                        }
                        if (Sizes[1][1] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[1], "MEDIUM", Sizes[1][1], (prices[1] + sizePrice[1]) * Sizes[1][1]);
                        }
                        if (Sizes[1][2] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[1], "LARGE", Sizes[1][2], (prices[1] + sizePrice[2]) * Sizes[1][2]);
                        }

                        // SPANISH LATTE
                        if (Sizes[2][0] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[2], "SMALL", Sizes[2][0], (prices[2] + sizePrice[0]) * Sizes[2][0]);
                        }
                        if (Sizes[2][1] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[2], "MEDIUM", Sizes[2][1], (prices[2] + sizePrice[1]) * Sizes[2][1]);
                        }
                        if (Sizes[2][2] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[2], "LARGE", Sizes[2][2], (prices[2] + sizePrice[2]) * Sizes[2][2]);
                        }

                        // CAPPUCCINO
                        if (Sizes[3][0] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[3], "SMALL", Sizes[3][0], (prices[3] + sizePrice[0]) * Sizes[3][0]);
                        }
                        if (Sizes[3][1] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[3], "MEDIUM", Sizes[3][1], (prices[3] + sizePrice[1]) * Sizes[3][1]);
                        }
                        if (Sizes[3][2] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[3], "LARGE", Sizes[3][2], (prices[3] + sizePrice[2]) * Sizes[3][2]);
                        }

                        // MATCHA LATTE
                        if (Sizes[4][0] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[4], "SMALL", Sizes[4][0], (prices[4] + sizePrice[0]) * Sizes[4][0]);
                        }
                        if (Sizes[4][1] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[4], "MEDIUM", Sizes[4][1], (prices[4] + sizePrice[1]) * Sizes[4][1]);
                        }
                        if (Sizes[4][2] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[4], "LARGE", Sizes[4][2], (prices[4] + sizePrice[2]) * Sizes[4][2]);
                        }

                        // VELVET AMERICANO
                        if (Sizes[5][0] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[5], "SMALL", Sizes[5][0], (prices[5] + sizePrice[0]) * Sizes[5][0]);
                        }
                        if (Sizes[5][1] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[5], "MEDIUM", Sizes[5][1], (prices[5] + sizePrice[1]) * Sizes[5][1]);
                        }
                        if (Sizes[5][2] > 0) {
                            System.out.printf("%-16s %-6s x%-3d P%8.2f\n", drinks[5], "LARGE", Sizes[5][2], (prices[5] + sizePrice[2]) * Sizes[5][2]);
                        }

                        // ADD-ONS
                        if (pilaKaAddOn[0] > 0) {
                            System.out.printf("+ %-21s x%-3d P%8.2f\n", addOns[0], pilaKaAddOn[0], addOnsPrice[0] * pilaKaAddOn[0]);
                        }
                        if (pilaKaAddOn[1] > 0) {
                            System.out.printf("+ %-21s x%-3d P%8.2f\n", addOns[1], pilaKaAddOn[1], addOnsPrice[1] * pilaKaAddOn[1]);
                        }
                        if (pilaKaAddOn[2] > 0) {
                            System.out.printf("+ %-21s x%-3d P%8.2f\n", addOns[2], pilaKaAddOn[2], addOnsPrice[2] * pilaKaAddOn[2]);
                        }
                        if (pilaKaAddOn[3] > 0) {
                            System.out.printf("+ %-21s x%-3d P%8.2f\n", addOns[3], pilaKaAddOn[3], addOnsPrice[3] * pilaKaAddOn[3]);
                        }
                        if (pilaKaAddOn[4] > 0) {
                            System.out.printf("+ %-21s x%-3d P%8.2f\n", addOns[4], pilaKaAddOn[4], addOnsPrice[4] * pilaKaAddOn[4]);
                        }

                        System.out.println("------------------------------");
                        System.out.printf("%-19s P%8.2f\n", "TOTAL:", total);
                        System.out.printf("%-19s P%8.2f\n", "PAYMENT:", pay);
                        System.out.printf("%-19s P%8.2f\n", "CHANGE:", pay - total);
                        System.out.println("==============================");
                        System.out.println("    Thank you! Come again!");
                        System.out.println("==============================");

                        // PAG HUMAN UG BAYAD KAY I SET TO ZERO TANAN ORDER PATI ADD ON PARA MA REMOVE TANAN ORDER THEN BACK NASAD SA SUGOD IF MAG ORDER UG BALIK
                        // ICED COFFEE NA S-M-L
                        Sizes[0][0] = 0;
                        Sizes[0][1] = 0;
                        Sizes[0][2] = 0;

                        // ESPRESSO S-M-L
                        Sizes[1][0] = 0;
                        Sizes[1][1] = 0;
                        Sizes[1][2] = 0;

                        // SPANISH LATTE S-M-L
                        Sizes[2][0] = 0;
                        Sizes[2][1] = 0;
                        Sizes[2][2] = 0;

                        // CAPUCCINO NA S-M-L
                        Sizes[3][0] = 0;
                        Sizes[3][1] = 0;
                        Sizes[3][2] = 0;

                        // MATCHA LATTE S-M-L
                        Sizes[4][0] = 0;
                        Sizes[4][1] = 0;
                        Sizes[4][2] = 0;

                        // VEVET AMERICANO S-M-L
                        Sizes[5][0] = 0;
                        Sizes[5][1] = 0;
                        Sizes[5][2] = 0;

                        // APIL SAD I RESET ANF ADD ONS
                        pilaKaAddOn[0] = 0; // WHIPPED CREAM
                        pilaKaAddOn[1] = 0; //EXTRA SHOT
                        pilaKaAddOn[2] = 0; // CARAMEL
                        pilaKaAddOn[3] = 0; // OAT MILK
                        pilaKaAddOn[4] = 0; // CHOCO SYRUP

                    } else { // IF KULANG IYA ORDER SIYEMORE BAWAL AHHAHAHHAHAHAH
                        System.out.println("Not enough payment.");
                        System.out.println("Order not completed.");
                    }
                    break;
                }

                case 0: // EXIT
                    System.out.println("THANK YOU COME AGAIN PO! ");
                    break; // PAG 0 = MA END ANG PROGRAM

                default: // if wala sa choices iya gi input then invalid HAHHAHAHHAHHAh
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0); // if dili 0 iyang gi enter is mag balik balik tung main menu unless mag enter siya ug 0 para ma end ang program
    }
}
