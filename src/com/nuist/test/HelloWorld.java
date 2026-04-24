/*package com.nuist.test;
// Scanner类的引入
// 除了 java.lang包下的类 所有的java的类 在使用之前  都需要进行import导入


import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {

///*/
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入一个数字：");
//        int num = sc.nextInt();
//        int number = num;
//        int i = 0;
//        while (num > 0) {
//            i += (num % 10) * (num % 10) * (num % 10);
//            num = num / 10;
//        }
//        if (number == i) {
//            System.out.println("这是水仙花数");
//        } else {
//            System.out.println("这不是水仙花数");
//        }
//        2.有一只青蛙 白天爬5米 晚上下降3米

//		现在有一口井高9米 青蛙白天开始往上爬 请问几天可以爬出井？
//        int distance = 9;
//        int day = 0;
//        while (distance >= 0) {
//            day += 1;
//            distance -= 5;
//            if (distance == 0) {
//                break;
//            } else {
//                distance += 3;
//            }
//        }
//        System.out.println(day + "天可以爬出井");
//        3. 已知90分以上为优秀，80以上良好，60以上及格，其他不及格；根据分数打印结果(if else)
//        System.out.println("输入你的分数：");
//        int score = sc.nextInt();
//        if (score > 90) {
//            System.out.println("优秀");
//        } else if (score > 80) {
//            System.out.println("良好");
//        } else if (score > 60) {
//            System.out.println("及格");
//        } else {
//            System.out.println("不及格");
//        }
// 4. 输出以下4*5的矩阵（for）

/*        				1 2 3 4 5

        				2 4 6 8 10

        				3 6 9 12 15

        				4 8 12 16 20
//        for (int a = 1; a <= 4; a++) {
//            String line= """
//                    %d , %d , %d , %d , %d;
//                    """.formatted(a,a*2,a*3,a*4,a*5);
//            System.out.println(line);
//        }
         5.输出9*9口诀*/
//        loop:
//        for (int num_1 = 1; num_1 <= 9;num_1++ ) {
//            for  (int num_2 = 1; num_2 <= 9; num_2++ ) {
//                String theLineOfMultiplication  = """
//                        %d*%d=%d,""".formatted(num_1,num_2,num_1*num_2);
//                if(num_1 <= num_2) {
//                    System.out.print(theLineOfMultiplication);
//                }
//            }
//            System.out.println();
//        }
/*        6.打印出如下图案（菱形）自己意会 QQ这个格式不对 不要较真下面的菱形为啥是歪的

                *

               ***

        	    *****

        	   *******

              *****

               ***

                *
//        String rhombic= """
//                   *
//                  ***
//                 *****
//                *******
//                 *****
//                  ***
//                   *
//                """;
//        System.out.println(rhombic);
//
            7.一球从100米高度自由落下，每次落地后反跳回原高度的一半；再落下，求它在 第10次落地时，

//        	共经过多少米？第10次反弹多高？
        double distancePassed = 0;
        double height = 100;
        for(int numberOfBounces = 1; numberOfBounces <= 10; numberOfBounces++){
            distancePassed += height+(height/2);
            height = height / 2;

        }
        distancePassed-=height;
        System.out.println("共经过：");
        System.out.println(distancePassed);
        System.out.println("第十次反弹高度：");
        System.out.println(height);*/
 /*   }
}*/
// 注释或取消注释 ctrl + /
// 多行注释或者取消多行注释 ctrl + shift + /
// 快速复制 ctrl + d
// 调整代码位置 ctrl + shift + 上/下
// 快速生成main方法 psvm
// 快速生成打印语句 sout
// 快速重写方法 ctrl + o
// 快速打开设置 ctrl + alt + s
// 快速代码排版 ctrl + alt + l
   /* public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入学生1的成绩：");
        int grade1 = Integer.parseInt(sc.nextLine());
        System.out.println("请输入学生2的成绩：");
        int grade2 = Integer.parseInt(sc.nextLine());
        System.out.println("请输入学生3的成绩：");
        int grade3 = Integer.parseInt(sc.nextLine());
        System.out.println("请输入学生4的成绩：");
        int grade4 = Integer.parseInt(sc.nextLine());
        System.out.println("请输入学生5的成绩：");
        int grade5 = Integer.parseInt(sc.nextLine());

        double avgGrade = (double) (grade1 + grade2 + grade3 + grade4 + grade5) / 5;

        int max = grade1;
        int min = grade1;
        if (grade1 > max) {
            max = grade1;
        }
        if (grade2 > max) {
            max = grade2;
        }
        if (grade3 > max) {
            max = grade3;
        }
        if (grade4 > max) {
            max = grade4;
        }
        if (grade5 > max) {
            max = grade5;
        }

        if (grade1 < min) {
            min = grade1;
        }
        if (grade2 < min) {
            min = grade2;
        }
        if (grade3 < min) {
            min = grade3;
        }
        if (grade4 < min) {
            min = grade4;
        }
        if (grade5 < min) {
            min = grade5;
        }

        int numberOfPassingStudents = 0;
        if (grade1 >= 60) {
            numberOfPassingStudents++;
        }
        if (grade2 >= 60) {
            numberOfPassingStudents++;
        }
        if (grade3 >= 60) {
            numberOfPassingStudents++;
        }
        if (grade4 >= 60) {
            numberOfPassingStudents++;
        }
        if (grade5 >= 60) {
            numberOfPassingStudents++;
        }

        String isGreat = "FLAG";
        if (avgGrade >= 80) {
            isGreat ="班级优秀";
        }else if (avgGrade >= 60) {
            isGreat = "班级良好";
        } else {
            isGreat = "班级需要努力";
        }
        String text= """
                平均分为：%.2f,
                最高分为：%d,
                最低分为：%d,
                及格人数为：%d人,
                班级是否优秀？：%s,
                """.formatted(avgGrade,max,min,numberOfPassingStudents,isGreat);
        System.out.println(text);
    }*/
