class Solution {
public:
    string replaceDigits(string s) {
        string res = "";
        for(int i = 0; i < s.size(); i+=2){
            res += s[i];
            if(i + 1 < s.size()){
                res += char(s[i] + s[i + 1] - '0');
            } 
        }
        return res;
    }
};