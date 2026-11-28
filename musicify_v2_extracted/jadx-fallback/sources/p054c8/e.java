package p054c8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends p054c8.g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.content.Context f36620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.widget.Scroller f36621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.airbnb.epoxy.Carousel f36622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f36623k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.recyclerview.widget.t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final /* synthetic */ p054c8.e f36624p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView.n f36625q;

        public a(p054c8.e r1, androidx.recyclerview.widget.RecyclerView.n r2, android.content.Context r3) {
                r0 = this;
                r0.f36624p = r1
                r0.f36625q = r2
                r0.<init>(r3)
                return
        }

        @Override // androidx.recyclerview.widget.t, androidx.recyclerview.widget.RecyclerView.y
        public final void e(android.view.View r4, androidx.recyclerview.widget.RecyclerView.z r5, androidx.recyclerview.widget.RecyclerView.y.a r6) {
                r3 = this;
                java.lang.String r0 = "targetView"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r5, r0)
                androidx.recyclerview.widget.RecyclerView$n r5 = r3.f36625q
                c8.e r0 = r3.f36624p
                int[] r4 = r0.c(r5, r4)
                r5 = 0
                r5 = r4[r5]
                r0 = 1
                r4 = r4[r0]
                int r1 = java.lang.Math.abs(r5)
                int r1 = r3.k(r1)
                r2 = 1000(0x3e8, float:1.401E-42)
                int r1 = java.lang.Math.min(r2, r1)
                int r0 = java.lang.Math.max(r0, r1)
                android.view.animation.DecelerateInterpolator r3 = r3.f33592i
                r6.b(r5, r4, r0, r3)
                return
        }

        @Override // androidx.recyclerview.widget.t
        public final float j(android.util.DisplayMetrics r1) {
                r0 = this;
                java.lang.String r0 = "displayMetrics"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = r1.densityDpi
                float r0 = (float) r0
                r1 = 1120403456(0x42c80000, float:100.0)
                float r1 = r1 / r0
                return r1
        }
    }

    @Override // androidx.recyclerview.widget.G
    public final void b(androidx.recyclerview.widget.RecyclerView r6) {
            r5 = this;
            android.content.Context r0 = r6.getContext()
            r5.f36620h = r0
            android.widget.Scroller r0 = new android.widget.Scroller
            android.content.Context r1 = r5.f36620h
            r2 = 0
            java.lang.String r3 = "mCtx"
            if (r1 == 0) goto L37
            android.view.animation.DecelerateInterpolator r4 = new android.view.animation.DecelerateInterpolator
            r4.<init>()
            r0.<init>(r1, r4)
            r5.f36621i = r0
            android.content.Context r0 = r5.f36620h
            if (r0 == 0) goto L33
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r0 = r0.getBoolean(r1)
            r5.f36623k = r0
            r0 = r6
            com.airbnb.epoxy.Carousel r0 = (com.airbnb.epoxy.Carousel) r0
            r5.f36622j = r0
            super.b(r6)
            return
        L33:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L37:
            kotlin.jvm.internal.l.m(r3)
            throw r2
    }

    @Override // androidx.recyclerview.widget.u, androidx.recyclerview.widget.G
    public final int[] c(androidx.recyclerview.widget.RecyclerView.n r3, android.view.View r4) {
            r2 = this;
            java.lang.String r0 = "layoutManager"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "targetView"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 2
            int[] r0 = new int[r0]
            boolean r1 = r2.f36623k
            if (r1 != 0) goto L23
            androidx.recyclerview.widget.z r2 = r2.n(r3)
            int r3 = r4.getLeft()
            androidx.recyclerview.widget.x r2 = (androidx.recyclerview.widget.x) r2
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.f33603a
            int r2 = r2.getPaddingLeft()
        L21:
            int r3 = r3 - r2
            goto L30
        L23:
            androidx.recyclerview.widget.z r2 = r2.n(r3)
            int r3 = r4.getRight()
            int r2 = r2.g()
            goto L21
        L30:
            r2 = 0
            r0[r2] = r3
            return r0
    }

    @Override // androidx.recyclerview.widget.G
    public final int[] d(int r14, int r15) {
            r13 = this;
            r0 = 2
            int[] r1 = new int[r0]
            androidx.recyclerview.widget.x r2 = r13.f36627g
            if (r2 != 0) goto L8
            return r1
        L8:
            com.airbnb.epoxy.Carousel r3 = r13.f36622j
            if (r3 == 0) goto L14
            float r0 = r3.getNumViewsToShowOnScreen()
            int r0 = p347qi.a.b(r0)
        L14:
            int r3 = r2.g()
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.f33603a
            int r2 = r2.getPaddingLeft()
            int r3 = r3 - r2
            r2 = 1
            int r0 = java.lang.Math.max(r0, r2)
            int r10 = r3 / r0
            android.widget.Scroller r4 = r13.f36621i
            r0 = 0
            java.lang.String r3 = "mScroller"
            if (r4 == 0) goto L55
            int r9 = -r10
            r5 = 0
            r6 = 0
            r11 = 0
            r12 = 0
            r7 = r14
            r8 = r15
            r4.fling(r5, r6, r7, r8, r9, r10, r11, r12)
            android.widget.Scroller r14 = r13.f36621i
            if (r14 == 0) goto L51
            int r14 = r14.getFinalX()
            r15 = 0
            r1[r15] = r14
            android.widget.Scroller r13 = r13.f36621i
            if (r13 == 0) goto L4d
            int r13 = r13.getFinalY()
            r1[r2] = r13
            return r1
        L4d:
            kotlin.jvm.internal.l.m(r3)
            throw r0
        L51:
            kotlin.jvm.internal.l.m(r3)
            throw r0
        L55:
            kotlin.jvm.internal.l.m(r3)
            throw r0
    }

    @Override // androidx.recyclerview.widget.G
    public final androidx.recyclerview.widget.RecyclerView.y e(androidx.recyclerview.widget.RecyclerView.n r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.recyclerview.widget.RecyclerView.y.b
            if (r0 != 0) goto L9
            androidx.recyclerview.widget.RecyclerView$y r2 = super.e(r3)
            return r2
        L9:
            android.content.Context r0 = r2.f36620h
            if (r0 == 0) goto L13
            c8.e$a r1 = new c8.e$a
            r1.<init>(r2, r3, r0)
            return r1
        L13:
            java.lang.String r2 = "mCtx"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
    }

    @Override // androidx.recyclerview.widget.u, androidx.recyclerview.widget.G
    public final android.view.View f(androidx.recyclerview.widget.RecyclerView.n r9) {
            r8 = this;
            androidx.recyclerview.widget.z r0 = r8.n(r9)
            int r1 = r9.J()
            r2 = 0
            if (r1 != 0) goto Lc
            goto L43
        Lc:
            boolean r3 = r9 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r4 = 0
            if (r3 == 0) goto L44
            r3 = r9
            androidx.recyclerview.widget.LinearLayoutManager r3 = (androidx.recyclerview.widget.LinearLayoutManager) r3
            int r5 = r3.J()
            r6 = 1
            int r5 = r5 - r6
            r7 = -1
            android.view.View r5 = r3.h1(r5, r7, r6, r4)
            if (r5 != 0) goto L22
            goto L26
        L22:
            int r7 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
        L26:
            int r5 = r3.T()
            int r5 = r5 - r6
            if (r7 != r5) goto L2e
            goto L43
        L2e:
            int r5 = r3.f1()
            int r7 = r3.T()
            int r7 = r7 - r6
            if (r5 != r7) goto L44
            int r5 = r3.e1()
            int r3 = r3.f1()
            if (r5 != r3) goto L44
        L43:
            return r2
        L44:
            r3 = r0
            androidx.recyclerview.widget.x r3 = (androidx.recyclerview.widget.x) r3
            androidx.recyclerview.widget.RecyclerView$n r3 = r3.f33603a
            int r3 = r3.getPaddingLeft()
            int r0 = r0.g()
            r5 = 2147483647(0x7fffffff, float:NaN)
        L54:
            if (r4 >= r1) goto L7d
            android.view.View r6 = r9.I(r4)
            if (r6 == 0) goto L7a
            boolean r7 = r8.f36623k
            if (r7 != 0) goto L6e
            int r7 = r6.getLeft()
            int r7 = r7 - r3
            int r7 = java.lang.Math.abs(r7)
            if (r7 >= r5) goto L7a
        L6b:
            r2 = r6
            r5 = r7
            goto L7a
        L6e:
            int r7 = r6.getRight()
            int r7 = r7 - r0
            int r7 = java.lang.Math.abs(r7)
            if (r7 >= r5) goto L7a
            goto L6b
        L7a:
            int r4 = r4 + 1
            goto L54
        L7d:
            return r2
    }
}
