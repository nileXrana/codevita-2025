#include <iostream>
#include <vector>
#include <string>
#include <map>
#include <set>
#include <algorithm>
#include <sstream>
#include <climits>
using namespace std;

int countShifts(vector<char>& items, string order, vector<int>& fixedPos) {
    int n = items.size();
    
    // Count occurrences of each character
    map<char, int> count;
    for (char c : items) {
        count[c]++;
    }
    
    // Create target arrangement based on the order
    vector<char> target;
    for (char c : order) {
        for (int i = 0; i < count[c]; i++) {
            target.push_back(c);
        }
    }
    
    // Check if fixed positions are compatible with this ordering
    for (int pos : fixedPos) {
        if (items[pos] != target[pos]) {
            return INT_MAX; // Not possible with this ordering
        }
    }
    
    // Find minimum shifts needed
    // The idea: items that are already in correct position relative to target don't need to move
    // We find the longest increasing subsequence of positions that map correctly
    
    // Assign each item in 'items' to a position in 'target'
    map<char, int> nextIndex;
    for (char c : order) {
        nextIndex[c] = 0;
    }
    
    // Calculate starting positions for each character in target
    map<char, int> startPos;
    int pos = 0;
    for (char c : order) {
        startPos[c] = pos;
        pos += count[c];
    }
    
    // Map each item to its target position
    vector<int> mapping(n);
    for (int i = 0; i < n; i++) {
        char c = items[i];
        mapping[i] = startPos[c] + nextIndex[c];
        nextIndex[c]++;
    }
    
    // Find LIS (Longest Increasing Subsequence) in mapping
    // Items in LIS don't need to be moved
    vector<int> lis;
    for (int i = 0; i < n; i++) {
        auto it = lower_bound(lis.begin(), lis.end(), mapping[i]);
        if (it == lis.end()) {
            lis.push_back(mapping[i]);
        } else {
            *it = mapping[i];
        }
    }
    
    // Minimum shifts = total items - items that don't need to move
    return n - (int)lis.size();
}

int main() {
    int n;
    cin >> n;
    
    vector<char> items(n);
    for (int i = 0; i < n; i++) {
        cin >> items[i];
    }
    
    vector<int> fixedPos;
    string line;
    getline(cin, line); // consume newline
    getline(cin, line);
    
    if (!line.empty()) {
        stringstream ss(line);
        int pos;
        while (ss >> pos) {
            fixedPos.push_back(pos - 1); // Convert to 0-based
        }
    }
    
    // Try all 6 permutations of A, B, C
    vector<string> orders = {"ABC", "ACB", "BAC", "BCA", "CAB", "CBA"};
    
    int minShifts = INT_MAX;
    
    for (string order : orders) {
        int shifts = countShifts(items, order, fixedPos);
        minShifts = min(minShifts, shifts);
    }
    
    if (minShifts == INT_MAX) {
        cout << "Impossible" << endl;
    } else {
        cout << minShifts << endl;
    }
    
    return 0;
}
