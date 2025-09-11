class Calculater{
    public int add(int a , int b){
        return a+b;
    }
}

class caalciTest{
    public static void main(String[] args) {
        Calculater cal = new Calculater();
        System.out.println("result:"+ cal.add(12,23));
    }
}