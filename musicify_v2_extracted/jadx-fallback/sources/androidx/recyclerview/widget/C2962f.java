package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2962f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.recyclerview.widget.B f33404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.recyclerview.widget.C2962f.a f33405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f33406c;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f33407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.recyclerview.widget.C2962f.a f33408b;

        public a() {
                r2 = this;
                r2.<init>()
                r0 = 0
                r2.f33407a = r0
                return
        }

        public final void a(int r5) {
                r4 = this;
                r0 = 64
                if (r5 < r0) goto Ld
                androidx.recyclerview.widget.f$a r4 = r4.f33408b
                if (r4 == 0) goto Lc
                int r5 = r5 - r0
                r4.a(r5)
            Lc:
                return
            Ld:
                long r0 = r4.f33407a
                r2 = 1
                long r2 = r2 << r5
                long r2 = ~r2
                long r0 = r0 & r2
                r4.f33407a = r0
                return
        }

        public final int b(int r5) {
                r4 = this;
                androidx.recyclerview.widget.f$a r0 = r4.f33408b
                r1 = 64
                r2 = 1
                if (r0 != 0) goto L1c
                if (r5 < r1) goto L11
                long r4 = r4.f33407a
                int r4 = java.lang.Long.bitCount(r4)
                return r4
            L11:
                long r0 = r4.f33407a
                long r4 = r2 << r5
                long r4 = r4 - r2
                long r4 = r4 & r0
                int r4 = java.lang.Long.bitCount(r4)
                return r4
            L1c:
                if (r5 >= r1) goto L29
                long r0 = r4.f33407a
                long r4 = r2 << r5
                long r4 = r4 - r2
                long r4 = r4 & r0
                int r4 = java.lang.Long.bitCount(r4)
                return r4
            L29:
                int r5 = r5 - r1
                int r5 = r0.b(r5)
                long r0 = r4.f33407a
                int r4 = java.lang.Long.bitCount(r0)
                int r4 = r4 + r5
                return r4
        }

        public final void c() {
                r1 = this;
                androidx.recyclerview.widget.f$a r0 = r1.f33408b
                if (r0 != 0) goto Lb
                androidx.recyclerview.widget.f$a r0 = new androidx.recyclerview.widget.f$a
                r0.<init>()
                r1.f33408b = r0
            Lb:
                return
        }

        public final boolean d(int r5) {
                r4 = this;
                r0 = 64
                if (r5 < r0) goto Lf
                r4.c()
                androidx.recyclerview.widget.f$a r4 = r4.f33408b
                int r5 = r5 - r0
                boolean r4 = r4.d(r5)
                return r4
            Lf:
                long r0 = r4.f33407a
                r2 = 1
                long r4 = r2 << r5
                long r4 = r4 & r0
                r0 = 0
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 == 0) goto L1e
                r4 = 1
                return r4
            L1e:
                r4 = 0
                return r4
        }

        public final void e(int r10, boolean r11) {
                r9 = this;
                r0 = 64
                if (r10 < r0) goto Le
                r9.c()
                androidx.recyclerview.widget.f$a r9 = r9.f33408b
                int r10 = r10 - r0
                r9.e(r10, r11)
                return
            Le:
                long r0 = r9.f33407a
                r2 = -9223372036854775808
                long r2 = r2 & r0
                r4 = 0
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L1d
                r2 = r4
                goto L1e
            L1d:
                r2 = r3
            L1e:
                r5 = 1
                long r7 = r5 << r10
                long r7 = r7 - r5
                long r5 = r0 & r7
                long r7 = ~r7
                long r0 = r0 & r7
                long r0 = r0 << r4
                long r0 = r0 | r5
                r9.f33407a = r0
                if (r11 == 0) goto L31
                r9.h(r10)
                goto L34
            L31:
                r9.a(r10)
            L34:
                if (r2 != 0) goto L3c
                androidx.recyclerview.widget.f$a r10 = r9.f33408b
                if (r10 == 0) goto L3b
                goto L3c
            L3b:
                return
            L3c:
                r9.c()
                androidx.recyclerview.widget.f$a r9 = r9.f33408b
                r9.e(r3, r2)
                return
        }

        public final boolean f(int r11) {
                r10 = this;
                r0 = 64
                if (r11 < r0) goto Lf
                r10.c()
                androidx.recyclerview.widget.f$a r10 = r10.f33408b
                int r11 = r11 - r0
                boolean r10 = r10.f(r11)
                return r10
            Lf:
                r0 = 1
                long r2 = r0 << r11
                long r4 = r10.f33407a
                long r6 = r4 & r2
                r8 = 0
                int r11 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                r6 = 1
                r7 = 0
                if (r11 == 0) goto L21
                r11 = r6
                goto L22
            L21:
                r11 = r7
            L22:
                long r8 = ~r2
                long r4 = r4 & r8
                r10.f33407a = r4
                long r2 = r2 - r0
                long r0 = r4 & r2
                long r2 = ~r2
                long r2 = r2 & r4
                long r2 = java.lang.Long.rotateRight(r2, r6)
                long r0 = r0 | r2
                r10.f33407a = r0
                androidx.recyclerview.widget.f$a r0 = r10.f33408b
                if (r0 == 0) goto L46
                boolean r0 = r0.d(r7)
                if (r0 == 0) goto L41
                r0 = 63
                r10.h(r0)
            L41:
                androidx.recyclerview.widget.f$a r10 = r10.f33408b
                r10.f(r7)
            L46:
                return r11
        }

        public final void g() {
                r2 = this;
                r0 = 0
                r2.f33407a = r0
                androidx.recyclerview.widget.f$a r2 = r2.f33408b
                if (r2 == 0) goto Lb
                r2.g()
            Lb:
                return
        }

        public final void h(int r5) {
                r4 = this;
                r0 = 64
                if (r5 < r0) goto Le
                r4.c()
                androidx.recyclerview.widget.f$a r4 = r4.f33408b
                int r5 = r5 - r0
                r4.h(r5)
                return
            Le:
                long r0 = r4.f33407a
                r2 = 1
                long r2 = r2 << r5
                long r0 = r0 | r2
                r4.f33407a = r0
                return
        }

        public final java.lang.String toString() {
                r3 = this;
                androidx.recyclerview.widget.f$a r0 = r3.f33408b
                if (r0 != 0) goto Lb
                long r0 = r3.f33407a
                java.lang.String r3 = java.lang.Long.toBinaryString(r0)
                return r3
            Lb:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                androidx.recyclerview.widget.f$a r1 = r3.f33408b
                java.lang.String r1 = r1.toString()
                r0.append(r1)
                java.lang.String r1 = "xx"
                r0.append(r1)
                long r1 = r3.f33407a
                java.lang.String r3 = java.lang.Long.toBinaryString(r1)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    public C2962f(androidx.recyclerview.widget.B r1) {
            r0 = this;
            r0.<init>()
            r0.f33404a = r1
            androidx.recyclerview.widget.f$a r1 = new androidx.recyclerview.widget.f$a
            r1.<init>()
            r0.f33405b = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f33406c = r1
            return
    }

    public final void a(android.view.View r3, int r4, boolean r5) {
            r2 = this;
            androidx.recyclerview.widget.B r0 = r2.f33404a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33045a
            if (r4 >= 0) goto Lb
            int r4 = r0.getChildCount()
            goto Lf
        Lb:
            int r4 = r2.f(r4)
        Lf:
            androidx.recyclerview.widget.f$a r1 = r2.f33405b
            r1.e(r4, r5)
            if (r5 == 0) goto L19
            r2.i(r3)
        L19:
            r0.addView(r3, r4)
            androidx.recyclerview.widget.RecyclerView$D r2 = androidx.recyclerview.widget.RecyclerView.O(r3)
            r0.X(r3)
            androidx.recyclerview.widget.RecyclerView$f r4 = r0.f33204y
            if (r4 == 0) goto L2c
            if (r2 == 0) goto L2c
            r4.q(r2)
        L2c:
            java.util.ArrayList r2 = r0.f33185i0
            if (r2 == 0) goto L46
            int r2 = r2.size()
            int r2 = r2 + (-1)
        L36:
            if (r2 < 0) goto L46
            java.util.ArrayList r4 = r0.f33185i0
            java.lang.Object r4 = r4.get(r2)
            androidx.recyclerview.widget.RecyclerView$p r4 = (androidx.recyclerview.widget.RecyclerView.p) r4
            r4.d(r3)
            int r2 = r2 + (-1)
            goto L36
        L46:
            return
    }

    public final void b(android.view.View r3, int r4, android.view.ViewGroup.LayoutParams r5, boolean r6) {
            r2 = this;
            androidx.recyclerview.widget.B r0 = r2.f33404a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33045a
            if (r4 >= 0) goto Lb
            int r4 = r0.getChildCount()
            goto Lf
        Lb:
            int r4 = r2.f(r4)
        Lf:
            androidx.recyclerview.widget.f$a r1 = r2.f33405b
            r1.e(r4, r6)
            if (r6 == 0) goto L19
            r2.i(r3)
        L19:
            androidx.recyclerview.widget.RecyclerView$D r2 = androidx.recyclerview.widget.RecyclerView.O(r3)
            if (r2 == 0) goto L46
            boolean r6 = r2.l()
            if (r6 != 0) goto L40
            boolean r6 = r2.q()
            if (r6 == 0) goto L2c
            goto L40
        L2c:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Called attach on a child which is not detached: "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = H.C1151a.c(r0, r4)
            r3.<init>(r2)
            throw r3
        L40:
            int r6 = r2.f33224j
            r6 = r6 & (-257(0xfffffffffffffeff, float:NaN))
            r2.f33224j = r6
        L46:
            androidx.recyclerview.widget.RecyclerView.b(r0, r3, r4, r5)
            return
    }

    public final void c(int r4) {
            r3 = this;
            int r4 = r3.f(r4)
            androidx.recyclerview.widget.f$a r0 = r3.f33405b
            r0.f(r4)
            androidx.recyclerview.widget.B r3 = r3.f33404a
            androidx.recyclerview.widget.RecyclerView r3 = r3.f33045a
            android.view.View r0 = r3.getChildAt(r4)
            if (r0 == 0) goto L3f
            androidx.recyclerview.widget.RecyclerView$D r0 = androidx.recyclerview.widget.RecyclerView.O(r0)
            if (r0 == 0) goto L3f
            boolean r1 = r0.l()
            if (r1 == 0) goto L3a
            boolean r1 = r0.q()
            if (r1 == 0) goto L26
            goto L3a
        L26:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "called detach on an already detached child "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r3 = H.C1151a.c(r3, r1)
            r4.<init>(r3)
            throw r4
        L3a:
            r1 = 256(0x100, float:3.59E-43)
            r0.a(r1)
        L3f:
            androidx.recyclerview.widget.RecyclerView.c(r3, r4)
            return
    }

    public final android.view.View d(int r1) {
            r0 = this;
            int r1 = r0.f(r1)
            androidx.recyclerview.widget.B r0 = r0.f33404a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33045a
            android.view.View r0 = r0.getChildAt(r1)
            return r0
    }

    public final int e() {
            r1 = this;
            androidx.recyclerview.widget.B r0 = r1.f33404a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33045a
            int r0 = r0.getChildCount()
            java.util.ArrayList r1 = r1.f33406c
            int r1 = r1.size()
            int r0 = r0 - r1
            return r0
    }

    public final int f(int r5) {
            r4 = this;
            if (r5 >= 0) goto L3
            goto L26
        L3:
            androidx.recyclerview.widget.B r0 = r4.f33404a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33045a
            int r0 = r0.getChildCount()
            r1 = r5
        Lc:
            if (r1 >= r0) goto L26
            androidx.recyclerview.widget.f$a r2 = r4.f33405b
            int r3 = r2.b(r1)
            int r3 = r1 - r3
            int r3 = r5 - r3
            if (r3 != 0) goto L24
        L1a:
            boolean r4 = r2.d(r1)
            if (r4 == 0) goto L23
            int r1 = r1 + 1
            goto L1a
        L23:
            return r1
        L24:
            int r1 = r1 + r3
            goto Lc
        L26:
            r4 = -1
            return r4
    }

    public final android.view.View g(int r1) {
            r0 = this;
            androidx.recyclerview.widget.B r0 = r0.f33404a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33045a
            android.view.View r0 = r0.getChildAt(r1)
            return r0
    }

    public final int h() {
            r0 = this;
            androidx.recyclerview.widget.B r0 = r0.f33404a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33045a
            int r0 = r0.getChildCount()
            return r0
    }

    public final void i(android.view.View r4) {
            r3 = this;
            java.util.ArrayList r0 = r3.f33406c
            r0.add(r4)
            androidx.recyclerview.widget.B r3 = r3.f33404a
            androidx.recyclerview.widget.RecyclerView$D r4 = androidx.recyclerview.widget.RecyclerView.O(r4)
            if (r4 == 0) goto L35
            int r0 = r4.f33230q
            r1 = -1
            android.view.View r2 = r4.f33215a
            if (r0 == r1) goto L17
            r4.f33229p = r0
            goto L1f
        L17:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            int r0 = r2.getImportantForAccessibility()
            r4.f33229p = r0
        L1f:
            androidx.recyclerview.widget.RecyclerView r3 = r3.f33045a
            boolean r0 = r3.T()
            r1 = 4
            if (r0 == 0) goto L30
            r4.f33230q = r1
            java.util.ArrayList r3 = r3.f33163X0
            r3.add(r4)
            return
        L30:
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            r2.setImportantForAccessibility(r1)
        L35:
            return
    }

    public final int j(android.view.View r3) {
            r2 = this;
            androidx.recyclerview.widget.B r0 = r2.f33404a
            androidx.recyclerview.widget.RecyclerView r0 = r0.f33045a
            int r3 = r0.indexOfChild(r3)
            r0 = -1
            if (r3 != r0) goto Lc
            goto L14
        Lc:
            androidx.recyclerview.widget.f$a r2 = r2.f33405b
            boolean r1 = r2.d(r3)
            if (r1 == 0) goto L15
        L14:
            return r0
        L15:
            int r2 = r2.b(r3)
            int r3 = r3 - r2
            return r3
    }

    public final void k(int r4) {
            r3 = this;
            int r4 = r3.f(r4)
            androidx.recyclerview.widget.B r0 = r3.f33404a
            androidx.recyclerview.widget.RecyclerView r1 = r0.f33045a
            android.view.View r1 = r1.getChildAt(r4)
            if (r1 != 0) goto Lf
            return
        Lf:
            androidx.recyclerview.widget.f$a r2 = r3.f33405b
            boolean r2 = r2.f(r4)
            if (r2 == 0) goto L1a
            r3.l(r1)
        L1a:
            r0.a(r4)
            return
    }

    public final void l(android.view.View r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f33406c
            boolean r0 = r0.remove(r3)
            if (r0 == 0) goto L2c
            androidx.recyclerview.widget.B r2 = r2.f33404a
            androidx.recyclerview.widget.RecyclerView$D r3 = androidx.recyclerview.widget.RecyclerView.O(r3)
            if (r3 == 0) goto L2c
            int r0 = r3.f33229p
            androidx.recyclerview.widget.RecyclerView r2 = r2.f33045a
            boolean r1 = r2.T()
            if (r1 == 0) goto L22
            r3.f33230q = r0
            java.util.ArrayList r2 = r2.f33163X0
            r2.add(r3)
            goto L29
        L22:
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            android.view.View r2 = r3.f33215a
            r2.setImportantForAccessibility(r0)
        L29:
            r2 = 0
            r3.f33229p = r2
        L2c:
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            androidx.recyclerview.widget.f$a r1 = r2.f33405b
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = ", hidden list:"
            r0.append(r1)
            java.util.ArrayList r2 = r2.f33406c
            int r2 = r2.size()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
