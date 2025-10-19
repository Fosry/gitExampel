package com.study01;

public class study01 {
    public static int  trap(int[] height) {
        int h = -1;
        int sum = 0 ;
        int sub = 0;
        int step = 0;
        for (int i = 0; i < height.length-1; i++)
        {
            if(height[i] <= height[i+1])
            {
                if(h==-1)
                {
                    h = height[i];
                    continue;
                }
                if(height[i+1]<=h)
                {
                    sum = sum + (height[i+1]*step-sub);
                    sub = sub + (height[i+1]*step-sub) + height[i+1];
                    step +=1;
                }
                else{
                    sum = sum + (h*step-sub);
                    h = height[i+1];
                    sub = 0;
                    step = 0;
                }
            }else{
                step+=1;
                if(height[i]>h)
                {
                    h  = height[i];
                    sub += height[i]-height[i+1];
                }else {
                    sub += height[i]-height[i+1];
                }
            }
        }
        return sum;
    }
}
