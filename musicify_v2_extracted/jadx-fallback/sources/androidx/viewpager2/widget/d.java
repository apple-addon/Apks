package androidx.viewpager2.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.viewpager2.widget.a f33995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.viewpager2.widget.ViewPager2 f33996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.viewpager2.widget.ViewPager2.k f33997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.recyclerview.widget.LinearLayoutManager f33998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.viewpager2.widget.d.a f34001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f34004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f34005k;
    public boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f34007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f34008c;
    }

    public d(androidx.viewpager2.widget.ViewPager2 r1) {
            r0 = this;
            r0.<init>()
            r0.f33996b = r1
            androidx.viewpager2.widget.ViewPager2$k r1 = r1.f33971k
            r0.f33997c = r1
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.getLayoutManager()
            androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
            r0.f33998d = r1
            androidx.viewpager2.widget.d$a r1 = new androidx.viewpager2.widget.d$a
            r1.<init>()
            r0.f34001g = r1
            r0.f()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(androidx.recyclerview.widget.RecyclerView r7, int r8) {
            r6 = this;
            int r7 = r6.f33999e
            r0 = -1
            r1 = 1
            if (r7 != r1) goto La
            int r2 = r6.f34000f
            if (r2 == r1) goto L27
        La:
            if (r8 != r1) goto L27
            r6.f33999e = r1
            int r7 = r6.f34003i
            if (r7 == r0) goto L17
            r6.f34002h = r7
            r6.f34003i = r0
            goto L23
        L17:
            int r7 = r6.f34002h
            if (r7 != r0) goto L23
            androidx.recyclerview.widget.LinearLayoutManager r7 = r6.f33998d
            int r7 = r7.e1()
            r6.f34002h = r7
        L23:
            r6.e(r1)
            return
        L27:
            r2 = 4
            r3 = 0
            if (r7 == r1) goto L30
            if (r7 != r2) goto L2e
            goto L30
        L2e:
            r4 = r3
            goto L31
        L30:
            r4 = r1
        L31:
            r5 = 2
            if (r4 == 0) goto L40
            if (r8 != r5) goto L40
            boolean r7 = r6.f34005k
            if (r7 == 0) goto L9e
            r6.e(r5)
            r6.f34004j = r1
            return
        L40:
            if (r7 == r1) goto L46
            if (r7 != r2) goto L45
            goto L46
        L45:
            r1 = r3
        L46:
            androidx.viewpager2.widget.d$a r7 = r6.f34001g
            if (r1 == 0) goto L77
            if (r8 != 0) goto L77
            r6.g()
            boolean r1 = r6.f34005k
            if (r1 != 0) goto L60
            int r1 = r7.f34006a
            if (r1 == r0) goto L71
            androidx.viewpager2.widget.a r2 = r6.f33995a
            if (r2 == 0) goto L71
            r4 = 0
            r2.b(r4, r1, r3)
            goto L71
        L60:
            int r1 = r7.f34008c
            if (r1 != 0) goto L77
            int r1 = r6.f34002h
            int r2 = r7.f34006a
            if (r1 == r2) goto L71
            androidx.viewpager2.widget.a r1 = r6.f33995a
            if (r1 == 0) goto L71
            r1.c(r2)
        L71:
            r6.e(r3)
            r6.f()
        L77:
            int r1 = r6.f33999e
            if (r1 != r5) goto L9e
            if (r8 != 0) goto L9e
            boolean r8 = r6.l
            if (r8 == 0) goto L9e
            r6.g()
            int r8 = r7.f34008c
            if (r8 != 0) goto L9e
            int r8 = r6.f34003i
            int r7 = r7.f34006a
            if (r8 == r7) goto L98
            if (r7 != r0) goto L91
            r7 = r3
        L91:
            androidx.viewpager2.widget.a r8 = r6.f33995a
            if (r8 == 0) goto L98
            r8.c(r7)
        L98:
            r6.e(r3)
            r6.f()
        L9e:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r6, int r7, int r8) {
            r5 = this;
            r6 = 1
            r5.f34005k = r6
            r5.g()
            boolean r0 = r5.f34004j
            androidx.viewpager2.widget.d$a r1 = r5.f34001g
            r2 = -1
            r3 = 0
            if (r0 == 0) goto L40
            r5.f34004j = r3
            if (r8 > 0) goto L28
            if (r8 != 0) goto L30
            if (r7 >= 0) goto L18
            r7 = r6
            goto L19
        L18:
            r7 = r3
        L19:
            androidx.viewpager2.widget.ViewPager2 r8 = r5.f33996b
            androidx.viewpager2.widget.ViewPager2$f r8 = r8.f33968g
            int r8 = r8.U()
            if (r8 != r6) goto L25
            r8 = r6
            goto L26
        L25:
            r8 = r3
        L26:
            if (r7 != r8) goto L30
        L28:
            int r7 = r1.f34008c
            if (r7 == 0) goto L30
            int r7 = r1.f34006a
            int r7 = r7 + r6
            goto L32
        L30:
            int r7 = r1.f34006a
        L32:
            r5.f34003i = r7
            int r8 = r5.f34002h
            if (r8 == r7) goto L50
            androidx.viewpager2.widget.a r8 = r5.f33995a
            if (r8 == 0) goto L50
            r8.c(r7)
            goto L50
        L40:
            int r7 = r5.f33999e
            if (r7 != 0) goto L50
            int r7 = r1.f34006a
            if (r7 != r2) goto L49
            r7 = r3
        L49:
            androidx.viewpager2.widget.a r8 = r5.f33995a
            if (r8 == 0) goto L50
            r8.c(r7)
        L50:
            int r7 = r1.f34006a
            if (r7 != r2) goto L55
            r7 = r3
        L55:
            float r8 = r1.f34007b
            int r0 = r1.f34008c
            androidx.viewpager2.widget.a r4 = r5.f33995a
            if (r4 == 0) goto L60
            r4.b(r8, r7, r0)
        L60:
            int r7 = r1.f34006a
            int r8 = r5.f34003i
            if (r7 == r8) goto L68
            if (r8 != r2) goto L76
        L68:
            int r7 = r1.f34008c
            if (r7 != 0) goto L76
            int r7 = r5.f34000f
            if (r7 == r6) goto L76
            r5.e(r3)
            r5.f()
        L76:
            return
    }

    public final void e(int r3) {
            r2 = this;
            int r0 = r2.f33999e
            r1 = 3
            if (r0 != r1) goto La
            int r0 = r2.f34000f
            if (r0 != 0) goto La
            goto L18
        La:
            int r0 = r2.f34000f
            if (r0 != r3) goto Lf
            goto L18
        Lf:
            r2.f34000f = r3
            androidx.viewpager2.widget.a r2 = r2.f33995a
            if (r2 == 0) goto L18
            r2.a(r3)
        L18:
            return
    }

    public final void f() {
            r4 = this;
            r0 = 0
            r4.f33999e = r0
            r4.f34000f = r0
            androidx.viewpager2.widget.d$a r1 = r4.f34001g
            r2 = -1
            r1.f34006a = r2
            r3 = 0
            r1.f34007b = r3
            r1.f34008c = r0
            r4.f34002h = r2
            r4.f34003i = r2
            r4.f34004j = r0
            r4.f34005k = r0
            r4.l = r0
            return
    }

    public final void g() {
            r12 = this;
            androidx.recyclerview.widget.LinearLayoutManager r0 = r12.f33998d
            int r1 = r0.e1()
            androidx.viewpager2.widget.d$a r2 = r12.f34001g
            r2.f34006a = r1
            r3 = 0
            r4 = 0
            r5 = -1
            if (r1 != r5) goto L16
            r2.f34006a = r5
            r2.f34007b = r4
            r2.f34008c = r3
            return
        L16:
            android.view.View r1 = r0.E(r1)
            if (r1 != 0) goto L23
            r2.f34006a = r5
            r2.f34007b = r4
            r2.f34008c = r3
            return
        L23:
            android.view.ViewGroup$LayoutParams r5 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r5 = (androidx.recyclerview.widget.RecyclerView.o) r5
            android.graphics.Rect r5 = r5.f33270b
            int r5 = r5.left
            android.view.ViewGroup$LayoutParams r6 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r6 = (androidx.recyclerview.widget.RecyclerView.o) r6
            android.graphics.Rect r6 = r6.f33270b
            int r6 = r6.right
            android.view.ViewGroup$LayoutParams r7 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r7 = (androidx.recyclerview.widget.RecyclerView.o) r7
            android.graphics.Rect r7 = r7.f33270b
            int r7 = r7.top
            android.view.ViewGroup$LayoutParams r8 = r1.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r8 = (androidx.recyclerview.widget.RecyclerView.o) r8
            android.graphics.Rect r8 = r8.f33270b
            int r8 = r8.bottom
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            boolean r10 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L61
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            int r10 = r9.leftMargin
            int r5 = r5 + r10
            int r10 = r9.rightMargin
            int r6 = r6 + r10
            int r10 = r9.topMargin
            int r7 = r7 + r10
            int r9 = r9.bottomMargin
            int r8 = r8 + r9
        L61:
            int r9 = r1.getHeight()
            int r9 = r9 + r7
            int r9 = r9 + r8
            int r8 = r1.getWidth()
            int r8 = r8 + r5
            int r8 = r8 + r6
            int r6 = r0.f33085M
            r10 = 1
            androidx.viewpager2.widget.ViewPager2$k r11 = r12.f33997c
            if (r6 != 0) goto L8b
            int r1 = r1.getLeft()
            int r1 = r1 - r5
            int r5 = r11.getPaddingLeft()
            int r1 = r1 - r5
            androidx.viewpager2.widget.ViewPager2 r12 = r12.f33996b
            androidx.viewpager2.widget.ViewPager2$f r12 = r12.f33968g
            int r12 = r12.U()
            if (r12 != r10) goto L89
            int r1 = -r1
        L89:
            r9 = r8
            goto L96
        L8b:
            int r12 = r1.getTop()
            int r12 = r12 - r7
            int r1 = r11.getPaddingTop()
            int r1 = r12 - r1
        L96:
            int r12 = -r1
            r2.f34008c = r12
            if (r12 >= 0) goto L163
            B5.b r12 = new B5.b
            int r12 = r0.J()
            if (r12 != 0) goto La5
            goto L132
        La5:
            int r1 = r0.f33085M
            if (r1 != 0) goto Lab
            r1 = r10
            goto Lac
        Lab:
            r1 = r3
        Lac:
            r4 = 2
            int[] r5 = new int[r4]
            r5[r10] = r4
            r5[r3] = r12
            java.lang.Class r4 = java.lang.Integer.TYPE
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r5)
            int[][] r4 = (int[][]) r4
            r5 = r3
        Lbc:
            if (r5 >= r12) goto L106
            android.view.View r6 = r0.I(r5)
            if (r6 == 0) goto Lfe
            android.view.ViewGroup$LayoutParams r7 = r6.getLayoutParams()
            boolean r8 = r7 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r8 == 0) goto Lcf
            android.view.ViewGroup$MarginLayoutParams r7 = (android.view.ViewGroup.MarginLayoutParams) r7
            goto Ld1
        Lcf:
            android.view.ViewGroup$MarginLayoutParams r7 = B5.b.f896a
        Ld1:
            r8 = r4[r5]
            if (r1 == 0) goto Ldd
            int r9 = r6.getLeft()
            int r11 = r7.leftMargin
        Ldb:
            int r9 = r9 - r11
            goto Le4
        Ldd:
            int r9 = r6.getTop()
            int r11 = r7.topMargin
            goto Ldb
        Le4:
            r8[r3] = r9
            r8 = r4[r5]
            if (r1 == 0) goto Lf2
            int r6 = r6.getRight()
            int r7 = r7.rightMargin
        Lf0:
            int r6 = r6 + r7
            goto Lf9
        Lf2:
            int r6 = r6.getBottom()
            int r7 = r7.bottomMargin
            goto Lf0
        Lf9:
            r8[r10] = r6
            int r5 = r5 + 1
            goto Lbc
        Lfe:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "null view contained in the view hierarchy"
            r12.<init>(r0)
            throw r12
        L106:
            B5.a r1 = new B5.a
            r1.<init>()
            java.util.Arrays.sort(r4, r1)
            r1 = r10
        L10f:
            if (r1 >= r12) goto L121
            int r5 = r1 + (-1)
            r5 = r4[r5]
            r5 = r5[r10]
            r6 = r4[r1]
            r6 = r6[r3]
            if (r5 == r6) goto L11e
            goto L138
        L11e:
            int r1 = r1 + 1
            goto L10f
        L121:
            r1 = r4[r3]
            r5 = r1[r10]
            r1 = r1[r3]
            int r5 = r5 - r1
            if (r1 > 0) goto L138
            int r12 = r12 - r10
            r12 = r4[r12]
            r12 = r12[r10]
            if (r12 >= r5) goto L132
            goto L138
        L132:
            int r12 = r0.J()
            if (r12 > r10) goto L153
        L138:
            int r12 = r0.J()
        L13c:
            if (r3 >= r12) goto L153
            android.view.View r1 = r0.I(r3)
            boolean r1 = B5.b.a(r1)
            if (r1 != 0) goto L14b
            int r3 = r3 + 1
            goto L13c
        L14b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started."
            r12.<init>(r0)
            throw r12
        L153:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.util.Locale r0 = java.util.Locale.US
            int r0 = r2.f34008c
            java.lang.String r1 = "Page can only be offset by a positive amount, not by "
            java.lang.String r0 = F9.c.a(r0, r1)
            r12.<init>(r0)
            throw r12
        L163:
            if (r9 != 0) goto L166
            goto L16a
        L166:
            float r12 = (float) r12
            float r0 = (float) r9
            float r4 = r12 / r0
        L16a:
            r2.f34007b = r4
            return
    }
}
