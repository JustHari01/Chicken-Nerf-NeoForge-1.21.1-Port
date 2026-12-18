package dev.hariporter.chickenerf;

public final class ChickenRulesCheck {
    private static int checks=0;
    private static void check(boolean ok){if(!ok)throw new AssertionError("rule "+checks);checks++;}
    public static void main(String[] args){
        for(int i=-2;i<=12;i++)for(int j=-2;j<=12;j++){
            int a=ChickenRules.lowEggs(i,j),b=ChickenRules.highEggs(i,j);
            check(0<=a&&a<=b&&b<=10);
            check(a==ChickenRules.lowEggs(j,i)&&b==ChickenRules.highEggs(j,i));
        }
        check(ChickenRules.lowEggs(1,3)==1&&ChickenRules.highEggs(1,3)==3);
        check(ChickenRules.chance(.6)==.37499999999999994 || Math.abs(ChickenRules.chance(.6)-.375)<1e-14);
        check(ChickenRules.chance(0)==ChickenRules.chance(.01));
        check(ChickenRules.chance(Double.NaN)==ChickenRules.chance(.6));
        check(ChickenRules.chance(1000)==ChickenRules.chance(100));
        for(int n=0;n<23;n++){
           int limit=n;int[] i={0};
           check(ChickenRules.hatch(.6,()->i[0]++<limit?.1:.9)==n);
           check(i[0]==n+1);
        }
        int[] calls={0};
        check(ChickenRules.hatch(100,()->{calls[0]++;return 0.0;})==256);
        check(calls[0]==256);
        System.out.println("Chicken decisions: "+checks+" assertions");
    }
}
