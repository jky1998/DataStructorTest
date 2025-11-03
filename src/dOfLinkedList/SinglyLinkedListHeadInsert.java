package dOfLinkedList;

/**
 * 单链表（头插法）
 */
public class SinglyLinkedListHeadInsert {
    // head指针
    private Node head;

    /**
     * 在头部插入
     * @param val
     */
    public void addFirst(int val) {
        Node node = new Node(val);
        if (head != null) {
            node.setNext(head);
        }
        head = node;
    }

    /**
     * 打印链表
     * @return 链表值的字符串
     */
    public String printList() {
        if (head == null) {
            return "当前链表为空！！";
        }
        StringBuilder printStr = new StringBuilder();
        Node printNode = head;
        while (printNode != null) {
            printStr.append(printNode.getData()).append(" -> ");
            printNode = printNode.getNext();
        }
        printStr.append("null") ;
        return printStr.toString();
    }

    public static void main(String[] args) {
        SinglyLinkedListHeadInsert singlyList = new SinglyLinkedListHeadInsert();
        singlyList.addFirst(1);
        singlyList.addFirst(2);
        singlyList.addFirst(3);
        System.out.println(singlyList.printList());
    }
}
