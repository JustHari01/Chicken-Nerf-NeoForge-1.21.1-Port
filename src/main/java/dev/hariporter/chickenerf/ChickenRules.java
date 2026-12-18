package dev.hariporter.chickenerf;

import java.util.function.DoubleSupplier;

public final class ChickenRules {
    public static final int HARD_HATCH_CAP=256;
    private ChickenRules(){}
    public static int lowEggs(int a,int b){return Math.min(Math.clamp(a,0,10),Math.clamp(b,0,10));}
    public static int highEggs(int a,int b){return Math.max(Math.clamp(a,0,10),Math.clamp(b,0,10));}
    public static double chance(double requested){
        double mean=Double.isFinite(requested)?Math.clamp(requested,.01,100.0):.6;
        return mean/(mean+1);
    }
    public static int hatch(double requested,DoubleSupplier rng){
        double p=chance(requested); int count=0;
        while(count<HARD_HATCH_CAP && rng.getAsDouble()<p)count++;
        return count;
    }
}
