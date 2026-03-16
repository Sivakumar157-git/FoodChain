package foodchain.main;

import java.util.Scanner;

import foodchain.model.MenuItem;
import foodchain.model.Order;
import foodchain.service.KitchenService;
import foodchain.service.MenuService;
import foodchain.service.OrderService;
import foodchain.service.TableService;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MenuService menuService = new MenuService();
        OrderService orderService = new OrderService();
        KitchenService kitchenService = new KitchenService();
        TableService tableService = new TableService(5);

        int choice;
        Order currentOrder = null;

        do {

            System.out.println("\n===== FOODCHAIN SYSTEM =====");
            System.out.println("1 Show Menu");
            System.out.println("2 Assign Table");
            System.out.println("3 Create Order");
            System.out.println("4 Add Item");
            System.out.println("5 Send Order To Kitchen");
            System.out.println("6 View Kitchen Queue");
            System.out.println("7 Prepare Next Order");
            System.out.println("8 Undo Last Item");
            System.out.println("9 View Current Order");
            System.out.println("10 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    menuService.displayMenu();
                    break;

                case 2:

                    tableService.assignTable();
                    break;

                case 3:

                    System.out.print("Enter Order ID: ");
                    int orderId = sc.nextInt();

                    System.out.print("Enter Table ID: ");
                    int tableId = sc.nextInt();

                    currentOrder = orderService.createOrder(orderId, tableId);
                    break;

                case 4:

                    if(currentOrder == null) {

                        System.out.println("Create order first");
                        break;
                    }

                    menuService.displayMenu();

                    System.out.print("Enter item number: ");
                    int itemNo = sc.nextInt();

                    MenuItem item = menuService.getMenuItem(itemNo);

                    orderService.addItem(currentOrder, item);
                    break;

                case 5:

                    if(currentOrder != null) {

                        kitchenService.addOrder(currentOrder);
                        currentOrder = null;
                    }
                    else {

                        System.out.println("No active order to send");
                    }

                    break;

                case 6:

                    kitchenService.showKitchenQueue();
                    break;

                case 7:

                    kitchenService.prepareNextOrder();
                    break;

                case 8:

                    if(currentOrder != null)
                        orderService.undoLastItem(currentOrder);
                    else
                        System.out.println("No active order");
                    break;

                case 9:

                    if(currentOrder == null) {

                        System.out.println("No active order");
                    }
                    else {

                        System.out.println("\nCurrent Order Details:");
                        System.out.println(currentOrder);

                        System.out.println("Items:");
                        currentOrder.displayItems();
                    }

                    break;

            }

        } while(choice != 10);

        sc.close();
    }
}