public class Calculation {
    public int heightM;
    public int bmiRaw;
    public int bmiRounded;


        public Calculation(){
            heightM = -1;
            bmiRaw = -1;
            bmiRounded = -1;
        }
        public double getHeigtM(double amount){
        double heightM = amount / 100.0;
         return heightM;
        }
        public double getbmiRaw(double amount){
        double bmiRaw = amount / (heightM * heightM); 
         return bmiRaw;
        }
        public double getbmiRounded(double bmiRaw){
          double bmiRounded = Math.round(bmiRaw * 100.0) / 100.0;
         return bmiRounded;
        }

        public double showbmiRounded(){
            return bmiRounded;
        }

}