class MinStack {
    Stack<Integer> s;
    Stack<Integer> mins;

    public MinStack() {
        s=new Stack<>();
        mins=new Stack<>();
    }
    
    public void push(int val) {
        s.push(val);
        if(mins.isEmpty()||val<=mins.peek())
        mins.push(val);
    }
    
    public void pop() {
        int a=s.pop();
        if(a==mins.peek())
        mins.pop();
        
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        return mins.peek();
    }
}
