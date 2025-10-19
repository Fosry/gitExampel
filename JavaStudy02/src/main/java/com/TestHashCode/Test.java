package com.TestHashCode;

import java.util.*;
import java.util.stream.Collectors;

public class Test {
    static Map<Integer,Integer> map;
    public static void main(String[] args) {
//        List<List<Integer>> re = permute(new int[]{1,2,3});

        int[] re = topKFrequent(new int[]{1,1,1,2,2,3},2);


    }

    public static int[] topKFrequent(int[] nums, int k) {
        map = new HashMap<>();
        int len = nums.length;
        if(len==0)
        {
            return new int[0];
        }
        int[] re = new int[k];

        for(int i=0;i<len;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int[] numsNew = new int[map.size()];
        List<Integer> numlist= new ArrayList<>(map.keySet());
        for(int i=0;i<numlist.size();i++)
        {
            numsNew[i] = numlist.get(i);
        }

        for(int i = numsNew.length;i>=0;i--)
        {
            adjustHeap(numsNew,i,len);
        }
        for(int i=1;i<=k;i++)
        {
            re[i-1] = numsNew[0];
            Swap(numsNew,0,len-i);
            adjustHeap(numsNew,0,len-i);
        }
        return re;
    }

    public static void adjustHeap(int[] nums,int root,int size)
    {
        int l = root*2+1;
        int r = root*2+2;
        int largest = root;
        if(l<size&&map.get(nums[l])>map.get(nums[largest]))
        {
            largest = l;
        }
        if(r<size&&map.get(nums[r])>map.get(nums[largest]))
        {
            largest = r;
        }
        if(largest!=root)
        {
            Swap(nums,root,largest);
            adjustHeap(nums,largest,size);
        }
    }
    public static void Swap(int[] nums,int i,int j)
    {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
