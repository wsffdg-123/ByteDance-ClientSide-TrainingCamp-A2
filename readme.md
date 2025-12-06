# **Android 应用开发：登录界面与个人中心界面设计**

## **一、内容简介**

根据课程要求，设计并实现一个包含：

* **登录页面（LoginActivity）**
* **个人中心页面（MainActivity）**

的 Android 应用。

功能点如下：

### **（1）登录页面功能**

* 使用 EditText 输入账号和密码
* 使用 SQLite 预埋用户信息
* 登录时从数据库验证账号与密码
* 登录成功跳转到个人中心
* UI 包含：

  * 微信登录按钮（带图标）
  * Apple 登录按钮（带图标）
* 点击微信/Apple 按钮 → Toast 提示

### **（2）个人中心页面功能**

* 显示圆形头像
* 用户昵称、个性签名从 SharedPreferences 加载
* 整条信息可点击，点击后 Toast 提示
* 可返回登录页或退出应用（可选）

---

## **二、系统设计**

### **2.1 程序结构**

```
app/
 ├── java/com.example.demo
 │     ├── LoginActivity.java
 │     ├── MainActivity.java
 │     ├── DBHelper.java
 │     └── User.java（可选）
 └── res/
       ├── layout/activity_login.xml
       ├── layout/activity_main.xml
       ├── drawable/（头像、图标、shape）
       ├── mipmap/（应用图标）
```

---

## **三、功能实现**

### **3.1 SQLite 预埋账号密码**

应用启动后由 `DBHelper` 创建数据库并预先插入账号：

| 字段       | 内容     |
| -------- | ------ |
| username | admin  |
| password | 123456 |

登录时从 SQLite 查询判断账号密码是否匹配。

### **3.2 登录界面实现**

使用组件：

* EditText（账号、密码）
* Button（登录）
* Button（微信登录、Apple 登录）
* ConstraintLayout 作为整体布局

功能逻辑：

1. 用户输入账号密码
2. 点击登录按钮，调用数据库 `checkUser(username, password)`
3. 成功 → 跳转 MainActivity
4. 失败 → Toast 提示

微信 / Apple 登录仅实现 UI + Toast：

```
点击微信登录
点击Apple登录
```

---

### **3.3 个人中心界面实现**

页面内容包括：

* 圆形头像（使用 `shape.xml` + ImageView）
* 昵称 TextView
* 个性签名 TextView

昵称与签名使用 **SharedPreferences** 存储：

* 第一次进入应用：写入默认值（如“张三”“这个人很懒，什么也没写”）
* 再次进入：从 SharedPreferences 中读取并显示

点击头像 / 名字 / 签名 → 显示 Toast：

```
你点击了头像
你点击了昵称
你点击了签名
```

---

## **四、程序运行截图（示例）**

* 登录页面
![登陆界面](屏幕截图1.png)
* 输入密码错误
![登陆界面](屏幕截图2.png)
* 微信 / Apple 登录按钮
![登陆界面](屏幕截图3.png)
* 登录成功跳转
![登陆界面](屏幕截图4.png)
* 点击头像 / 名字 / 签名后的 Toast 效果
![登陆界面](屏幕截图5.png)
