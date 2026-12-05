class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder str = new StringBuilder();

        while(columnNumber > 0){

            columnNumber--;
             
            char ch = (char) (columnNumber % 26 + 'A');

            columnNumber/= 26;

            str.append(ch);
        }

        str.reverse();

        return str.toString();
    }
}