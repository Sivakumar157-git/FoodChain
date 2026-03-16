package foodchain.service;

import foodchain.model.MenuItem;

public class MenuService {

    private MenuItem[] menu;

    public MenuService() {

        menu = new MenuItem[] {

                new MenuItem(1,"Veg Burger",120),
                new MenuItem(2,"Pizza",250),
                new MenuItem(3,"Pasta",200),
                new MenuItem(4,"Fries",100),
                new MenuItem(5,"Cold Coffee",90)
        };
    }

    public void displayMenu() {

        System.out.println("\n----- MENU -----");

        for(MenuItem item : menu) {
            System.out.println(item);
        }
    }

    public MenuItem getMenuItem(int index) {

        if(index>0 && index<=menu.length)
            return menu[index-1];

        return null;
    }
}