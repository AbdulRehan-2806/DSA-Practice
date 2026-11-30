class Cashier {
    static int val;
    static int d;
    static int cnt;
    static Map<Integer,Integer> hm;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        cnt = 1;
        val = n;
        d = discount;
        hm = new HashMap<>();
        for(int i=0;i<products.length;i++)
        {
            hm.put(products[i] , prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for(int i=0;i<product.length;i++)
        {
            bill += (hm.get(product[i])*(amount[i]*1.0));
        }
        if((cnt%val) == 0)
        {
            bill = (bill*((100-d)/(100*1.0)));
        }
        cnt++;
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */