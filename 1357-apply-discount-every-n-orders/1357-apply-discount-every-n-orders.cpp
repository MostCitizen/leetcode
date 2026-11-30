class Cashier {
private:
    int count = 0;
    int discount = 0;
    int n = 0;
    unordered_map<int, int> map;
public:
    Cashier(int n, int discount, vector<int>& products, vector<int>& prices) {
        this->n = n;
        this->discount = discount;
        for(int i=0;i<products.size();i++){
            map[products[i]] = prices[i];
        }
    }
    
    double getBill(vector<int> product, vector<int> amount) {
        count++;
        int dis = count % n == 0 ? discount : 0;
        double res = 0;
        for(int i=0;i<product.size();i++){
            res += map[product[i]] * amount[i];
        }
        return res / ((double)100/(100 - dis));
    }
};

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier* obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj->getBill(product,amount);
 */