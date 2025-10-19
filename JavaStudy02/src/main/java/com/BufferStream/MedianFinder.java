package com.BufferStream;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MedianFinder {
    Map<Integer,Boolean> map;
    public boolean canJump(int[] nums) {
        map = new HashMap<>();
        int len = nums.length;
        if(len==0)
        {
            return false;
        }
        return can(nums,0,len);
    }
    public boolean can(int[] nums,int i,int len)
    {

        if(i>=len)
        {
            return false;
        }
        if(nums[i]==0&&i!=len-1)
        {
            map.put(i,false);
            return false;
        }
        if(i==len-1)
        {
            return true;
        }
        if(map.containsKey(i))
        {
            return map.get(i);
        }
        int step = nums[i];
        boolean canb = false;
        for(int s = 1;s<=step;s++)
        {
            if(can(nums,i+s,len))
            {
                canb=true;
                break;
            }
        }
        map.put(i,canb);
        return canb;
    }
}
