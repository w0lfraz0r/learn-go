public class CarsAssemble {
            public static final double prdocution_1_to_4_sr = 1.00;
        public static final double prdocution_5_to_8_sr = 0.90;
        public static final double prdocution_9_sr = 0.80;
        public static final double prdocution_10_sr = 0.77; 

    public double productionRatePerHour(int speed) {
        if(speed >= 10){
            return speed*221*prdocution_10_sr;
        }else if(speed>=9){
            return speed*221*prdocution_9_sr;
        }else if(speed>=5){
            return speed*221*prdocution_5_to_8_sr;
        }else if(speed>=1){
            return speed*221*prdocution_1_to_4_sr;
        }
        return 0.0;
    }

    public int workingItemsPerMinute(int speed) {
        return (int)(productionRatePerHour(speed)/60.00);
    }
}
