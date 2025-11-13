#include <iostream>
#include <vector>
#include <string>
#include <algorithm>
#include <sstream>

using namespace std;

int main() {
    int n;
    cin >> n;
    cin.ignore();
    string s;
    getline(cin, s);
    string s_clean;
    for (char c : s) {
        if (c != ' ') s_clean += c;
    }
    s = s_clean;
    
    string fixed_line;
    getline(cin, fixed_line);
    vector<int> fixed;
    istringstream iss(fixed_line);
    int num;
    while (iss >> num) {
        fixed.push_back(num - 1);
    }
    
    int countA = 0, countB = 0, countC = 0;
    for (char c : s) {
        if (c == 'A') countA++;
        else if (c == 'B') countB++;
        else if (c == 'C') countC++;
    }
    
    vector<string> orders = {"ABC", "ACB", "BAC", "BCA", "CAB", "CBA"};
    int min_moves = 1000;
    
    for (string order : orders) {
        int value[256] = {0};
        value[order[0]] = 0;
        value[order[1]] = 1;
        value[order[2]] = 2;
        
        bool valid = true;
        for (int i : fixed) {
            int target_val;
            if (i < countA) target_val = 0;
            else if (i < countA + countB) target_val = 1;
            else target_val = 2;
            
            if (value[s[i]] != target_val) {
                valid = false;
                break;
            }
        }
        if (!valid) continue;
        
        int a = 0, b = 0, c = 0;
        for (char ch : s) {
            int v = value[ch];
            if (v == 0) {
                a++;
            } else if (v == 1) {
                b = max(a, b) + 1;
            } else {
                c = max(max(a, b), c) + 1;
            }
        }
        int L = max(max(a, b), c);
        int moves = n - L;
        if (moves < min_moves) min_moves = moves;
    }
    
    if (min_moves == 1000) {
        cout << "Impossible";
    } else {
        cout << min_moves;
    }
    
    return 0;
}