//}


// 变量命名规范
// 1.通过编译要求
// java中的变量名只能使用数字字母和下划线和$，且不能以数字开头
// 2.更好的规范的设计
// 遵循小驼峰命名法 要做到见名知义 全部实用英文单词
// 不要使用拼音 或者拼音首字母缩写 或者中文
// 类名需要使用大驼峰 且java文件名和类名保持一致
//        String man = "laoda";
//        String 曼 = "laoda";
//        int sjzAvgScore = 60;
//        int $_$ = 1;
//        int _____________________ = 1;
//        System.out.println("😃😃😃😃😃😃😃");
// java中的基本数据类型 8种
// 4种整型 byte short int long
// byte 8bit -2^7~2^7-1 -127~128
// short 16bit -2^15~2^15-1 -32,768~32,767
// int 32bit -2^31~2^31-1 -2,147,483,648~2,147,483,647
// long 64bit -2^63~2^63-1
// = 是一个经典的右运算符
// 1 字面量 在java中有默认的数据类型 默认为int类型
// 小类型转大类型 自动完成的 也叫做隐式类型转换 不需要开发人员干预
//        byte b = 1;
//        int a = b;
//        // 大类型转小类型 需要开发人员干预 叫做强制类型转换 有可能会出现数据溢出的情况
//        int c = 128;
//        byte d = (byte)c;
//        System.out.println(d);
//        // 由于字面量默认类型为int  在声明时候是无法存储超过int最大值的数据的
//        // 需要在结尾添加L 告诉编译器 该字面量不使用默认int类型存储 而是使用Long类型
//        long e = 6666666666L;
//        // 整型与整型进行计算 结果永远是整型
//        // 如果进行除法计算 最终结果不会四舍五入 而是去尾
//        System.out.println(10/4);
// 布尔型

// true false
//        int age = 18;
//        if(age >= 18){
//            System.out.println("成年了");
//        }else {
//            System.out.println("小辣条");
//        }

// 诈骗题
//        boolean flag = true;
//        if(flag=false){
//            System.out.println("对的对的");
//        }else {
//            System.out.println("哦不对");
//        }

// 字符型 只能存储一个字符
// ascii 65 A 97 a
// 字符集
// abc 97 98 99
// GBK  2byte
// unicode
// utf-8 英文字符占据1个字节 中文字符占据3个(部分生僻字可能更多)
//        char a = 'm';
//        char b = '曼';
//        char c = 65;
//        char d = '\u5764';
//        char e = '坤';
//        char f = '\u0000';
// 字符串底层使用的是char数组存储的
// 更严谨的说 使用的是byte数组
//        String s = "😊😭😃😞";
//        System.out.println(d==e);
//        System.out.println(f);
//        String s = "丁毅翔";
// 字符串底层用于存储数据的字节数组
//        byte[] bytes = s.getBytes();
//        for (int i = 0; i < bytes.length; i++) {
//            System.out.print(bytes[i] + " ");
//        }

