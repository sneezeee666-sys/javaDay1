/*练习题 2: 数字猜谜游戏

题目要求： 编写一个猜数字游戏程序：

程序预设一个 1-100 之间的随机数（可以使用 int target = (int)(Math.random() * 100) + 1;）

玩家有最多 7 次猜测机会

每次猜测后，程序提示：

        "太大了，再小一点！"

        "太小了，再大一点！"

        "恭喜你，猜对了！总共用了 X 次"

如果 7 次都没猜中，显示"游戏结束，正确答案是 XX"

询问是否继续玩下一局（输入 y/n）

考察知识点：

随机数生成

循环控制（break/continue）

计数器使用

用户交互（Scanner）

布尔标志位

嵌套循环（可选）

参考代码框架：*/

package com.nuist.test;

import java.util.Scanner;

public class GuessNumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean playAgain = true;

        while (playAgain) {
            int X = 0;

            boolean guessRight = false;

            int target = (int) (Math.random() * 100) + 1;
            while (X < 7) {
                X += 1;

                System.out.println("请输入猜测值：");
                int guess = sc.nextInt();
                if (guess == target) {
                    System.out.println("恭喜你，猜对了！总共用了 " + X + "次");
                    guessRight = true;
                    break;
                } else if (guess < target) {
                    System.out.println("太小了，再大一点！");
                } else{
                    System.out.println("太大了，再小一点！");
                }
            }
            if (!guessRight) {
                System.out.println("游戏结束，正确答案是 " + target);
            }
            System.out.println("是否继续玩下一局（输入 y/n）");
            String guessStr = sc.next();


            if (guessStr.equals("n")) {
                playAgain = false;
            }
        }
    }

}

