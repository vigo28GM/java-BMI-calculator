public class Calculation {
    public double heightM;
    public double bmiRaw;
    public double bmiRounded;

      final int MIN_HEIGHT_CM = 50;   // 0.5 m
    final int MAX_HEIGHT_CM = 250;  // 2.5 m
    final int MIN_WEIGHT_KG = 10;   // very light
    final int MAX_WEIGHT_KG = 300;  

        public heightM(){
            heightM = 0;
        }
         public bmiRaw(){
            heightM = 0;
        }
         public bmiRounded(){
            heightM = 0;
        }

        public double getHeigtM(amount){
        double getHeigtM = heightCm / 100.0;
         return getHeigtM;
        }
        public double getbmiRaw(amount){
         double bmiRaw = weightKg / (heightM heightM); 
         return bmiRaw;
        }
        public double getbmiRounded(amount){
          double bmiRounded = Math.round(bmiRaw 100.0) / 100.0;
         return getbmiRounded;
        }

}