// 浮点型 不建议在实际开发中使用 精度有限 BigDecimal  decimal
//   单精度     float
//   双精度 double
// java中所有的浮点型字面量默认类型为double
// 给float类型的字面量结尾加上f 告诉编译器
// 该字面量不使用默认double类型存储 改为使用float类型
// 浮点型本身在计算机中存储的是约数 涉及到计算的时候 是可能会出现误差的
// 该误差无法避免 在小数位数不多的情况下 可以先进行整数计算 再转换为小数
//        float f = 10.0f;
//        double d = 3.0;
//        System.out.println(f/d);

// float 1位符号位 8位指数位 23位有效位 4byte
// Double 1位符号位 11位指数位 52位有效位 8byte
// 浮点型相对于整型 数据范围更大 但是精度有限
//        System.out.println(Double.MAX_VALUE);
//        System.out.println(Long.MAX_VALUE);

// 类型转换问题
// 2种浮点型 float double
// 1种布尔型 true false
// 1种字符型 char

// 常用运算符
// + - * / % > < >= <=  == !=
// ++ --
//        int i = 1;
//        int a = (i++) + (--i) - (i--) - (++i);
//        //       1        1      1       1
//        //       2        1      0       1
//        System.out.println(i);
//        System.out.println(a);
//        System.out.println(a);
// 与或非
// & &&(短路与)
// | ||(短路或)
// ! 非
//        int a = 1;
//        int b = 2;
//        int c = 3;
/// /        System.out.println((a++>b++) && (c++>a++));
//        System.out.println((a++<b++) || (c++>a++));
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(c);

// 位运算符 >> <<
// 10.11
//        System.out.println(11<<2);
//        System.out.println(11>>2);
// 三元表达式 本身是if else的简写 尽量不要用于多层嵌套(可读性较差)
//        String name = "dyx";
//        String result = name.equals("dyx")?"上岸成功":"成功做牛马";
//        System.out.println(result);

// 根据成绩区分考试结果
//        int grade = 60;
//        // 三元嵌套谨慎使用 代码可读性太差
//        String gradeLevel = (grade >= 90) ? "还可以" : (
//                grade >= 80) ? "优秀" : (
//                grade >= 70) ? "良好" : (
//                grade >= 60) ? "及格" : "不及格";

// 顺序结构 分支结构(if else switch case) 循环结构(for while do while)
//        int a,b,c,d,e,f;
//        a = b = c = d = e = f = 0;
//        String name = "dyx";
//        if (name.equals("dyx")) {
//            System.out.println("我的刀盾");
//        } else if (name.equals("kzt")) {
//            System.out.println("咕咕嘎嘎");
//        } else if (name.equals("sxh")) {
//            System.out.println("八格牙路!");
//        } else {
//            System.out.println("比比labu");
//        }
//
//        String key = "A";
//        switch (key){
//            case "A":
//                System.out.println("A");
//                break;
//            case "B":
//                System.out.println("B");
//                break;
//            default:
//                System.out.println("input error!");
//        }

// 循环
// while
//        int i = 1;
//        int sum = 0;
//        while (i <= 100) {
//            // sum = sum + i
//            // -= /= *= %=
//            sum += i;
//            i++;
//        }

// do while 无论条件是否满足 循环体中的代码至少会执行一次
//        int i = 0;
//        int sum = 0;
//        do {
//            sum += i;
//            i++;
//        } while (i <= 100);
//        System.out.println("求出的和为:" + sum);
//        int sum = 0;
//        int i = 1;
//        for (; i <= 100; i++){
//            sum += i;
//        }
//        System.out.println(i);
//        System.out.println(sum);

// break 直接结束循环
// continue 结束本次循环 进入到下一次循环

