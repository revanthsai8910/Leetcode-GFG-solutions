class Solution {
    public int reverse(int x) {
        boolean xneg = false;
        if(x<0)
        {
            xneg = true;
            x = x*-1;
        }
        long reverse = 0;
        while(x>0)
        {
            reverse = reverse*10 + x%10;
            x = x/10;
        }
        if(xneg)
        {
            reverse = reverse*-1;
        }
        if(reverse>=Integer.MIN_VALUE && reverse<=Integer.MAX_VALUE)
            return (int)reverse;
        return 0;
    }
}