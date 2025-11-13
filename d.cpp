#include <bits/stdc++.h>
using namespace std;

int main() {
    int n;
    cin >> n;
    cin.ignore();

    string ak;
    getline(cin, ak);

    string bk;
    for (char c : ak) if (c != ' ') bk += c;
    ak = bk;

    string ck;
    getline(cin, ck);
    istringstream ss(ck);
    vector<int> fx;
    int t;
    while (ss >> t) fx.push_back(t - 1);

    int a = 0, b = 0, c = 0;
    for (char x : ak) {
        if (x == 'A') a++;
        else if (x == 'B') b++;
        else c++;
    }

    vector<string> ord = {"ABC","ACB","BAC","BCA","CAB","CBA"};
    int ans = 1000;

    for (auto &ox : ord) {
        int val[256] = {0};
        val[ox[0]] = 0;
        val[ox[1]] = 1;
        val[ox[2]] = 2;

        bool ok = true;
        for (int i : fx) {
            int need = (i < a) ? 0 : (i < a + b ? 1 : 2);
            if (val[ak[i]] != need) { ok = false; break; }
        }
        if (!ok) continue;

        int x = 0, y = 0, z = 0;
        for (char ch : ak) {
            int v = val[ch];
            if (v == 0) x++;
            else if (v == 1) y = max(x, y) + 1;
            else z = max({x, y, z}) + 1;
        }

        int L = max({x, y, z});
        ans = min(ans, n - L);
    }

    if (ans == 1000) cout << "Impossible";
    else cout << ans;

    return 0;
}
