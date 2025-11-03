package aOfLinerList;

import java.util.Arrays;
import java.util.Objects;

/**
 * 线性表实践
 */
public class LinerList<E> {

    // 存放元素的数组
    private Object[] data;
    // 当前元素数量
    private int size;

    /**
     * 初始化一个空的线性表
     */
    public LinerList() {
        data = new Object[10];
        size = 0;
    }

    /**
     * 若线性表为空，返回true，否则返回false
     */
    public boolean isEmpty() {
//        if (size == 0) {
//            return true;
//        } else {
//            return false;
//        }
        return size == 0;
    }

    /**
     * 将线性表清空
     */
    public void clearList() {
        // data = new Object[10];
        // clearList() 方法在清空列表时重置了 data 数组。你可以考虑使用更有效的方式，避免重新分配数组。
        Arrays.fill(data, 0, size, null); // 用null填充数组
        size = 0;
    }

    /**
     * 将线性表L中的第i个位置元素值返回
     */
    public E getElem(int i) {
        if (i >= size || i < 0) {
            throw new IndexOutOfBoundsException("索引越界");
        }
        return (E) data[i];
    }
    public void getElemString(int i) {
        if (i >= size) {
            System.out.println("该值不存在");
        } else {
            System.out.println("第" + (i+1) + "个值是：" + data[i]);
        }
    }

    /**
     * 在线性表L中查找与给定值e相等的元素
     * 如果查找成功，返回该元素在表中序号表示成功
     * 否则，返回-1表示失败
     */
    public int locateElem(E e) {
        int locate = -1;
        for (int i = 0; i < size; i++) {
            if (Objects.equals(e, data[i])) {
                locate = i;
                break;
            }
        }
        return locate;
    }

    /**
     * 在线性表L中插入新元素e
     */
    public void insert(E e) {
        // 判断数组长度是否需要扩张
        if (size == data.length) {
            grow();
        }
        data[size++] = e;
    }

    /**
     * 给线性表扩容
     */
    private void grow() {
        int growLength = data.length * 2;
        Object[] growData = new Object[growLength];
        System.arraycopy(data, 0, growData, 0, size);
        data = growData;
    }

    /**
     * 删除线性表中第i个位置的元素
     */
    public void delete(int i) {
        for (; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
    }

    /**
     * 返回线性表L的元素个数
     */
    public int listLength() {
        return size;
    }
}
