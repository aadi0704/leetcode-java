class Cashier {
    int count =0;
    HashMap<Integer,Integer> hmap = new HashMap<>();
    int discount;
    int n;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.discount=discount;
        this.n=n;
        for(int i=0;i<products.length;i++){
            hmap.put(products[i],prices[i]);
        }

    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;
        for(int i=0;i<product.length;i++){
            int price = hmap.get(product[i]);
            total += (double)price*amount[i];
        }
        if(count%n==0){
            total=total-(total*discount/100.0);
        }
        return total;
    }
}