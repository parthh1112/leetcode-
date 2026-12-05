#include <string>
#include <unordered_set>
#include <stack>
#include <algorithm>

using namespace std;

class Solution {
public:
    string resultingString(string q) {
        if (q.empty()) return "";
        
        unordered_set<string> hash;
        char f = 'a', s = 'b';
        
        while (f != 'z') {
            string add = "";
            add += f;
            add += s;
            hash.insert(add);
            
            reverse(add.begin(), add.end());
            hash.insert(add);
            
            f++;
            s++;
        }
        hash.insert("za");
        hash.insert("az");
        
        stack<char> a;
        a.push(q[0]);
        
        int i = 1;
        while (i < q.length()) {
            char add = q[i];
            char t = a.empty() ? '.' : a.top();
            
            string chk = "";
            chk += add;
            chk += t;
            
            if (hash.count(chk)) {
                a.pop();
            } else {
                a.push(add);
            }
            i++;
        }
        
        q = "";
        while (!a.empty()) {
            q += a.top();
            a.pop();
        }
        
        reverse(q.begin(), q.end());
        return q;
    }
};
