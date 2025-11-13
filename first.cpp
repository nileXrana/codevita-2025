#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int ak, bk;
    cin >> ak >> bk;
    vector<vector<char>> ck(ak, vector<char>(bk));
    for (int i = 0; i < ak; i++) {
        for (int j = 0; j < bk; j++) cin >> ck[i][j];
    }

    vector<pair<int, int>> nil;
    map<pair<int, int>, int> rox;
    int zx = 0;

    for (int i = 0; i < ak; i++) {
        for (int j = 0; j < bk; j++) {
            if (ck[i][j] == 'C') {
                rox[{i, j}] = zx++;
                nil.push_back({i, j});
            }
        }
    }

    int uy = nil.size();
    vector<vector<int>> pq(uy);

    auto add_edge = [&](int u, int v) {
        pq[u].push_back(v);
        pq[v].push_back(u);
    };

    for (int ii = 0; ii < uy; ii++) {
        auto [x, y] = nil[ii];
        int dirs[2][2] = {{0, 1}, {1, 0}};
        for (int d = 0; d < 2; d++) {
            int nx = x + dirs[d][0], ny = y + dirs[d][1];
            if (nx >= 0 && nx < ak && ny >= 0 && ny < bk && ck[nx][ny] == 'C') {
                auto it = rox.find({nx, ny});
                if (it != rox.end()) add_edge(ii, it->second);
            }
        }
    }

    for (int i = 0; i < ak; i++) {
        for (int j = 1; j < bk - 1; j++) {
            if (ck[i][j] == 'R' && ck[i][j - 1] == 'C' && ck[i][j + 1] == 'C') {
                int a1 = rox[{i, j - 1}], a2 = rox[{i, j + 1}];
                add_edge(a1, a2);
            }
        }
    }

    for (int j = 0; j < bk; j++) {
        for (int i = 1; i < ak - 1; i++) {
            if (ck[i][j] == 'R' && ck[i - 1][j] == 'C' && ck[i + 1][j] == 'C') {
                int a1 = rox[{i - 1, j}], a2 = rox[{i + 1, j}];
                add_edge(a1, a2);
            }
        }
    }

    vector<int> deg(uy, 0);
    for (int u = 0; u < uy; u++) deg[u] = pq[u].size();
    vector<int> ends;
    for (int u = 0; u < uy; u++) if (deg[u] == 1) ends.push_back(u);

    int st = ends[0];
    vector<int> path;
    vector<bool> vis(uy, false);
    int cur = st;

    path.push_back(cur);
    vis[cur] = true;

    while (true) {
        bool ok = false;
        for (int nxt : pq[cur]) {
            if (!vis[nxt]) {
                path.push_back(nxt);
                vis[nxt] = true;
                cur = nxt;
                ok = true;
                break;
            }
        }
        if (!ok) break;
    }

    vector<pair<int, int>> full;
    full.push_back(nil[path[0]]);

    for (size_t k = 0; k + 1 < path.size(); k++) {
        auto p1 = nil[path[k]];
        auto p2 = nil[path[k + 1]];
        int di = p2.first - p1.first;
        int dj = p2.second - p1.second;

        if (abs(di) + abs(dj) == 1) {
            full.push_back(p2);
        } else {
            int ri = p1.first + di / 2;
            int rj = p1.second + dj / 2;
            full.push_back({ri, rj});
            full.push_back(p2);
        }
    }

    struct Rod { bool v; int f, s, e; };
    vector<Rod> rods;

    for (int j = 0; j < bk; j++) {
        int stt = -1;
        for (int i = 0; i <= ak; i++) {
            if (i < ak && ck[i][j] != '.') {
                if (stt == -1) stt = i;
            } else {
                if (stt != -1) {
                    bool val = true, hr = false;
                    for (int r = stt; r < i - 1; r++) {
                        if (ck[r][j] == 'C' && ck[r + 1][j] == 'C') { val = false; break; }
                    }
                    for (int r = stt; r < i; r++) if (ck[r][j] == 'R') hr = true;
                    if (val && hr && (i - stt >= 1)) rods.push_back({true, j, stt, i - 1});
                    stt = -1;
                }
            }
        }
    }

    for (int i = 0; i < ak; i++) {
        int stt = -1;
        for (int j = 0; j <= bk; j++) {
            if (j < bk && ck[i][j] != '.') {
                if (stt == -1) stt = j;
            } else {
                if (stt != -1) {
                    bool val = true, hr = false;
                    for (int c = stt; c < j - 1; c++) {
                        if (ck[i][c] == 'C' && ck[i][c + 1] == 'C') { val = false; break; }
                    }
                    for (int c = stt; c < j; c++) if (ck[i][c] == 'R') hr = true;
                    if (val && hr && (j - stt >= 1)) rods.push_back({false, i, stt, j - 1});
                    stt = -1;
                }
            }
        }
    }

    int flips = 0;

    for (auto& rod : rods) {
        int sm = 0;
        for (size_t k = 1; k < full.size(); k++) {
            auto [r, c] = full[k];
            bool on = false;

            if (rod.v) {
                if (c == rod.f && r >= rod.s && r <= rod.e) on = true;
            } else {
                if (r == rod.f && c >= rod.s && c <= rod.e) on = true;
            }

            if (on) {
                char lab = ck[r][c];
                auto [pr, pc] = full[k - 1];
                int dr = r - pr, dc = c - pc;

                pair<int, int> t1 = {dr, dc};
                pair<int, int> t2 = rod.v ? make_pair(1, 0) : make_pair(0, 1);
                pair<int, int> over, under;

                if (lab == 'C') { over = t1; under = t2; }
                else { over = t2; under = t1; }

                int det = over.first * under.second - over.second * under.first;
                int eps = (det > 0 ? 1 : (det < 0 ? -1 : 0));
                sm += eps;
            }
        }
        flips += abs(sm) / 2;
    }

    cout << flips << "\n";
    return 0;
}
