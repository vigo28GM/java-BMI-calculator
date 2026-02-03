public class Calculation {
    public double heightM;
    public double bmiRaw;
    public double bmiRounded;


        public Calculation(){
          double  heightM = 0.0;
           double bmiRaw = 0.0;
           double bmiRounded = 0.0;
        }
        public double getHeigtM(double amount){
        heightM = (amount / 100);
         return heightM;
        }
        public double getbmiRaw(double amount){
         bmiRaw = (amount / (heightM * heightM)); 
         return bmiRaw;
        }
        public double getbmiRounded(double bmiRaw){
         bmiRounded = (Math.round(bmiRaw * 100.0) / 100.0);
         return bmiRounded;
        }

        public double showbmiRounded(){
            return bmiRounded;
        }
        
        public double showgetHeigtM(){
            return heightM;
        }

         public double showbmiRaw(){
            return bmiRaw;
        }
}