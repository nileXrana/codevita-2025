#include <bits/stdc++.h>
using namespace std;

using Matrix = vector<vector<char>>;

Matrix applyGravity(Matrix box)
{
    int R = box.size();
    int C = box[0].size();

    for (int col = 0; col < C; ++col)
    {
        int write = R - 1;                 
        for (int row = R - 1; row >= 0; --row)
        {
            if (box[row][col] == '*')
            {                              
                box[write][col] = '*';
                if (write != row)         
                    box[row][col] = '.';
                --write;
            }
        }
     
        for (int row = write; row >= 0; --row)
            box[row][col] = '.';
    }
    return box;
}


Matrix rotateRight(const Matrix &box)              
{
    int R = box.size(), C = box[0].size();
    Matrix res(C, vector<char>(R));
    for (int r = 0; r < R; ++r)
        for (int c = 0; c < C; ++c)
            res[c][R - 1 - r] = box[r][c];
    return res;
}

Matrix rotateLeft(const Matrix &box)               
{
    int R = box.size(), C = box[0].size();
    Matrix res(C, vector<char>(R));
    for (int r = 0; r < R; ++r)
        for (int c = 0; c < C; ++c)
            res[C - 1 - c][r] = box[r][c];
    return res;
}


int main()
{
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int M, N;                       
    if (!(cin >> M >> N)) return 0;

    Matrix box(M, vector<char>(N));
    for (int i = 0; i < M; ++i)
        for (int j = 0; j < N; ++j)
            cin >> box[i][j];

    box = applyGravity(box);        

    int K;                          
    cin >> K;
    while (K--)
    {
        string ins;
        cin >> ins;
        if (ins == "right")
            box = rotateRight(box);
        else                        
            box = rotateLeft(box);

        box = applyGravity(box);   
    }

 
    int R = box.size(), C = box[0].size();
    for (int i = 0; i < R; ++i)
    {
        for (int j = 0; j < C; ++j)
        {
            cout << box[i][j];
            if (j + 1 < C) cout << ' ';
        }
        if (i + 1 < R) cout << '\n';
    }
    return 0;
}