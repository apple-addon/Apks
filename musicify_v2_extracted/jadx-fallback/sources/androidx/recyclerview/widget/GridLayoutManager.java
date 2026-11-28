package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends androidx.recyclerview.widget.LinearLayoutManager {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f33057h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f33058i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int[] f33059j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public android.view.View[] f33060k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final android.util.SparseIntArray f33061l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final android.util.SparseIntArray f33062m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public androidx.recyclerview.widget.GridLayoutManager.c f33063n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final android.graphics.Rect f33064o0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.recyclerview.widget.GridLayoutManager.c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int e(int r1, int r2) {
                r0 = this;
                int r1 = r1 % r2
                return r1
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int f(int r1) {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends androidx.recyclerview.widget.RecyclerView.o {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33065e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33066f;

        public b(int r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = -1
                r0.f33065e = r1
                r1 = 0
                r0.f33066f = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.util.SparseIntArray f33067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.util.SparseIntArray f33068b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f33069c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f33070d;

        public c() {
                r1 = this;
                r1.<init>()
                android.util.SparseIntArray r0 = new android.util.SparseIntArray
                r0.<init>()
                r1.f33067a = r0
                android.util.SparseIntArray r0 = new android.util.SparseIntArray
                r0.<init>()
                r1.f33068b = r0
                r0 = 0
                r1.f33069c = r0
                r1.f33070d = r0
                return
        }

        public static int a(android.util.SparseIntArray r4, int r5) {
                int r0 = r4.size()
                int r0 = r0 + (-1)
                r1 = 0
            L7:
                if (r1 > r0) goto L1b
                int r2 = r1 + r0
                int r2 = r2 >>> 1
                int r3 = r4.keyAt(r2)
                if (r3 >= r5) goto L17
                int r2 = r2 + 1
                r1 = r2
                goto L7
            L17:
                int r2 = r2 + (-1)
                r0 = r2
                goto L7
            L1b:
                int r1 = r1 + (-1)
                if (r1 < 0) goto L2a
                int r5 = r4.size()
                if (r1 >= r5) goto L2a
                int r4 = r4.keyAt(r1)
                return r4
            L2a:
                r4 = -1
                return r4
        }

        public final int b(int r4, int r5) {
                r3 = this;
                boolean r0 = r3.f33070d
                if (r0 != 0) goto L9
                int r3 = r3.d(r4, r5)
                return r3
            L9:
                android.util.SparseIntArray r0 = r3.f33068b
                r1 = -1
                int r2 = r0.get(r4, r1)
                if (r2 == r1) goto L13
                return r2
            L13:
                int r3 = r3.d(r4, r5)
                r0.put(r4, r3)
                return r3
        }

        public final int c(int r4, int r5) {
                r3 = this;
                boolean r0 = r3.f33069c
                if (r0 != 0) goto L9
                int r3 = r3.e(r4, r5)
                return r3
            L9:
                android.util.SparseIntArray r0 = r3.f33067a
                r1 = -1
                int r2 = r0.get(r4, r1)
                if (r2 == r1) goto L13
                return r2
            L13:
                int r3 = r3.e(r4, r5)
                r0.put(r4, r3)
                return r3
        }

        public final int d(int r7, int r8) {
                r6 = this;
                boolean r0 = r6.f33070d
                r1 = 0
                if (r0 == 0) goto L23
                android.util.SparseIntArray r0 = r6.f33068b
                int r2 = a(r0, r7)
                r3 = -1
                if (r2 == r3) goto L23
                int r0 = r0.get(r2)
                int r3 = r2 + 1
                int r4 = r6.c(r2, r8)
                int r2 = r6.f(r2)
                int r2 = r2 + r4
                if (r2 != r8) goto L26
                int r0 = r0 + 1
                r2 = r1
                goto L26
            L23:
                r0 = r1
                r2 = r0
                r3 = r2
            L26:
                int r4 = r6.f(r7)
            L2a:
                if (r3 >= r7) goto L3f
                int r5 = r6.f(r3)
                int r2 = r2 + r5
                if (r2 != r8) goto L37
                int r0 = r0 + 1
                r2 = r1
                goto L3c
            L37:
                if (r2 <= r8) goto L3c
                int r0 = r0 + 1
                r2 = r5
            L3c:
                int r3 = r3 + 1
                goto L2a
            L3f:
                int r2 = r2 + r4
                if (r2 <= r8) goto L44
                int r0 = r0 + 1
            L44:
                return r0
        }

        public int e(int r6, int r7) {
                r5 = this;
                int r0 = r5.f(r6)
                r1 = 0
                if (r0 != r7) goto L8
                goto L35
            L8:
                boolean r2 = r5.f33069c
                if (r2 == 0) goto L1e
                android.util.SparseIntArray r2 = r5.f33067a
                int r3 = a(r2, r6)
                if (r3 < 0) goto L1e
                int r2 = r2.get(r3)
                int r4 = r5.f(r3)
                int r4 = r4 + r2
                goto L2e
            L1e:
                r3 = r1
                r4 = r3
            L20:
                if (r3 >= r6) goto L31
                int r2 = r5.f(r3)
                int r4 = r4 + r2
                if (r4 != r7) goto L2b
                r4 = r1
                goto L2e
            L2b:
                if (r4 <= r7) goto L2e
                r4 = r2
            L2e:
                int r3 = r3 + 1
                goto L20
            L31:
                int r0 = r0 + r4
                if (r0 > r7) goto L35
                return r4
            L35:
                return r1
        }

        public abstract int f(int r1);

        public final void g() {
                r0 = this;
                android.util.SparseIntArray r0 = r0.f33067a
                r0.clear()
                return
        }
    }

    public GridLayoutManager(int r2) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            r0 = 0
            r1.f33057h0 = r0
            r0 = -1
            r1.f33058i0 = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.f33061l0 = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.f33062m0 = r0
            androidx.recyclerview.widget.GridLayoutManager$a r0 = new androidx.recyclerview.widget.GridLayoutManager$a
            r0.<init>()
            r1.f33063n0 = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f33064o0 = r0
            r1.H1(r2)
            return
    }

    public GridLayoutManager(int r1, int r2) {
            r0 = this;
            r0.<init>(r2)
            r2 = 0
            r0.f33057h0 = r2
            r2 = -1
            r0.f33058i0 = r2
            android.util.SparseIntArray r2 = new android.util.SparseIntArray
            r2.<init>()
            r0.f33061l0 = r2
            android.util.SparseIntArray r2 = new android.util.SparseIntArray
            r2.<init>()
            r0.f33062m0 = r2
            androidx.recyclerview.widget.GridLayoutManager$a r2 = new androidx.recyclerview.widget.GridLayoutManager$a
            r2.<init>()
            r0.f33063n0 = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r0.f33064o0 = r2
            r0.H1(r1)
            return
    }

    public GridLayoutManager(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
            r1 = this;
            r1.<init>(r2, r3, r4, r5)
            r0 = 0
            r1.f33057h0 = r0
            r0 = -1
            r1.f33058i0 = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.f33061l0 = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.f33062m0 = r0
            androidx.recyclerview.widget.GridLayoutManager$a r0 = new androidx.recyclerview.widget.GridLayoutManager$a
            r0.<init>()
            r1.f33063n0 = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f33064o0 = r0
            androidx.recyclerview.widget.RecyclerView$n$c r2 = androidx.recyclerview.widget.RecyclerView.n.W(r2, r3, r4, r5)
            int r2 = r2.f33266b
            r1.H1(r2)
            return
    }

    public final void A1(int r8) {
            r7 = this;
            int[] r0 = r7.f33059j0
            int r1 = r7.f33058i0
            r2 = 1
            if (r0 == 0) goto L12
            int r3 = r0.length
            int r4 = r1 + 1
            if (r3 != r4) goto L12
            int r3 = r0.length
            int r3 = r3 - r2
            r3 = r0[r3]
            if (r3 == r8) goto L16
        L12:
            int r0 = r1 + 1
            int[] r0 = new int[r0]
        L16:
            r3 = 0
            r0[r3] = r3
            int r4 = r8 / r1
            int r8 = r8 % r1
            r5 = r3
        L1d:
            if (r2 > r1) goto L31
            int r3 = r3 + r8
            if (r3 <= 0) goto L2a
            int r6 = r1 - r3
            if (r6 >= r8) goto L2a
            int r6 = r4 + 1
            int r3 = r3 - r1
            goto L2b
        L2a:
            r6 = r4
        L2b:
            int r5 = r5 + r6
            r0[r2] = r5
            int r2 = r2 + 1
            goto L1d
        L31:
            r7.f33059j0 = r0
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int B(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.X0(r1)
            return r0
    }

    public final void B1() {
            r2 = this;
            android.view.View[] r0 = r2.f33060k0
            if (r0 == 0) goto Lb
            int r0 = r0.length
            int r1 = r2.f33058i0
            if (r0 == r1) goto La
            goto Lb
        La:
            return
        Lb:
            int r0 = r2.f33058i0
            android.view.View[] r0 = new android.view.View[r0]
            r2.f33060k0 = r0
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int C(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.Y0(r1)
            return r0
    }

    public final int C1(int r3, int r4) {
            r2 = this;
            int r0 = r2.f33085M
            r1 = 1
            if (r0 != r1) goto L19
            boolean r0 = r2.n1()
            if (r0 == 0) goto L19
            int[] r0 = r2.f33059j0
            int r2 = r2.f33058i0
            int r1 = r2 - r3
            r1 = r0[r1]
            int r2 = r2 - r3
            int r2 = r2 - r4
            r2 = r0[r2]
            int r1 = r1 - r2
            return r1
        L19:
            int[] r2 = r2.f33059j0
            int r4 = r4 + r3
            r4 = r2[r4]
            r2 = r2[r3]
            int r4 = r4 - r2
            return r4
    }

    public final int D1(int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
            r0 = this;
            boolean r3 = r3.f33309g
            if (r3 != 0) goto Ld
            androidx.recyclerview.widget.GridLayoutManager$c r2 = r0.f33063n0
            int r0 = r0.f33058i0
            int r0 = r2.b(r1, r0)
            return r0
        Ld:
            int r1 = r2.c(r1)
            r2 = -1
            if (r1 != r2) goto L16
            r0 = 0
            return r0
        L16:
            androidx.recyclerview.widget.GridLayoutManager$c r2 = r0.f33063n0
            int r0 = r0.f33058i0
            int r0 = r2.b(r1, r0)
            return r0
    }

    public final int E1(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r1 = this;
            boolean r4 = r4.f33309g
            if (r4 != 0) goto Ld
            androidx.recyclerview.widget.GridLayoutManager$c r3 = r1.f33063n0
            int r1 = r1.f33058i0
            int r1 = r3.c(r2, r1)
            return r1
        Ld:
            android.util.SparseIntArray r4 = r1.f33062m0
            r0 = -1
            int r4 = r4.get(r2, r0)
            if (r4 == r0) goto L17
            return r4
        L17:
            int r2 = r3.c(r2)
            if (r2 != r0) goto L1f
            r1 = 0
            return r1
        L1f:
            androidx.recyclerview.widget.GridLayoutManager$c r3 = r1.f33063n0
            int r1 = r1.f33058i0
            int r1 = r3.c(r2, r1)
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final androidx.recyclerview.widget.RecyclerView.o F() {
            r2 = this;
            int r2 = r2.f33085M
            r0 = -1
            r1 = -2
            if (r2 != 0) goto Lc
            androidx.recyclerview.widget.GridLayoutManager$b r2 = new androidx.recyclerview.widget.GridLayoutManager$b
            r2.<init>(r1, r0)
            return r2
        Lc:
            androidx.recyclerview.widget.GridLayoutManager$b r2 = new androidx.recyclerview.widget.GridLayoutManager$b
            r2.<init>(r0, r1)
            return r2
    }

    public final int F1(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r1 = this;
            boolean r4 = r4.f33309g
            if (r4 != 0) goto Lb
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r1.f33063n0
            int r1 = r1.f(r2)
            return r1
        Lb:
            android.util.SparseIntArray r4 = r1.f33061l0
            r0 = -1
            int r4 = r4.get(r2, r0)
            if (r4 == r0) goto L15
            return r4
        L15:
            int r2 = r3.c(r2)
            if (r2 != r0) goto L1d
            r1 = 1
            return r1
        L1d:
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r1.f33063n0
            int r1 = r1.f(r2)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final androidx.recyclerview.widget.RecyclerView.o G(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            androidx.recyclerview.widget.GridLayoutManager$b r0 = new androidx.recyclerview.widget.GridLayoutManager$b
            r0.<init>(r1, r2)
            r1 = -1
            r0.f33065e = r1
            r1 = 0
            r0.f33066f = r1
            return r0
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
            r0 = this;
            r0.I1()
            r0.B1()
            int r0 = super.G0(r1, r2, r3)
            return r0
    }

    public final void G1(android.view.View r9, int r10, boolean r11) {
            r8 = this;
            android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r0 = (androidx.recyclerview.widget.GridLayoutManager.b) r0
            android.graphics.Rect r1 = r0.f33270b
            int r2 = r1.top
            int r3 = r1.bottom
            int r2 = r2 + r3
            int r3 = r0.topMargin
            int r2 = r2 + r3
            int r3 = r0.bottomMargin
            int r2 = r2 + r3
            int r3 = r1.left
            int r1 = r1.right
            int r3 = r3 + r1
            int r1 = r0.leftMargin
            int r3 = r3 + r1
            int r1 = r0.rightMargin
            int r3 = r3 + r1
            int r1 = r0.f33065e
            int r4 = r0.f33066f
            int r1 = r8.C1(r1, r4)
            int r4 = r8.f33085M
            r5 = 0
            r6 = 1
            if (r4 != r6) goto L41
            int r4 = r0.width
            int r10 = androidx.recyclerview.widget.RecyclerView.n.K(r5, r1, r10, r3, r4)
            androidx.recyclerview.widget.z r1 = r8.f33087T
            int r1 = r1.l()
            int r3 = r8.f33262y
            int r0 = r0.height
            int r0 = androidx.recyclerview.widget.RecyclerView.n.K(r6, r1, r3, r2, r0)
            goto L58
        L41:
            int r4 = r0.height
            int r10 = androidx.recyclerview.widget.RecyclerView.n.K(r5, r1, r10, r2, r4)
            androidx.recyclerview.widget.z r1 = r8.f33087T
            int r1 = r1.l()
            int r2 = r8.f33261x
            int r0 = r0.width
            int r0 = androidx.recyclerview.widget.RecyclerView.n.K(r6, r1, r2, r3, r0)
            r7 = r0
            r0 = r10
            r10 = r7
        L58:
            android.view.ViewGroup$LayoutParams r1 = r9.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r1 = (androidx.recyclerview.widget.RecyclerView.o) r1
            if (r11 == 0) goto L65
            boolean r8 = r8.Q0(r9, r10, r0, r1)
            goto L69
        L65:
            boolean r8 = r8.O0(r9, r10, r0, r1)
        L69:
            if (r8 == 0) goto L6e
            r9.measure(r10, r0)
        L6e:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final androidx.recyclerview.widget.RecyclerView.o H(android.view.ViewGroup.LayoutParams r3) {
            r2 = this;
            boolean r2 = r3 instanceof android.view.ViewGroup.MarginLayoutParams
            r0 = 0
            r1 = -1
            if (r2 == 0) goto L12
            androidx.recyclerview.widget.GridLayoutManager$b r2 = new androidx.recyclerview.widget.GridLayoutManager$b
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            r2.<init>(r3)
            r2.f33065e = r1
            r2.f33066f = r0
            return r2
        L12:
            androidx.recyclerview.widget.GridLayoutManager$b r2 = new androidx.recyclerview.widget.GridLayoutManager$b
            r2.<init>(r3)
            r2.f33065e = r1
            r2.f33066f = r0
            return r2
    }

    public final void H1(int r2) {
            r1 = this;
            int r0 = r1.f33058i0
            if (r2 != r0) goto L5
            return
        L5:
            r0 = 1
            r1.f33057h0 = r0
            if (r2 < r0) goto L15
            r1.f33058i0 = r2
            androidx.recyclerview.widget.GridLayoutManager$c r2 = r1.f33063n0
            r2.g()
            r1.F0()
            return
        L15:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Span count should be at least 1. Provided "
            java.lang.String r2 = F9.c.a(r2, r0)
            r1.<init>(r2)
            throw r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public int I0(int r1, androidx.recyclerview.widget.RecyclerView.u r2, androidx.recyclerview.widget.RecyclerView.z r3) {
            r0 = this;
            r0.I1()
            r0.B1()
            int r0 = super.I0(r1, r2, r3)
            return r0
    }

    public final void I1() {
            r2 = this;
            int r0 = r2.f33085M
            r1 = 1
            if (r0 != r1) goto L12
            int r0 = r2.f33249H
            int r1 = r2.getPaddingRight()
            int r0 = r0 - r1
            int r1 = r2.getPaddingLeft()
        L10:
            int r0 = r0 - r1
            goto L1e
        L12:
            int r0 = r2.f33250L
            int r1 = r2.getPaddingBottom()
            int r0 = r0 - r1
            int r1 = r2.getPaddingTop()
            goto L10
        L1e:
            r2.A1(r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int L(androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r2 = this;
            int r0 = r2.f33085M
            r1 = 1
            if (r0 != r1) goto L8
            int r2 = r2.f33058i0
            return r2
        L8:
            int r0 = r4.b()
            if (r0 >= r1) goto L10
            r2 = 0
            return r2
        L10:
            int r0 = r4.b()
            int r0 = r0 - r1
            int r2 = r2.D1(r0, r3, r4)
            int r2 = r2 + r1
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void L0(android.graphics.Rect r5, int r6, int r7) {
            r4 = this;
            int[] r0 = r4.f33059j0
            if (r0 != 0) goto L7
            super.L0(r5, r6, r7)
        L7:
            int r0 = r4.getPaddingLeft()
            int r1 = r4.getPaddingRight()
            int r1 = r1 + r0
            int r0 = r4.getPaddingTop()
            int r2 = r4.getPaddingBottom()
            int r2 = r2 + r0
            int r0 = r4.f33085M
            r3 = 1
            if (r0 != r3) goto L41
            int r5 = r5.height()
            int r5 = r5 + r2
            androidx.recyclerview.widget.RecyclerView r0 = r4.f33252b
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            int r0 = r0.getMinimumHeight()
            int r5 = androidx.recyclerview.widget.RecyclerView.n.u(r7, r5, r0)
            int[] r7 = r4.f33059j0
            int r0 = r7.length
            int r0 = r0 - r3
            r7 = r7[r0]
            int r7 = r7 + r1
            androidx.recyclerview.widget.RecyclerView r0 = r4.f33252b
            int r0 = r0.getMinimumWidth()
            int r6 = androidx.recyclerview.widget.RecyclerView.n.u(r6, r7, r0)
            goto L63
        L41:
            int r5 = r5.width()
            int r5 = r5 + r1
            androidx.recyclerview.widget.RecyclerView r0 = r4.f33252b
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            int r0 = r0.getMinimumWidth()
            int r6 = androidx.recyclerview.widget.RecyclerView.n.u(r6, r5, r0)
            int[] r5 = r4.f33059j0
            int r0 = r5.length
            int r0 = r0 - r3
            r5 = r5[r0]
            int r5 = r5 + r2
            androidx.recyclerview.widget.RecyclerView r0 = r4.f33252b
            int r0 = r0.getMinimumHeight()
            int r5 = androidx.recyclerview.widget.RecyclerView.n.u(r7, r5, r0)
        L63:
            androidx.recyclerview.widget.RecyclerView r4 = r4.f33252b
            androidx.recyclerview.widget.RecyclerView.e(r4, r6, r5)
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public boolean T0() {
            r1 = this;
            androidx.recyclerview.widget.LinearLayoutManager$d r0 = r1.f33096c0
            if (r0 != 0) goto La
            boolean r1 = r1.f33057h0
            if (r1 != 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void V0(androidx.recyclerview.widget.RecyclerView.z r6, androidx.recyclerview.widget.LinearLayoutManager.c r7, androidx.recyclerview.widget.o.b r8) {
            r5 = this;
            int r0 = r5.f33058i0
            r1 = 0
            r2 = r1
        L4:
            int r3 = r5.f33058i0
            if (r2 >= r3) goto L30
            int r3 = r7.f33113d
            if (r3 < 0) goto L30
            int r4 = r6.b()
            if (r3 >= r4) goto L30
            if (r0 <= 0) goto L30
            int r3 = r7.f33113d
            int r4 = r7.f33116g
            int r4 = java.lang.Math.max(r1, r4)
            r8.a(r3, r4)
            androidx.recyclerview.widget.GridLayoutManager$c r4 = r5.f33063n0
            int r3 = r4.f(r3)
            int r0 = r0 - r3
            int r3 = r7.f33113d
            int r4 = r7.f33114e
            int r3 = r3 + r4
            r7.f33113d = r3
            int r2 = r2 + 1
            goto L4
        L30:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int X(androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r2 = this;
            int r0 = r2.f33085M
            if (r0 != 0) goto L7
            int r2 = r2.f33058i0
            return r2
        L7:
            int r0 = r4.b()
            r1 = 1
            if (r0 >= r1) goto L10
            r2 = 0
            return r2
        L10:
            int r0 = r4.b()
            int r0 = r0 - r1
            int r2 = r2.D1(r0, r3, r4)
            int r2 = r2 + r1
            return r2
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final android.view.View i0(android.view.View r23, int r24, androidx.recyclerview.widget.RecyclerView.u r25, androidx.recyclerview.widget.RecyclerView.z r26) {
            r22 = this;
            r0 = r22
            r1 = r25
            r2 = r26
            androidx.recyclerview.widget.RecyclerView r3 = r0.f33252b
            r4 = 0
            if (r3 != 0) goto Le
            r5 = r23
            goto L21
        Le:
            r5 = r23
            android.view.View r3 = r3.F(r5)
            if (r3 != 0) goto L17
            goto L21
        L17:
            androidx.recyclerview.widget.f r6 = r0.f33251a
            java.util.ArrayList r6 = r6.f33406c
            boolean r6 = r6.contains(r3)
            if (r6 == 0) goto L22
        L21:
            r3 = r4
        L22:
            if (r3 != 0) goto L25
            goto L36
        L25:
            android.view.ViewGroup$LayoutParams r6 = r3.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r6 = (androidx.recyclerview.widget.GridLayoutManager.b) r6
            int r7 = r6.f33065e
            int r6 = r6.f33066f
            int r6 = r6 + r7
            android.view.View r5 = super.i0(r23, r24, r25, r26)
            if (r5 != 0) goto L37
        L36:
            return r4
        L37:
            r5 = r24
            int r5 = r0.Z0(r5)
            r9 = 1
            if (r5 != r9) goto L42
            r5 = r9
            goto L43
        L42:
            r5 = 0
        L43:
            boolean r10 = r0.f33090W
            r11 = -1
            if (r5 == r10) goto L50
            int r5 = r0.J()
            int r5 = r5 - r9
            r10 = r11
            r12 = r10
            goto L57
        L50:
            int r5 = r0.J()
            r10 = r5
            r12 = r9
            r5 = 0
        L57:
            int r13 = r0.f33085M
            if (r13 != r9) goto L63
            boolean r13 = r0.n1()
            if (r13 == 0) goto L63
            r13 = r9
            goto L64
        L63:
            r13 = 0
        L64:
            int r14 = r0.D1(r5, r1, r2)
            r16 = r4
            r8 = r11
            r15 = r8
            r9 = 0
            r11 = r5
            r4 = 0
            r5 = r16
        L71:
            r17 = r5
            if (r11 == r10) goto L140
            int r5 = r0.D1(r11, r1, r2)
            android.view.View r1 = r0.I(r11)
            if (r1 != r3) goto L81
            goto L140
        L81:
            boolean r18 = r1.hasFocusable()
            if (r18 == 0) goto L95
            if (r5 == r14) goto L95
            if (r16 == 0) goto L8d
            goto L140
        L8d:
            r18 = r3
            r19 = r9
            r21 = r10
            goto L131
        L95:
            android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r5 = (androidx.recyclerview.widget.GridLayoutManager.b) r5
            int r2 = r5.f33065e
            r18 = r3
            int r3 = r5.f33066f
            int r3 = r3 + r2
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto Lad
            if (r2 != r7) goto Lad
            if (r3 != r6) goto Lad
            return r1
        Lad:
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto Lb5
            if (r16 == 0) goto Lbd
        Lb5:
            boolean r19 = r1.hasFocusable()
            if (r19 != 0) goto Lc2
            if (r17 != 0) goto Lc2
        Lbd:
            r19 = r9
            r21 = r10
            goto L107
        Lc2:
            int r19 = java.lang.Math.max(r2, r7)
            int r20 = java.lang.Math.min(r3, r6)
            r21 = r10
            int r10 = r20 - r19
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto Le6
            if (r10 <= r9) goto Ld9
        Ld6:
            r19 = r9
            goto L107
        Ld9:
            if (r10 != r9) goto Le3
            if (r2 <= r15) goto Ldf
            r10 = 1
            goto Le0
        Ldf:
            r10 = 0
        Le0:
            if (r13 != r10) goto Le3
            goto Ld6
        Le3:
            r19 = r9
            goto L131
        Le6:
            if (r16 != 0) goto Le3
            r19 = r9
            androidx.recyclerview.widget.I r9 = r0.f33253c
            boolean r9 = r9.b(r1)
            if (r9 == 0) goto Lfb
            androidx.recyclerview.widget.I r9 = r0.f33254d
            boolean r9 = r9.b(r1)
            if (r9 == 0) goto Lfb
            goto L131
        Lfb:
            if (r10 <= r4) goto Lfe
            goto L107
        Lfe:
            if (r10 != r4) goto L131
            if (r2 <= r8) goto L104
            r9 = 1
            goto L105
        L104:
            r9 = 0
        L105:
            if (r13 != r9) goto L131
        L107:
            boolean r9 = r1.hasFocusable()
            if (r9 == 0) goto L11f
            int r5 = r5.f33065e
            int r3 = java.lang.Math.min(r3, r6)
            int r2 = java.lang.Math.max(r2, r7)
            int r9 = r3 - r2
            r16 = r1
            r15 = r5
            r5 = r17
            goto L135
        L11f:
            int r4 = r5.f33065e
            int r3 = java.lang.Math.min(r3, r6)
            int r2 = java.lang.Math.max(r2, r7)
            int r2 = r3 - r2
            r5 = r1
            r8 = r4
            r9 = r19
            r4 = r2
            goto L135
        L131:
            r5 = r17
            r9 = r19
        L135:
            int r11 = r11 + r12
            r1 = r25
            r2 = r26
            r3 = r18
            r10 = r21
            goto L71
        L140:
            if (r16 == 0) goto L143
            return r16
        L143:
            return r17
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final android.view.View i1(androidx.recyclerview.widget.RecyclerView.u r10, androidx.recyclerview.widget.RecyclerView.z r11, boolean r12, boolean r13) {
            r9 = this;
            int r12 = r9.J()
            r0 = 1
            if (r13 == 0) goto Lf
            int r12 = r9.J()
            int r12 = r12 - r0
            r13 = -1
            r0 = r13
            goto L13
        Lf:
            r13 = 0
            r8 = r13
            r13 = r12
            r12 = r8
        L13:
            int r1 = r11.b()
            r9.a1()
            androidx.recyclerview.widget.z r2 = r9.f33087T
            int r2 = r2.k()
            androidx.recyclerview.widget.z r3 = r9.f33087T
            int r3 = r3.g()
            r4 = 0
            r5 = r4
        L28:
            if (r12 == r13) goto L66
            android.view.View r6 = r9.I(r12)
            int r7 = androidx.recyclerview.widget.RecyclerView.n.V(r6)
            if (r7 < 0) goto L64
            if (r7 >= r1) goto L64
            int r7 = r9.E1(r7, r10, r11)
            if (r7 == 0) goto L3d
            goto L64
        L3d:
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r7 = (androidx.recyclerview.widget.RecyclerView.o) r7
            androidx.recyclerview.widget.RecyclerView$D r7 = r7.f33269a
            boolean r7 = r7.j()
            if (r7 == 0) goto L4f
            if (r5 != 0) goto L64
            r5 = r6
            goto L64
        L4f:
            androidx.recyclerview.widget.z r7 = r9.f33087T
            int r7 = r7.e(r6)
            if (r7 >= r3) goto L61
            androidx.recyclerview.widget.z r7 = r9.f33087T
            int r7 = r7.b(r6)
            if (r7 >= r2) goto L60
            goto L61
        L60:
            return r6
        L61:
            if (r4 != 0) goto L64
            r4 = r6
        L64:
            int r12 = r12 + r0
            goto L28
        L66:
            if (r4 == 0) goto L69
            return r4
        L69:
            return r5
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void k0(androidx.recyclerview.widget.RecyclerView.u r1, androidx.recyclerview.widget.RecyclerView.z r2, p488y2.j r3) {
            r0 = this;
            super.k0(r1, r2, r3)
            java.lang.Class<android.widget.GridView> r0 = android.widget.GridView.class
            java.lang.String r0 = r0.getName()
            r3.h(r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void m0(androidx.recyclerview.widget.RecyclerView.u r8, androidx.recyclerview.widget.RecyclerView.z r9, android.view.View r10, p488y2.j r11) {
            r7 = this;
            android.view.ViewGroup$LayoutParams r0 = r10.getLayoutParams()
            boolean r1 = r0 instanceof androidx.recyclerview.widget.GridLayoutManager.b
            if (r1 != 0) goto Lc
            r7.l0(r10, r11)
            return
        Lc:
            androidx.recyclerview.widget.GridLayoutManager$b r0 = (androidx.recyclerview.widget.GridLayoutManager.b) r0
            androidx.recyclerview.widget.RecyclerView$D r10 = r0.f33269a
            int r10 = r10.d()
            int r1 = r7.D1(r10, r8, r9)
            int r7 = r7.f33085M
            if (r7 != 0) goto L2c
            r3 = r1
            int r1 = r0.f33065e
            int r2 = r0.f33066f
            r6 = 0
            r4 = 1
            r5 = 0
            y2.j$e r7 = y2.j.e.a(r1, r2, r3, r4, r5, r6)
            r11.j(r7)
            return
        L2c:
            r3 = r1
            int r7 = r0.f33065e
            int r4 = r0.f33066f
            r6 = 0
            r2 = 1
            r5 = 0
            r1 = r3
            r3 = r7
            y2.j$e r7 = y2.j.e.a(r1, r2, r3, r4, r5, r6)
            r11.j(r7)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void n0(int r1, int r2) {
            r0 = this;
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r0.f33063n0
            r1.g()
            androidx.recyclerview.widget.GridLayoutManager$c r0 = r0.f33063n0
            android.util.SparseIntArray r0 = r0.f33068b
            r0.clear()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void o0() {
            r1 = this;
            androidx.recyclerview.widget.GridLayoutManager$c r0 = r1.f33063n0
            r0.g()
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r1.f33063n0
            android.util.SparseIntArray r1 = r1.f33068b
            r1.clear()
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void o1(androidx.recyclerview.widget.RecyclerView.u r19, androidx.recyclerview.widget.RecyclerView.z r20, androidx.recyclerview.widget.LinearLayoutManager.c r21, androidx.recyclerview.widget.LinearLayoutManager.b r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            androidx.recyclerview.widget.z r5 = r0.f33087T
            int r5 = r5.j()
            r6 = 1
            r8 = 1073741824(0x40000000, float:2.0)
            if (r5 == r8) goto L17
            r9 = r6
            goto L18
        L17:
            r9 = 0
        L18:
            int r10 = r0.J()
            if (r10 <= 0) goto L25
            int[] r10 = r0.f33059j0
            int r11 = r0.f33058i0
            r10 = r10[r11]
            goto L26
        L25:
            r10 = 0
        L26:
            if (r9 == 0) goto L2b
            r0.I1()
        L2b:
            int r11 = r3.f33114e
            if (r11 != r6) goto L31
            r11 = r6
            goto L32
        L31:
            r11 = 0
        L32:
            int r12 = r0.f33058i0
            if (r11 != 0) goto L43
            int r12 = r3.f33113d
            int r12 = r0.E1(r12, r1, r2)
            int r13 = r3.f33113d
            int r13 = r0.F1(r13, r1, r2)
            int r12 = r12 + r13
        L43:
            r13 = 0
        L44:
            int r14 = r0.f33058i0
            if (r13 >= r14) goto L8a
            int r14 = r3.f33113d
            if (r14 < 0) goto L8a
            int r15 = r2.b()
            if (r14 >= r15) goto L8a
            if (r12 <= 0) goto L8a
            int r14 = r3.f33113d
            int r15 = r0.F1(r14, r1, r2)
            int r8 = r0.f33058i0
            if (r15 > r8) goto L72
            int r12 = r12 - r15
            if (r12 >= 0) goto L62
            goto L8a
        L62:
            android.view.View r8 = r3.b(r1)
            if (r8 != 0) goto L69
            goto L8a
        L69:
            android.view.View[] r14 = r0.f33060k0
            r14[r13] = r8
            int r13 = r13 + 1
            r8 = 1073741824(0x40000000, float:2.0)
            goto L44
        L72:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Item at position "
            java.lang.String r3 = " requires "
            java.lang.String r4 = " spans but GridLayoutManager has only "
            java.lang.StringBuilder r2 = A.e.d(r2, r14, r3, r15, r4)
            int r0 = r0.f33058i0
            java.lang.String r3 = " spans."
            java.lang.String r0 = G8.m.b(r0, r3, r2)
            r1.<init>(r0)
            throw r1
        L8a:
            if (r13 != 0) goto L8f
            r4.f33107b = r6
            return
        L8f:
            if (r11 == 0) goto L95
            r15 = r6
            r14 = r13
            r12 = 0
            goto L99
        L95:
            int r12 = r13 + (-1)
            r14 = -1
            r15 = -1
        L99:
            r6 = 0
        L9a:
            if (r12 == r14) goto Lb7
            android.view.View[] r8 = r0.f33060k0
            r8 = r8[r12]
            android.view.ViewGroup$LayoutParams r16 = r8.getLayoutParams()
            r7 = r16
            androidx.recyclerview.widget.GridLayoutManager$b r7 = (androidx.recyclerview.widget.GridLayoutManager.b) r7
            int r8 = androidx.recyclerview.widget.RecyclerView.n.V(r8)
            int r8 = r0.F1(r8, r1, r2)
            r7.f33066f = r8
            r7.f33065e = r6
            int r6 = r6 + r8
            int r12 = r12 + r15
            goto L9a
        Lb7:
            r1 = 0
            r2 = 0
            r6 = 0
        Lba:
            if (r2 >= r13) goto L10a
            android.view.View[] r7 = r0.f33060k0
            r7 = r7[r2]
            java.util.List<androidx.recyclerview.widget.RecyclerView$D> r8 = r3.f33120k
            if (r8 != 0) goto Ld0
            if (r11 == 0) goto Lcb
            r0.m(r7)
            r8 = 0
            goto Ldd
        Lcb:
            r8 = 0
            r0.n(r7, r8, r8)
            goto Ldd
        Ld0:
            r8 = 0
            if (r11 == 0) goto Ld9
            r12 = 1
            r14 = -1
            r0.n(r7, r14, r12)
            goto Ldd
        Ld9:
            r12 = 1
            r0.n(r7, r8, r12)
        Ldd:
            android.graphics.Rect r12 = r0.f33064o0
            r0.q(r12, r7)
            r0.G1(r7, r5, r8)
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.c(r7)
            if (r8 <= r6) goto Lee
            r6 = r8
        Lee:
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r8 = (androidx.recyclerview.widget.GridLayoutManager.b) r8
            androidx.recyclerview.widget.z r12 = r0.f33087T
            int r7 = r12.d(r7)
            float r7 = (float) r7
            r12 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7 * r12
            int r8 = r8.f33066f
            float r8 = (float) r8
            float r7 = r7 / r8
            int r8 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r8 <= 0) goto L107
            r1 = r7
        L107:
            int r2 = r2 + 1
            goto Lba
        L10a:
            if (r9 == 0) goto L135
            int r2 = r0.f33058i0
            float r2 = (float) r2
            float r1 = r1 * r2
            int r1 = java.lang.Math.round(r1)
            int r1 = java.lang.Math.max(r1, r10)
            r0.A1(r1)
            r6 = 0
            r8 = 0
        L11d:
            if (r8 >= r13) goto L135
            android.view.View[] r1 = r0.f33060k0
            r1 = r1[r8]
            r2 = 1073741824(0x40000000, float:2.0)
            r12 = 1
            r0.G1(r1, r2, r12)
            androidx.recyclerview.widget.z r2 = r0.f33087T
            int r1 = r2.c(r1)
            if (r1 <= r6) goto L132
            r6 = r1
        L132:
            int r8 = r8 + 1
            goto L11d
        L135:
            r8 = 0
        L136:
            if (r8 >= r13) goto L1a5
            android.view.View[] r1 = r0.f33060k0
            r1 = r1[r8]
            androidx.recyclerview.widget.z r2 = r0.f33087T
            int r2 = r2.c(r1)
            if (r2 == r6) goto L19f
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r2 = (androidx.recyclerview.widget.GridLayoutManager.b) r2
            android.graphics.Rect r5 = r2.f33270b
            int r7 = r5.top
            int r9 = r5.bottom
            int r7 = r7 + r9
            int r9 = r2.topMargin
            int r7 = r7 + r9
            int r9 = r2.bottomMargin
            int r7 = r7 + r9
            int r9 = r5.left
            int r5 = r5.right
            int r9 = r9 + r5
            int r5 = r2.leftMargin
            int r9 = r9 + r5
            int r5 = r2.rightMargin
            int r9 = r9 + r5
            int r5 = r2.f33065e
            int r10 = r2.f33066f
            int r5 = r0.C1(r5, r10)
            int r10 = r0.f33085M
            r12 = 1
            if (r10 != r12) goto L17f
            int r2 = r2.width
            r10 = 0
            r11 = 1073741824(0x40000000, float:2.0)
            int r2 = androidx.recyclerview.widget.RecyclerView.n.K(r10, r5, r11, r9, r2)
            int r5 = r6 - r7
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r11)
            goto L18f
        L17f:
            r10 = 0
            r11 = 1073741824(0x40000000, float:2.0)
            int r9 = r6 - r9
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r11)
            int r2 = r2.height
            int r5 = androidx.recyclerview.widget.RecyclerView.n.K(r10, r5, r11, r7, r2)
            r2 = r9
        L18f:
            android.view.ViewGroup$LayoutParams r7 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r7 = (androidx.recyclerview.widget.RecyclerView.o) r7
            boolean r7 = r0.Q0(r1, r2, r5, r7)
            if (r7 == 0) goto L1a2
            r1.measure(r2, r5)
            goto L1a2
        L19f:
            r10 = 0
            r11 = 1073741824(0x40000000, float:2.0)
        L1a2:
            int r8 = r8 + 1
            goto L136
        L1a5:
            r10 = 0
            r4.f33106a = r6
            int r1 = r0.f33085M
            r12 = 1
            if (r1 != r12) goto L1c3
            int r1 = r3.f33115f
            r14 = -1
            if (r1 != r14) goto L1ba
            int r8 = r3.f33111b
            int r1 = r8 - r6
            r3 = r1
            r1 = r10
            r2 = r1
            goto L1d7
        L1ba:
            int r8 = r3.f33111b
            int r1 = r8 + r6
            r3 = r8
            r2 = r10
            r8 = r1
            r1 = r2
            goto L1d7
        L1c3:
            r14 = -1
            int r1 = r3.f33115f
            if (r1 != r14) goto L1d0
            int r8 = r3.f33111b
            int r1 = r8 - r6
            r2 = r8
        L1cd:
            r3 = r10
            r8 = r3
            goto L1d7
        L1d0:
            int r8 = r3.f33111b
            int r1 = r8 + r6
            r2 = r1
            r1 = r8
            goto L1cd
        L1d7:
            r7 = r10
        L1d8:
            if (r7 >= r13) goto L255
            android.view.View[] r5 = r0.f33060k0
            r5 = r5[r7]
            android.view.ViewGroup$LayoutParams r6 = r5.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r6 = (androidx.recyclerview.widget.GridLayoutManager.b) r6
            int r9 = r0.f33085M
            r12 = 1
            if (r9 != r12) goto L21e
            boolean r1 = r0.n1()
            if (r1 == 0) goto L20b
            int r1 = r0.getPaddingLeft()
            int[] r2 = r0.f33059j0
            int r9 = r0.f33058i0
            int r10 = r6.f33065e
            int r9 = r9 - r10
            r2 = r2[r9]
            int r1 = r1 + r2
            androidx.recyclerview.widget.z r2 = r0.f33087T
            int r2 = r2.d(r5)
            int r2 = r1 - r2
            r17 = r2
            r2 = r1
            r1 = r17
            goto L230
        L20b:
            int r1 = r0.getPaddingLeft()
            int[] r2 = r0.f33059j0
            int r9 = r6.f33065e
            r2 = r2[r9]
            int r1 = r1 + r2
            androidx.recyclerview.widget.z r2 = r0.f33087T
            int r2 = r2.d(r5)
            int r2 = r2 + r1
            goto L230
        L21e:
            int r3 = r0.getPaddingTop()
            int[] r8 = r0.f33059j0
            int r9 = r6.f33065e
            r8 = r8[r9]
            int r3 = r3 + r8
            androidx.recyclerview.widget.z r8 = r0.f33087T
            int r8 = r8.d(r5)
            int r8 = r8 + r3
        L230:
            androidx.recyclerview.widget.RecyclerView.n.b0(r5, r1, r3, r2, r8)
            androidx.recyclerview.widget.RecyclerView$D r9 = r6.f33269a
            boolean r9 = r9.j()
            if (r9 != 0) goto L243
            androidx.recyclerview.widget.RecyclerView$D r6 = r6.f33269a
            boolean r6 = r6.m()
            if (r6 == 0) goto L245
        L243:
            r12 = 1
            goto L247
        L245:
            r12 = 1
            goto L249
        L247:
            r4.f33108c = r12
        L249:
            boolean r6 = r4.f33109d
            boolean r5 = r5.hasFocusable()
            r5 = r5 | r6
            r4.f33109d = r5
            int r7 = r7 + 1
            goto L1d8
        L255:
            android.view.View[] r0 = r0.f33060k0
            r1 = 0
            java.util.Arrays.fill(r0, r1)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void p0(int r1, int r2) {
            r0 = this;
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r0.f33063n0
            r1.g()
            androidx.recyclerview.widget.GridLayoutManager$c r0 = r0.f33063n0
            android.util.SparseIntArray r0 = r0.f33068b
            r0.clear()
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void p1(androidx.recyclerview.widget.RecyclerView.u r5, androidx.recyclerview.widget.RecyclerView.z r6, androidx.recyclerview.widget.LinearLayoutManager.a r7, int r8) {
            r4 = this;
            r4.I1()
            int r0 = r6.b()
            if (r0 <= 0) goto L40
            boolean r0 = r6.f33309g
            if (r0 != 0) goto L40
            r0 = 1
            if (r8 != r0) goto L12
            r8 = r0
            goto L13
        L12:
            r8 = 0
        L13:
            int r1 = r7.f33102b
            int r1 = r4.E1(r1, r5, r6)
            if (r8 == 0) goto L2a
        L1b:
            if (r1 <= 0) goto L40
            int r8 = r7.f33102b
            if (r8 <= 0) goto L40
            int r8 = r8 + (-1)
            r7.f33102b = r8
            int r1 = r4.E1(r8, r5, r6)
            goto L1b
        L2a:
            int r8 = r6.b()
            int r8 = r8 - r0
            int r0 = r7.f33102b
        L31:
            if (r0 >= r8) goto L3e
            int r2 = r0 + 1
            int r3 = r4.E1(r2, r5, r6)
            if (r3 <= r1) goto L3e
            r0 = r2
            r1 = r3
            goto L31
        L3e:
            r7.f33102b = r0
        L40:
            r4.B1()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void q0(int r1, int r2) {
            r0 = this;
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r0.f33063n0
            r1.g()
            androidx.recyclerview.widget.GridLayoutManager$c r0 = r0.f33063n0
            android.util.SparseIntArray r0 = r0.f33068b
            r0.clear()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void s0(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3) {
            r0 = this;
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r0.f33063n0
            r1.g()
            androidx.recyclerview.widget.GridLayoutManager$c r0 = r0.f33063n0
            android.util.SparseIntArray r0 = r0.f33068b
            r0.clear()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean t(androidx.recyclerview.widget.RecyclerView.o r1) {
            r0 = this;
            boolean r0 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager.b
            return r0
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public void t0(androidx.recyclerview.widget.RecyclerView.u r8, androidx.recyclerview.widget.RecyclerView.z r9) {
            r7 = this;
            boolean r0 = r9.f33309g
            android.util.SparseIntArray r1 = r7.f33062m0
            android.util.SparseIntArray r2 = r7.f33061l0
            if (r0 == 0) goto L2c
            int r0 = r7.J()
            r3 = 0
        Ld:
            if (r3 >= r0) goto L2c
            android.view.View r4 = r7.I(r3)
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.recyclerview.widget.GridLayoutManager$b r4 = (androidx.recyclerview.widget.GridLayoutManager.b) r4
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f33269a
            int r5 = r5.d()
            int r6 = r4.f33066f
            r2.put(r5, r6)
            int r4 = r4.f33065e
            r1.put(r5, r4)
            int r3 = r3 + 1
            goto Ld
        L2c:
            super.t0(r8, r9)
            r2.clear()
            r1.clear()
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void u0(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            super.u0(r1)
            r1 = 0
            r0.f33057h0 = r1
            return
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void w1(boolean r1) {
            r0 = this;
            if (r1 != 0) goto L7
            r1 = 0
            super.w1(r1)
            return
        L7:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "GridLayoutManager does not support stack from end. Consider using reverse layout"
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int y(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.X0(r1)
            return r0
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int z(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.Y0(r1)
            return r0
    }
}
