#include <bits/stdc++.h>
using namespace std;

using Matrix = vector<vector<char>>;

Matrix nil(Matrix ak) {
    int u = ak.size(), v = ak[0].size();
    for (int bk = 0; bk < v; bk++) {
        int ck = u - 1;
        for (int dk = u - 1; dk >= 0; dk--) {
            if (ak[dk][bk] == '*') {
                ak[ck][bk] = '*';
                if (ck != dk) ak[dk][bk] = '.';
                ck--;
            }
        }
        for (int dk = ck; dk >= 0; dk--) ak[dk][bk] = '.';
    }
    return ak;
}

Matrix rox(const Matrix &ak) {
    int u = ak.size(), v = ak[0].size();
    Matrix out(v, vector<char>(u));
    for (int i = 0; i < u; i++)
        for (int j = 0; j < v; j++)
            out[j][u - 1 - i] = ak[i][j];
    return out;
}

Matrix sok(const Matrix &ak) {
    int u = ak.size(), v = ak[0].size();
    Matrix out(v, vector<char>(u));
    for (int i = 0; i < u; i++)
        for (int j = 0; j < v; j++)
            out[v - 1 - j][i] = ak[i][j];
    return out;
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int p, q;
    if (!(cin >> p >> q)) return 0;

    Matrix ak(p, vector<char>(q));
    for (int i = 0; i < p; i++)
        for (int j = 0; j < q; j++)
            cin >> ak[i][j];

    ak = nil(ak);

    int w;
    cin >> w;
    while (w--) {
        string op;
        cin >> op;
        ak = (op == "right") ? rox(ak) : sok(ak);
        ak = nil(ak);
    }

    int u = ak.size(), v = ak[0].size();
    for (int i = 0; i < u; i++) {
        for (int j = 0; j < v; j++) {
            cout << ak[i][j];
            if (j + 1 < v) cout << ' ';
        }
        if (i + 1 < u) cout << '\n';
    }
    return 0;
}