// 找到 1-10中所有的偶数
//        for (int i = 1; i < 10; i++) {
//            if (i % 2 == 1) {
//                continue;
//            }
//            System.out.println(i);
//        }
// break 中断循环 通话用于在内层循环中结束外层循环
// 如果有两个数的和等于两个数的积 则打印出来,并且停止循环
//        loop:
//        for (int i = 1; i < 10; i++) {
//            for (int j = 1; j < 10; j++){
//               if (i * j == i + j){
//                   System.out.println(i + " " + j);
//                   break loop;
//               }
//            }
//        }
//
// 字符串拼接 打印 以及jdk新特性 text-block
//        String name = "dyx";
//        int age = 22;
//        int height = 180;
//        char gender = '男';
//        boolean isMarried = false;
//        float weight = 80.0f;
//        // 传统 + 号拼接
//        System.out.println("姓名为:" + name + ", \n 年龄为:" + age +
//                ",\n 身高为:" + height + ", \n 性别为:" + gender + ",\n 婚姻状态:"
//                + isMarried + ", \n 体重为:" + weight);
//        // souf  格式化打印
//        //  %d 表示整型
//        // %f 浮点型
//        // %c 字符型
//        // %b 布尔型
//        // %s 字符串型
//        // %n 换行符
//        System.out.printf("姓名为:%s,\n 年龄为:%d,\n 身高为:%d,\n 性别为:%c,\n 婚姻状态:%b,\n 体重为:%.2f %n",
//                name, age, height, gender, isMarried, weight);
//        // text-block 使用三引号包裹 保留文本中的所有空格和回车
//        String text = """
//                姓名为:%s,
//                年龄为:%d,
//                身高为:%d,
//                性别为:%c,
//                婚姻状态为:%b,
//                体重为:%.2f
//
//                """.formatted(name, age, height, gender, isMarried, weight);
//        System.out.println(text);

// 打印的时候在结尾自动添加换行
// println方法 允许不传递任何参数的 如果不传递参数 则视为只做换行
//        System.out.println(1);
// 该打印方式 结尾是没有换行符,也不能打印空内容,必须提供需要被打印的数据
//        System.out.print(1+"\n");
//        System.out.print(1);
//        System.out.print(2);
//        System.out.print(3);
//        System.out.println();
// 这个叫做格式化打印 可以使用占位符来进行占位,在声明完成之后 通过参数给占位符提供数据
//        System.out.printf("%d %d %d",6,6,6);

// Scanner 键盘输入获取
//        Scanner sc = new Scanner(System.in);
//        System.out.println("请输入你要计算的数字1:");
//        int number1 = Integer.parseInt(sc.nextLine());
//        System.out.println("请输入你要进行的运算符号:");
//        String symbol = sc.nextLine();
//        System.out.println("请输入你要计算的数字2:");
//        int number2 = Integer.parseInt(sc.nextLine());
//        switch (symbol){
//            case "+":
//                System.out.println(number1 + number2);
//                break;
//            case "-":
//                System.out.println(number1 - number2);
//                break;
//            case "*":
//                System.out.println(number1 * number2);
//                break;
//            case "/":
//                System.out.println(number1 / number2);
//                break;
//            default:
//                System.out.println("输入的运算符有误!");
//        }

/*        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个分数");
        int score1 = sc.nextInt();
        System.out.println("请输入第二个分数");
        int score2 = sc.nextInt();
        System.out.println("请输入第三个分数");
        int score3 = sc.nextInt();
        System.out.println("请输入第四个分数");
        int score4 = sc.nextInt();
        System.out.println("请输入第五个分数");
        int score5 = sc.nextInt();
        int maxScore = score1;
        int minScore = score1;
        int passedCount = 0;
        int sumScore = score1 + score2 + score3 + score4 + score5;
        double averageScore = sumScore / 5.0;
        if (score2 > maxScore) {
            maxScore = score2;
        }
        if (score3 > maxScore) {
            maxScore = score3;
        }
        if (score4 > maxScore) {
            maxScore = score4;
        }
        if (score5 > maxScore) {
            maxScore = score5;
        }
        if (score2 < minScore) {
            minScore = score2;
        }
        if (score3 < minScore) {
            minScore = score3;
        }
        if (score4 < minScore) {
            minScore = score4;
        }
        if (score5 < minScore) {
            minScore = score5;
        }
        if (score1 >= 60) {
            passedCount++;
        }
        if (score2 >= 60) {
            passedCount++;
        }
        if (score3 >= 60) {
            passedCount++;
        }
        if (score4 >= 60) {
            passedCount++;
        }
        if (score5 >= 60) {
            passedCount++;
        }
        String classComment = averageScore >= 80 ? "优秀" : averageScore >= 60 ? "班级良好" : "仍需努力";
        String result = """
                最高分为:%d,
                最低分为:%d,
                及格人数:%d,
                班级情况评价:%s
                """.formatted(maxScore, minScore, passedCount, classComment);
        System.out.println(result);
    }
}*/

