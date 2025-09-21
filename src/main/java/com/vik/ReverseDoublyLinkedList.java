package com.vik;

public class ReverseDoublyLinkedList {
    public static void main(String[] args) {
       DoublyLL<String> dll = new DoublyLL<>();
       dll.reverse();
    }
}

class DoublyLL<T>{
   Node<T> head;

   Node<T> reverse(){
      Node<T> temp = head;
      while(temp.next.next != null ){
          temp = temp.next;
      }
      head = temp;
      return head;
   }

}

class Node<T>{
    Node<T> prev;
    T data;
    Node<T> next;
    //contructors
}
