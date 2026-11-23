package LeetCodeProblems;

public class Maximum69Number {
    public int max69num(int num){
        char[] numberString = String.valueOf(num).toCharArray();
        for(int i =0; i<numberString.length; i++){
            if(numberString[i] == '6'){
                numberString[i] = '9';
                break;
            }
        }
        return Integer.parseInt(new String(numberString));
    }
    public static void main(String[] args){
        Maximum69Number maximum69Number = new Maximum69Number();
        int num = 9669;
        int result = maximum69Number.max69num(num);
        System.out.println(result);
    }
}
