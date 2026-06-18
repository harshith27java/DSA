class Solution {
    public double angleClock(int hour, int minutes) {
        double minAng=6.0 * minutes;
        double hrAng=30.0 * (hour % 12) + 0.5 * minutes;
        double diff= Math.abs(hrAng - minAng);
        return Math.min(diff,360.0-diff);
    }
}