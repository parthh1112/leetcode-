class Solution {
    public String resultingString(String q) {
        if(q.isEmpty())return "";
        HashSet<String> hash = new HashSet<>();
        char f = 'a', s = 'b';
        while(f != 'z'){
            String add = "";
            add += (char)f ; add += (char)s;
            hash.add(add);
            add = new StringBuilder(add).reverse().toString();            
            hash.add(add);
            f++;s++;
        }
        hash.add("za");
        hash.add("az");
        Stack<Character> a = new Stack<>();
        a.push(q.charAt(0));
        int i = 1;
        while(i < q.length()){
            char add = q.charAt(i);
            char t = a.isEmpty() ? '.' : a.peek();
            String chk = ""; chk += add; chk += t;
            if(hash.contains(chk)){
                a.pop();
            }
            else{
                a.push(add);
            }
            i++;
        }
        StringBuilder sb = new StringBuilder();
        while (!a.isEmpty()) {
            sb.append(a.pop());
        }
        
        return sb.reverse().toString();
    }
}