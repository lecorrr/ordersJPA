package org.ordersService;

import org.ordersService.service.OrderService;
import org.ordersService.ui.ConsoleUI;
import org.ordersService.util.JPAUtil;

public class App {
    public static void main(String[] args) {
        try { new ConsoleUI(new OrderService()).run(); }
        finally { JPAUtil.shutdown(); }
    }
}