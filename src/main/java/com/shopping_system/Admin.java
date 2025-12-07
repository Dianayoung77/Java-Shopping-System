package com.qst;
import java.util.Collections;
import java.util.Comparator;

import java.math.BigDecimal;
import java.util.Scanner;

public class Admin extends User {
    public void adminLogin() {
        System.out.println("欢迎来到电子商城的王，登录！");
        boolean loginResult = false;
        while (true) {
            System.out.println("请输入Queen的用户名");
            String login_username = Shop.sc.next();
            System.out.println("请Queen输入密码");
            String login_password = Shop.sc.next();
            if (login_username.equals("hahaha") && login_password.equals("000000")) {
                System.out.println("successful login");
                this.setLogin(true);
                loginResult = true;
                break;
            } else {
                System.out.println("登录失败，请Qeen重新登陆");
            }
        }

        while (true) {
            if (showAdminMenu() == 6) {
                break;
            }
        }
    }

    public int showAdminMenu() {
        System.out.println("王的菜单");
        System.out.println("****1. 添加商品******");
        System.out.println("2. 修改商品");
        System.out.println("3. 删除商品");
        System.out.println("4. 查看商品");
        System.out.println("5. 查询商品");
        System.out.println("6. 退出管理员商品菜单");
        int choice = Shop.sc.nextInt();
        chooseAdminMenu(choice);
        return choice;
    }

    public void chooseAdminMenu(int choice) {
        String go_on = "Y";
        switch (choice) {
            case 1:
                System.out.println("您选择的操作是添加商品");
                this.addGood();
                break;
            case 2:
                System.out.println("您选择的操作是修改商品");
                this.updateGood();
                break;
            case 3:
                System.out.println("您选择的操作是删除商品");
                this.deleteGood();
                break;
            case 4:
                System.out.println("您选择的操作是查看商品");
                this.showGood();
                break;
            case 5:
                System.out.println("您选择的操作是查询商品");
                this.queryGood();
                break;
        }
    }

    private String isGoOn() {
        System.out.println("是否继续？Y/N");
        return Shop.sc.next();
    }

    public void addGood() {
        System.out.println("请输入商品ID:");
        String id = Shop.sc.next();
        System.out.println("请输入商品名称:");
        String name = Shop.sc.next();
        System.out.println("请输入商品价格:");
        BigDecimal price = Shop.sc.nextBigDecimal();
        System.out.println("请输入商品库存:");
        int stock = Shop.sc.nextInt();
//        System.out.println("请输入商品日期 (格式: yyyy-MM-dd):");
//        String dateInput = Shop.sc.next(); // 读取日期输入
//        LocalDate date = LocalDate.parse(dateInput, DateTimeFormatter.ofPattern("yyyy-MM-dd")); // 将输入字符串转换为 LocalDate
        Goods newGood = new Goods(id, name, price, stock);//创建对象
        Shop.goodList.add(newGood);//添加到列表
        System.out.println("商品添加成功！\n" + newGood);
    }

    public void updateGood() {
        System.out.println("请输入要修改的商品ID:"); // 提示输入要修改的商品ID
        String id = Shop.sc.next(); // 读取ID
        Goods goodToUpdate = null; // 用于保存待更新商品的变量

        // 根据ID查找商品
        for (Goods good : Shop.goodList) {
            if (good.getId().equals(id)) { // 检查ID是否匹配
                goodToUpdate = good; // 找到商品
                break; // 退出循环
            }
        }

        // 如果找到商品，提示输入新的详情
        if (goodToUpdate != null) {
            System.out.println("当前商品信息: " + goodToUpdate); // 显示当前商品信息
            // 提示输入新的名称
            System.out.println("请输入新的商品名称 (按 Enter 则不修改):");
            Scanner sc = new Scanner(System.in); // 创建新的扫描器以便读取整行输入
            String name = sc.nextLine(); // 读取整行输入
            if (!name.isEmpty()) {
                goodToUpdate.setName(name); // 如果提供了新名称，更新名称用set
            }

            // 提示输入新的价格
            System.out.println("请输入新的商品价格 (按 Enter 则不修改):");
            String priceInput = sc.nextLine(); // 读取整行输入
            if (!priceInput.isEmpty()) {
                goodToUpdate.setPrice(new BigDecimal(priceInput)); // 如果提供了新价格，更新价格
            }
            // 提示输入新的库存
            System.out.println("请输入新的库存量 (按 Enter 则不修改):");
            String stockInput = sc.nextLine(); // 读取整行输入
            if (!stockInput.isEmpty()) {
                goodToUpdate.setStock(Integer.parseInt(stockInput)); // 如果提供了新库存，更新库存
            }

            System.out.println("商品信息更新成功！\n" + goodToUpdate); // 成功信息
        } else {
            System.out.println("未找到商品ID: " + id); // 商品未找到信息
        }
    }


    public void deleteGood() {
        System.out.println("请输入要删除的商品ID:");
        String id = Shop.sc.next();
        Goods goodToDelete = null;

        for (Goods good : Shop.goodList) {
            if (good.getId().equals(id)) {
                goodToDelete = good;
                break;
            }
        }
        if (goodToDelete != null) {
            Shop.goodList.remove(goodToDelete);
            System.out.println("商品删除成功！" + goodToDelete);
        } else {
            System.out.println("未找到商品ID: " + id);
        }
    }

    public void showGood() {
        System.out.println("****当前商品列表如下******");
        for (Goods good : Shop.goodList) {
            System.out.println(good);
        }
    }
//public void showGood() {
//    System.out.println("****按价格从高到低显示当前商品列表如下******");
//    // 对商品列表按照价格从高到低进行排序
//    Collections.sort(Shop.goodList, new Comparator<Goods>() {
//        @Override
//        public int compare(Goods g1, Goods g2) {
//            // 使用 compareTo 方法，进行降序排序
//            return g2.getPrice().compareTo(g1.getPrice());
//        }
//    });
//    // 打印排序后的商品列表
//    for (Goods good : Shop.goodList) {
//        System.out.println(good);
//    }
//}


    public void queryGood() {
        System.out.println("请输入要查询的商品ID:");
        String id = Shop.sc.next();
        Goods foundGood = null;

        for (Goods good : Shop.goodList) {
            if (good.getId().equals(id)) {
                foundGood = good;
                break;
            }
        }

        if (foundGood != null) {
            System.out.println("查询到的商品信息:\n" + foundGood);
        } else {
            System.out.println("未找到商品ID: " + id);
        }
    }
}
