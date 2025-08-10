package Basics;

import java.util.Arrays;

public class Bubblesort {
    void selectionSort(int arr[]){
        System.out.println("Selection Sort:");
        for(int i=0;i<arr.length-1;i++) {
            for(int j=i+1;j<arr.length;j++) {
                if(arr[i]>arr[j]) {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    }
        void bubbleSort(int arr[]) {
            System.out.println("Bubble Sort:");
            boolean swap=true;
            while(swap) {
                swap=false;
                for(int i=0;i<arr.length-1;i++) {
                    if(arr[i]>arr[i+1]) {
                        int temp=arr[i];
                        arr[i]=arr[i+1];
                        arr[i+1]=temp;
                        swap=true;
                    }
                }
            }
        }
        public static void main(Stringss[] args) {
            // TODO Auto-generated method stub
            int arr[]= {12,8,20,5,3,7};
            Bubblesort ss=new Bubblesort();
            ss.selectionSort(arr);
            System.out.println(Arrays.toString(arr));
            Bubblesort bs=new Bubblesort();
            bs.bubbleSort(arr);
            System.out.println(Arrays.toString(arr));
    }

}
