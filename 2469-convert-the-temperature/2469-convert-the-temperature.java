class Solution {
    public double[] convertTemperature(double celsius) {
        double kelvin=celsius+273.15;
        double farenhite=celsius*1.80+32;
        double[] ans=new double[2];
        ans[0]=kelvin;
        ans[1]=farenhite;
        return ans;
    }
}