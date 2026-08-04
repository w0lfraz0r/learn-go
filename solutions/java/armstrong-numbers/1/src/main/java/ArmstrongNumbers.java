class ArmstrongNumbers {

    boolean isArmstrongNumber(int numberToCheck) {
        if (numberToCheck == 0) return true;
        int sum = 0;
        int val = numberToCheck;
        int unit;
        int power = (int) Math.log10(numberToCheck) + 1;

        do {
            unit = val % 10;
            sum += (int) Math.pow(unit, power);
            val /= 10;
        } while (val != 0);

        return sum == numberToCheck;
    }

}