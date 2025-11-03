package cOfStack;

import java.util.EmptyStackException;

public class ArrayStack {
    // 用数组保存栈元素
    private int[] data;
    // 栈顶指针
    private int top;
    // 栈的容量
    private int capacity;

    /**
     * 初始化
     * @param capacity 栈容量
     */
    public ArrayStack(int capacity) {
        this.capacity = capacity;
        data = new int[capacity];
        top = 0;
    }

    /**
     * 入栈
     * @param elem 插入的新元素
     */
    public void push(int elem) {
        if (isFull()) {
            throw new IllegalStateException("Stack is full");
        }
        data[top] = elem;
        top++;
    }

    /**
     * 出栈
     * @return 删除的元素
     */
    public int pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        top--;
        return data[top];
    }

    /**
     * 返回栈顶的元素，但不删除它
     * @return
     */
    public int peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return data[top - 1];
    }

    /**
     * 查看当前栈元素数量
     * @return top
     */
    public int size() {
        return top;
    }

    /**
     * 清空栈
     */
    public void clear() {
        top = 0;
    }

    /**
     * 是否为空
     * @return
     */
    public boolean isEmpty() {
        return top == 0;
    }

    /**
     * 是否已满
     * @return
     */
    public boolean isFull() {
        return top == capacity;
    }
}
