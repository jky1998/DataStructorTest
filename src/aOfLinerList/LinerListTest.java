package aOfLinerList;

import java.util.Arrays;

public class LinerListTest {
    public static void main(String[] args) {
        // 新规测试
        LinerList<Integer> list = new LinerList<>();
        // 插入测试
        System.out.println("插入测试：");
        for (int i = 1; i <= 11; i++) {
            list.insert(i);
        }
        for (int i = 0; i <= list.listLength(); i++) {
            list.getElemString(i);
        }
        // 查询测试
        System.out.println("查询测试：");
        System.out.println("1在线性表的第" + list.locateElem(1) + "个位置");
        // 删除测试
        System.out.println("删除测试：");
        list.delete(0);
        int locate = list.locateElem(1);
        if (locate == -1) {
            System.out.println("删除成功");
        } else {
            System.out.println("删除失败");
        }
        // 删除后再插入
        System.out.println("删除后再插入测试：");
        list.insert(1);
        for (int i = 0; i <= list.listLength(); i++) {
            list.getElemString(i);
        }
    }
}
