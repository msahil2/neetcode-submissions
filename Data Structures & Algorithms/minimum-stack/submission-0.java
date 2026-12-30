class MinStack {
    Stack<Long> st;
    long min;

    public MinStack() {
        st = new Stack<>();
        min = 0;
    }

    public void push(int val) {
        if (st.isEmpty()) {
            min = val;
            st.push((long)val);
        } else {
            if (val >= min) {
                st.push((long)val);
            } else {
                st.push((2 * (long)val - min));  
                min = val;
            }
        }
    }

    public void pop() {
        if (st.isEmpty()) return;
        long n = st.pop();
        if (n < min) {
            min = 2 * min - n; 
        }
    }

    public int top() {
        if (st.isEmpty()) return -1;
        long n = st.peek();
        if (n >= min) return (int)n;
        return (int)min;
    }

    public int getMin() {
        return (int)min;
    }
}