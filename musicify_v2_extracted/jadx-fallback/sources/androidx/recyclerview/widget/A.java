package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class A extends androidx.recyclerview.widget.G {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.recyclerview.widget.y f33042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.recyclerview.widget.x f33043e;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.A f33044p;

        public a(androidx.recyclerview.widget.A r1, android.content.Context r2) {
                r0 = this;
                r0.f33044p = r1
                r0.<init>(r2)
                return
        }

        @Override // androidx.recyclerview.widget.t, androidx.recyclerview.widget.RecyclerView.y
        public final void e(android.view.View r3, androidx.recyclerview.widget.RecyclerView.z r4, androidx.recyclerview.widget.RecyclerView.y.a r5) {
                r2 = this;
                androidx.recyclerview.widget.A r4 = r2.f33044p
                androidx.recyclerview.widget.RecyclerView r0 = r4.f33052a
                androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
                int[] r3 = r4.c(r0, r3)
                r4 = 0
                r4 = r3[r4]
                r0 = 1
                r3 = r3[r0]
                int r0 = java.lang.Math.abs(r4)
                int r1 = java.lang.Math.abs(r3)
                int r0 = java.lang.Math.max(r0, r1)
                int r0 = r2.k(r0)
                if (r0 <= 0) goto L29
                android.view.animation.DecelerateInterpolator r2 = r2.f33592i
                r5.b(r4, r3, r0, r2)
            L29:
                return
        }

        @Override // androidx.recyclerview.widget.t
        public final float j(android.util.DisplayMetrics r1) {
                r0 = this;
                int r0 = r1.densityDpi
                float r0 = (float) r0
                r1 = 1120403456(0x42c80000, float:100.0)
                float r1 = r1 / r0
                return r1
        }

        @Override // androidx.recyclerview.widget.t
        public final int l(int r2) {
                r1 = this;
                r0 = 100
                int r1 = super.l(r2)
                int r1 = java.lang.Math.min(r0, r1)
                return r1
        }
    }

    public static int i(android.view.View r1, androidx.recyclerview.widget.z r2) {
            int r0 = r2.e(r1)
            int r1 = r2.c(r1)
            int r1 = r1 / 2
            int r1 = r1 + r0
            int r0 = r2.k()
            int r2 = r2.l()
            int r2 = r2 / 2
            int r2 = r2 + r0
            int r1 = r1 - r2
            return r1
    }

    public static android.view.View j(androidx.recyclerview.widget.RecyclerView.n r8, androidx.recyclerview.widget.z r9) {
            int r0 = r8.J()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r2 = r9.k()
            int r3 = r9.l()
            int r3 = r3 / 2
            int r3 = r3 + r2
            r2 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
        L17:
            if (r4 >= r0) goto L34
            android.view.View r5 = r8.I(r4)
            int r6 = r9.e(r5)
            int r7 = r9.c(r5)
            int r7 = r7 / 2
            int r7 = r7 + r6
            int r7 = r7 - r3
            int r6 = java.lang.Math.abs(r7)
            if (r6 >= r2) goto L31
            r1 = r5
            r2 = r6
        L31:
            int r4 = r4 + 1
            goto L17
        L34:
            return r1
    }

    @Override // androidx.recyclerview.widget.G
    public final int[] c(androidx.recyclerview.widget.RecyclerView.n r5, android.view.View r6) {
            r4 = this;
            r0 = 2
            int[] r0 = new int[r0]
            boolean r1 = r5.r()
            r2 = 0
            if (r1 == 0) goto L15
            androidx.recyclerview.widget.z r1 = r4.k(r5)
            int r1 = i(r6, r1)
            r0[r2] = r1
            goto L17
        L15:
            r0[r2] = r2
        L17:
            boolean r1 = r5.s()
            r3 = 1
            if (r1 == 0) goto L29
            androidx.recyclerview.widget.z r4 = r4.l(r5)
            int r4 = i(r6, r4)
            r0[r3] = r4
            return r0
        L29:
            r0[r3] = r2
            return r0
    }

    @Override // androidx.recyclerview.widget.G
    public final androidx.recyclerview.widget.RecyclerView.y e(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            boolean r2 = r2 instanceof androidx.recyclerview.widget.RecyclerView.y.b
            if (r2 != 0) goto L6
            r1 = 0
            return r1
        L6:
            androidx.recyclerview.widget.A$a r2 = new androidx.recyclerview.widget.A$a
            androidx.recyclerview.widget.RecyclerView r0 = r1.f33052a
            android.content.Context r0 = r0.getContext()
            r2.<init>(r1, r0)
            return r2
    }

    @Override // androidx.recyclerview.widget.G
    @android.annotation.SuppressLint({"UnknownNullness"})
    public android.view.View f(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            boolean r0 = r2.s()
            if (r0 == 0) goto Lf
            androidx.recyclerview.widget.z r1 = r1.l(r2)
            android.view.View r1 = j(r2, r1)
            return r1
        Lf:
            boolean r0 = r2.r()
            if (r0 == 0) goto L1e
            androidx.recyclerview.widget.z r1 = r1.k(r2)
            android.view.View r1 = j(r2, r1)
            return r1
        L1e:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.G
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final int g(androidx.recyclerview.widget.RecyclerView.n r12, int r13, int r14) {
            r11 = this;
            int r0 = r12.T()
            r1 = -1
            if (r0 != 0) goto L9
            goto La4
        L9:
            boolean r2 = r12.s()
            r3 = 0
            if (r2 == 0) goto L15
            androidx.recyclerview.widget.z r11 = r11.l(r12)
            goto L21
        L15:
            boolean r2 = r12.r()
            if (r2 == 0) goto L20
            androidx.recyclerview.widget.z r11 = r11.k(r12)
            goto L21
        L20:
            r11 = r3
        L21:
            if (r11 != 0) goto L25
            goto La4
        L25:
            int r2 = r12.J()
            r4 = 0
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 2147483647(0x7fffffff, float:NaN)
            r8 = r4
            r7 = r6
            r6 = r5
            r5 = r3
        L33:
            if (r8 >= r2) goto L4f
            android.view.View r9 = r12.I(r8)
            if (r9 != 0) goto L3c
            goto L4c
        L3c:
            int r10 = i(r9, r11)
            if (r10 > 0) goto L46
            if (r10 <= r6) goto L46
            r5 = r9
            r6 = r10
        L46:
            if (r10 < 0) goto L4c
            if (r10 >= r7) goto L4c
            r3 = r9
            r7 = r10
        L4c:
            int r8 = r8 + 1
            goto L33
        L4f:
            boolean r11 = r12.r()
            r2 = 1
            if (r11 == 0) goto L5c
            if (r13 <= 0) goto L5a
        L58:
            r11 = r2
            goto L5f
        L5a:
            r11 = r4
            goto L5f
        L5c:
            if (r14 <= 0) goto L5a
            goto L58
        L5f:
            if (r11 == 0) goto L68
            if (r3 == 0) goto L68
            int r11 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            return r11
        L68:
            if (r11 != 0) goto L71
            if (r5 == 0) goto L71
            int r11 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            return r11
        L71:
            if (r11 == 0) goto L74
            r3 = r5
        L74:
            if (r3 != 0) goto L77
            goto La4
        L77:
            int r13 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            int r14 = r12.T()
            boolean r3 = r12 instanceof androidx.recyclerview.widget.RecyclerView.y.b
            if (r3 == 0) goto L9a
            androidx.recyclerview.widget.RecyclerView$y$b r12 = (androidx.recyclerview.widget.RecyclerView.y.b) r12
            int r14 = r14 - r2
            android.graphics.PointF r12 = r12.a(r14)
            if (r12 == 0) goto L9a
            float r14 = r12.x
            r3 = 0
            int r14 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r14 < 0) goto L99
            float r12 = r12.y
            int r12 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r12 >= 0) goto L9a
        L99:
            r4 = r2
        L9a:
            if (r4 != r11) goto L9d
            r2 = r1
        L9d:
            int r13 = r13 + r2
            if (r13 < 0) goto La4
            if (r13 < r0) goto La3
            goto La4
        La3:
            return r13
        La4:
            return r1
    }

    public final androidx.recyclerview.widget.z k(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            androidx.recyclerview.widget.x r0 = r1.f33043e
            if (r0 == 0) goto L8
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            if (r0 == r2) goto Lf
        L8:
            androidx.recyclerview.widget.x r0 = new androidx.recyclerview.widget.x
            r0.<init>(r2)
            r1.f33043e = r0
        Lf:
            androidx.recyclerview.widget.x r1 = r1.f33043e
            return r1
    }

    public final androidx.recyclerview.widget.z l(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            androidx.recyclerview.widget.y r0 = r1.f33042d
            if (r0 == 0) goto L8
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            if (r0 == r2) goto Lf
        L8:
            androidx.recyclerview.widget.y r0 = new androidx.recyclerview.widget.y
            r0.<init>(r2)
            r1.f33042d = r0
        Lf:
            androidx.recyclerview.widget.y r1 = r1.f33042d
            return r1
    }
}
