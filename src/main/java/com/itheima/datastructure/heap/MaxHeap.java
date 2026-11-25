package com.itheima.datastructure.heap;

import java.util.Arrays;

/*
 * 最大堆
 */
public class MaxHeap {
    int[] array;
    int size = 0;

    public MaxHeap(int capacity) {
        this.array = new int[capacity];
    }

    /**
     * 获取堆顶元素
     *
     * @return 堆顶元素
     */
    public int peek() {
        return array[0];
    }

    /**
     * 删除堆顶元素
     *
     * @return 堆顶元素
     */
    public int poll() {
        int top = array[0];
        swap(0, size - 1);
        size--;
        down(0);
        return top;
    }

    /***
     * 删除指定索引处的元素
     * @param index
     * @return
     */
    public int poll(int index) {
        int value = array[index];
        swap(index, size - 1);
        size--;
        down(index);
        return value;
    }

    /***
     * 替换堆顶元素
     * @param replaced
     */
    public void replace(int replaced) {
        array[0] = replaced;
        down(0);
    }

    /***
     * 插入元素
     * @param offered
     * @return
     */
    public boolean offer(int offered) {
        if (size == array.length) {
            return false;
        }
        up(offered);
        size++;
        return true;
    }

    // 将offered索引处的元素上浮，与父交换，直至没有父或父没他大
    private void up(int offered) {
        int child = size;
        while (child > 0) {
            int parent = (child - 1) / 2;
            if (offered > array[parent]) {
                array[child] = array[parent];
            } else {
                break;
            }
            child = parent;
        }
        array[child] = offered;
    }

    public MaxHeap(int[] array) {
        this.array = array;
        this.size = array.length;
        heapify();
    }


    //     建堆
    private void heapify() {
        //     找到最后一个非叶子节点的索引
        for (int i = size / 2 - 1; i >= 0; i--) {
            down(i);
        }
    }

    // 将parent索引处的元素下潜，与两个孩子较大者交换，直至没有孩子或孩子没他大
    private void down(int parent) {
        int left = parent * 2 + 1;
        int right = parent * 2 + 2;
        int max = parent;
        if (left < size && array[left] > array[max]) {
            max = left;
        }
        if (right < size && array[right] > array[max]) {
            max = right;
        }
        if (max != parent) {
            swap(parent, max);
            down(max);
        }
    }

    //     交换两个索引处的元素
    private void swap(int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 7};
        MaxHeap heap = new MaxHeap(array);
        System.out.println(Arrays.toString(heap.array));


        while (heap.size > 1) {
            heap.swap(0, heap.size - 1);
            heap.size--;
            heap.down(0);
        }

        System.out.println(Arrays.toString(heap.array));
        
    }

}
