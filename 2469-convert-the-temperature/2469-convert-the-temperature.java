class Solution {
    public double[] convertTemperature(double celsius) {
        double kel = Double.parseDouble(String.format("%.5f",celsius+273.15));
        double fah = Double.parseDouble(String.format("%.5f",celsius*1.80+32.00));
        return new double[]{kel,fah};
    }
}