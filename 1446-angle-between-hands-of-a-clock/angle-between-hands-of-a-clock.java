class Solution {
    public double angleClock(int hour, int minutes) {
        double minuteAngle=minutes*6;
        double hourAngle=(hour*30)+(minutes*0.5);
        double Angle=Math.abs(hourAngle-minuteAngle);
        double ComplementaryAngle=360-Angle;
        return Math.min(Angle,ComplementaryAngle);
        
        
    }
}