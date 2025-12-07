package com.qst;

import java.io.*;
import java.math.BigDecimal;
import java.util.*;

public class User implements Serializable { // 使 User 可序列化
    private static final long serialVersionUID = 1L; // 为了保证序列化的兼容性
    private String username; // 修正用户名拼写
    private String password;
    private boolean isLogin;

    public User() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String name) {
        this.username = name; // 修正方法名
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isLogin() {
        return isLogin;
    }

    public void setLogin(boolean login) {
        isLogin = login;
    }

    public void reg() {
        String username;
        System.out.println("欢迎注册");

        while (true) {
            System.out.println("输入用户名");
            username = Shop.sc.next();
            boolean aiReg = false;
            for (User user : Shop.userList) {
                if (username.equals(user.username)) {
                    System.out.println("用户已注册");
                    aiReg = true;
                    break;
                } else {
                    aiReg = false;
                }
            }
            if (!aiReg) {
                break;
            }
        }

        while (true) {
            System.out.println("输入密码");
            String password = Shop.sc.next();

            System.out.println("再次输入密码");
            String repassword = Shop.sc.next();

            if (password.equals(repassword)) {
                User user = new User();
                user.setUsername(username);
                user.setPassword(password);
//                System.out.println("请输入性别 (男/女)：");
//                String gender = Shop.sc.next();
//                user.setGender(gender);
                Shop.userList.add(user);
                saveUsers(); // 保存用户信息
                break;
            } else {
                System.out.println("密码不一致");
            }
        }
    }

    public void login() { // 修正方法名
        System.out.println("欢迎用户登录");
        boolean loginResult = false;
        while (true) {
            System.out.println("请输入用户名");
            String login_username = Shop.sc.next();
            System.out.println("请输入密码");
            String login_password = Shop.sc.next();
            for (User user : Shop.userList) {
                if (login_username.equals(user.getUsername()) && login_password.equals(user.getPassword())) {
                    System.out.println("登陆成功");
                    this.setLogin(true);
                    loginResult = true;
                    break;
                }
            }
            if (loginResult) {
                break;
            } else {
                System.out.println("登录失败，请重新登陆");
            }
        }
    }

    // 保存用户信息到文件
    public void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("C:\\Users\\chuyu\\IdeaProjects\\java_test\\src\\main\\java\\com\\qst\\user.txt"))) {
            oos.writeObject(Shop.userList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 从文件加载用户信息
    public void loadUsers() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("C:\\Users\\chuyu\\IdeaProjects\\java_test\\src\\main\\java\\com\\qst\\user.txt"))) {
            Shop.userList = (List<User>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void buy() {
        while (true) {
            System.out.println("请选择商品编号");
            String id = Shop.sc.next();
            Goods shopGood = this.findGoodByID(id);

            if (shopGood == null) {
                System.out.println("未找到该商品，请重试。");
                continue;
            }

            System.out.println("你将要购买的物品信息如下：");
            System.out.println(shopGood);
            System.out.println("输入购买的数量");
            int quantity = Shop.sc.nextInt();


            // 创建购物车中的商品对象
            Goods myGood = shopGood.clone();
            myGood.setStock(quantity);

            // 添加到购物车
            Shop.myGoodList.add(myGood);

            // 减少商品库存
            shopGood.reduceStock(quantity);

            System.out.println("商品已添加到购物车。");
            System.out.println("是否继续购买？Y/N");
            String choice = Shop.sc.next();
            choice = choice.toUpperCase();
            if (choice.equals("N")) {
                break;
            }
        }

        this.showMyGoodList();  // 展示购物车内容
    }


//public void buy() {
//        while (true) {
//            System.out.println("请选择商品编号");
//            String id = Shop.sc.next();
//            System.out.println("你将要购买的物品信息如下：");
//            Goods shopGood = this.findGoodByID(id);
//            System.out.println(shopGood);
//            System.out.println("输入购买的数量");
//            int stock = Shop.sc.nextInt();
//            Goods myGood = shopGood.clone();
//            myGood.setStock(stock);
//            Shop.myGoodList.add(myGood);
//            System.out.println("是否继续购买？Y/N");
//            String choice = Shop.sc.next();
//            if (choice.equalsIgnoreCase("N")) {
//                break;
//            }
//        }
//        this.showMyGoodList();
//    }

    public Goods findGoodByID(String id) {
        for (Goods good : Shop.goodList) {
            if (good.getId().equals(id)) {
                return good;
            }
        }
        return null; // 如果没有找到，返回null
    }

    public void showMyGoodList() {
        System.out.println("****您购买的商品如下：******");
        BigDecimal total = new BigDecimal("0");
        for (Goods good : Shop.myGoodList) {
            System.out.println(good);
            total = total.add(good.getPrice().multiply(new BigDecimal(good.getStock())));
        }
        System.out.println(":)您当前的消费总金额为" + total);
    }

    public void showGoods() {
        System.out.println("****当前商城商品如下******");
        for (Goods good : Shop.goodList) {
            System.out.println(good);
        }
    }


    public void clearCart() {
        Shop.myGoodList.clear(); // 清空购物车
        System.out.println("购物车已清空。");
    }
}

