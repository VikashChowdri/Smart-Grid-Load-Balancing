package CaseStudy.segmenttree;

public class SegmentTree {
    private class Node {
        public double sum, min, max, lazy;
            Node() {
                sum = 0;
                min = Double.MAX_VALUE;
                max = Double.MIN_VALUE;
                lazy = 0;
            }
    }
private Node[] tree;
private int n;

public SegmentTree(int size) {
    this.n = size;
    tree = new Node[2 * size];
    for (int i = 0; i < 2 * size; i++) tree[i] = new Node();
}

private void push(int node, int start, int end) {
    if (tree[node].lazy != 0) {
        double val = tree[node].lazy;
        tree[node].sum += val * (end - start + 1);
        tree[node].min += val;
        tree[node].max += val;

        if (start != end) {
            tree[2 * node].lazy += val;
            tree[2 * node + 1].lazy += val;
        }
        tree[node].lazy = 0;
    }
}

private void updatePoint(int node, int start, int end, int idx, double val) {
    push(node, start, end);
    if (start == end) {
        tree[node].sum = tree[node].min = tree[node].max = val;
    } else {
        int mid = (start + end) / 2;
        if (idx <= mid) updatePoint(2 * node, start, mid, idx, val);
        else updatePoint(2 * node + 1, mid + 1, end, idx, val);
        pull(node);
    }
}

private void updateRange(int node, int start, int end, int l, int r, double val) {
    push(node, start, end);
    if (start > r || end < l) return;

    if (l <= start && end <= r) {
        tree[node].lazy += val;
        push(node, start, end);
        return;
    }

    int mid = (start + end) / 2;
    updateRange(2 * node, start, mid, l, r, val);
    updateRange(2 * node + 1, mid + 1, end, l, r, val);
    pull(node);
}

public Node query(int node, int start, int end, int l, int r) {
    push(node, start, end);
    if (start > r || end < l) return new Node();

    if (l <= start && end <= r) return tree[node];

    int mid = (start + end) / 2;
    Node left = query(2 * node, start, mid, l, r);
    Node right = query(2 * node + 1, mid + 1, end, l, r);

    Node res = new Node();
    res.sum = left.sum + right.sum;
    res.min = Math.min(left.min, right.min);
    res.max = Math.max(left.max, right.max);
    return res;
}

private void pull(int node) {
    tree[node].sum = tree[2 * node].sum + tree[2 * node + 1].sum;
    tree[node].min = Math.min(tree[2 * node].min, tree[2 * node + 1].min);
    tree[node].max = Math.max(tree[2 * node].max, tree[2 * node + 1].max);
}

// Public API
public void update(int idx, double val) { updatePoint(1, 0, n - 1, idx, val); }
public void rangeUpdate(int l, int r, double val) { updateRange(1, 0, n - 1, l, r, val); }

public double querySum(int l, int r) { return query(1, 0, n - 1, l, r).sum; }
public double queryMin(int l, int r) { return query(1, 0, n - 1, l, r).min; }
public double queryMax(int l, int r) { return query(1, 0, n - 1, l, r).max; }

public double getTotalLoad() { return querySum(0, n - 1); }

}