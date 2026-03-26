import java.util.ArrayList;
import java.util.Scanner;

// 学生类
class Student {
    private String id;    // 学号
    private String name;  // 姓名
    private int score;    // 成绩

    public Student(String id, String name, int score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}

// 主类：学生管理系统
public class StudentManager {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== 学生成绩管理系统 =====");
            System.out.println("1. 添加学生");
            System.out.println("2. 查看所有学生");
            System.out.println("3. 根据学号查询学生");
            System.out.println("4. 删除学生");
            System.out.println("5. 退出系统");
            System.out.print("请输入你的选择：");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                // 添加学生
                System.out.print("请输入学号：");
                String id = sc.nextLine();
                System.out.print("请输入姓名：");
                String name = sc.nextLine();
                System.out.print("请输入成绩：");
                int score = sc.nextInt();
                sc.nextLine();

                list.add(new Student(id, name, score));
                System.out.println("添加成功！\n");
            } else if (choice == 2) {
                // 查看所有学生
                System.out.println("\n学号\t姓名\t成绩");
                for (Student s : list) {
                    System.out.println(s.getId() + "\t" + s.getName() + "\t" + s.getScore());
                }
                System.out.println();
            } else if (choice == 3) {
                // 按学号查询
                System.out.print("请输入要查询的学号：");
                String id = sc.nextLine();
                boolean found = false;
                for (Student s : list) {
                    if (s.getId().equals(id)) {
                        System.out.println("找到：" + s.getName() + "，成绩：" + s.getScore());
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("未找到该学生\n");
            } else if (choice == 4) {
                // 删除学生
                System.out.print("请输入要删除的学号：");
                String id = sc.nextLine();
                boolean exist = false;
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).getId().equals(id)) {
                        list.remove(i);
                        exist = true;
                        System.out.println("删除成功！\n");
                        break;
                    }
                }
                if (!exist) System.out.println("无此学生\n");
            } else if (choice == 5) {
                System.out.println("退出系统，再见！");
                break;
            }
        }
    }
}

