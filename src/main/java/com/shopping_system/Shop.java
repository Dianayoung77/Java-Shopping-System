package com.qst;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Shop {
    static List<User> userList = new ArrayList<>();
    static List<Goods> goodList = new ArrayList<>();
    static List<Goods> myGoodList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static User user1 = new User();
    static Admin admin = new Admin();

    public static void main(String[] args) throws InterruptedException {
        Shop shop = new Shop();
        shop.initGoodList();
        user1.loadUsers(); // 在程序启动时加载用户信息
        shop.run(); // 添加调用run方法
    }

    private void run() throws InterruptedException {
        boolean go_on = true;
        while (go_on) {
            int choice = this.showMainMenu();
            go_on = chooseMenu(choice);
        }
    }

    public void initGoodList() {
        Goods goods1 = new Goods("1", "Taylor's concert ticket", new BigDecimal("12.99"), 88);
        Goods goods2 = new Goods("2", "澹台烬考研书", new BigDecimal("99.99"), 100);
        Goods goods3 = new Goods("3", "淮阳王的小拐杖", new BigDecimal("499.99"), 10);
        Goods goods4 = new Goods("4", "嬛嬛的护甲", new BigDecimal("199.99"), 20);
        goodList.add(goods1);
        goodList.add(goods2);
        goodList.add(goods3);
        goodList.add(goods4);
        //LocalDate.of(2023, 5, 1)
    }

    private int showMainMenu() {
        System.out.println("*****欢迎进入购物平台*****");
        System.out.println("\t1.注册");
        System.out.println("\t2.登录");
        System.out.println("\t3.查看购物平台");
        System.out.println("\t4.查看购物车");
        System.out.println("\t5.清空购物车"); // 添加清空购物车的选项
        System.out.println("\t6.管理员登录");
        System.out.println("\t7.退出系统");
        System.out.println("*************************");
        System.out.print("请选择操作：");

        int choice = Shop.sc.nextInt();
        return choice;
    }

    private boolean chooseMenu(int choice) throws InterruptedException {
        boolean result = true;
        switch (choice) {
            case 1:
                System.out.println("你选择的操作是：注册");
                user1.reg();
                break;
            case 2:
                System.out.println("你选择的操作是：登录");
                user1.login();
                break;
            case 3:
                System.out.println("你选择的操作是：查看购物平台");
                user1.showGoods();
                if (user1.isLogin()) {
                    user1.buy();
                } else {
                    System.out.println("你尚未登录成功，请先登录。");
                    Thread.sleep(2000);
                }
                break;
            case 4:
                System.out.println("你选择的操作是：查看购物车");
                if (user1.isLogin()) {
                    user1.showMyGoodList();
                } else {
                    System.out.println("你尚未登录成功，请先登录。");
                }
                break;
            case 5: // 清空购物车
                System.out.println("你选择的操作是：清空购物车");
                if (user1.isLogin()) {
                    user1.clearCart();
                } else {
                    System.out.println("你尚未登录成功，请先登录。");
                }
                break;

            case 6:
                System.out.println("你选择的操作是：管理员登录");
                admin.adminLogin();
                break;
            case 7:
                System.out.println("你选择的操作是：退出系统，感谢你的使用！");
                Thread.sleep(2000);
                result = false;
                break;
            default:
                System.out.println("[操作错误，请重新输入]");
                Thread.sleep(2000);
                break;
        }
        return result;
    }
}





