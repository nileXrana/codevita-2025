#include <bits/stdc++.h>
using namespace std;
int main(){
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    int N;
    if(!(cin>>N)) return 0;
    map<int, vector<pair<int,int>>> H, V;
    for(int i=0;i<N;i++){
        int x1,y1,x2,y2; cin>>x1>>y1>>x2>>y2;
        if(y1==y2){
            int a=min(x1,x2), b=max(x1,x2);
            H[y1].push_back({a,b});
        } else if(x1==x2){
            int a=min(y1,y2), b=max(y1,y2);
            V[x1].push_back({a,b});
        }
    }
    auto merge=[&](vector<pair<int,int>>& v){
        if(v.empty()) return;
        sort(v.begin(), v.end());
        vector<pair<int,int>> r;
        for(auto &p:v){
            if(r.empty()||p.first>r.back().second) r.push_back(p);
            else r.back().second=max(r.back().second,p.second);
        }
        v.swap(r);
    };
    for(auto &kv:H) merge(kv.second);
    for(auto &kv:V) merge(kv.second);
    vector<int> hy, vx;
    for(auto &kv:H) hy.push_back(kv.first);
    for(auto &kv:V) vx.push_back(kv.first);
    sort(hy.begin(), hy.end());
    sort(vx.begin(), vx.end());
    auto coversRange=[&](const vector<pair<int,int>>& arr,int a,int b)->bool{
        for(auto &p:arr) if(p.first<=a && p.second>=b) return true;
        return false;
    };
    auto coversPoint=[&](const vector<pair<int,int>>& arr,int x)->bool{
        for(auto &p:arr) if(p.first<=x && p.second>=x) return true;
        return false;
    };
    long long ans=0;
    for(size_t i=0;i<hy.size();++i) for(size_t j=i+1;j<hy.size();++j){
        int y1=hy[i], y2=hy[j];
        int cnt=0;
        for(int x: vx){
            if(!coversRange(V[x], y1, y2)) continue;
            auto it1=H.find(y1); if(it1==H.end()) continue;
            auto it2=H.find(y2); if(it2==H.end()) continue;
            if(!coversPoint(it1->second, x)) continue;
            if(!coversPoint(it2->second, x)) continue;
            cnt++;
        }
        ans += 1LL*cnt*(cnt-1)/2;
    }
    cout<<ans;
    return 0;
}
