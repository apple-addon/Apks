package com.google.android.material.carousel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CarouselLayoutManager extends androidx.recyclerview.widget.RecyclerView.n implements androidx.recyclerview.widget.RecyclerView.y.b {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f54493M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54494Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f54495T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final com.google.android.material.carousel.CarouselLayoutManager.b f54496U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p147gf.i f54497V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.google.android.material.carousel.c f54498W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public com.google.android.material.carousel.b f54499X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f54500Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public java.util.HashMap f54501Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p147gf.f f54502a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.view.View.OnLayoutChangeListener f54503b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f54504c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f54505d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final int f54506e0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.View f54507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f54508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f54509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.google.android.material.carousel.CarouselLayoutManager.c f54510d;

        public a(android.view.View r1, float r2, float r3, com.google.android.material.carousel.CarouselLayoutManager.c r4) {
                r0 = this;
                r0.<init>()
                r0.f54507a = r1
                r0.f54508b = r2
                r0.f54509c = r3
                r0.f54510d = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends androidx.recyclerview.widget.RecyclerView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.Paint f54511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.List<com.google.android.material.carousel.b.C0633b> f54512b;

        public b() {
                r2 = this;
                r2.<init>()
                android.graphics.Paint r0 = new android.graphics.Paint
                r0.<init>()
                r2.f54511a = r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                r2.f54512b = r1
                r2 = 1084227584(0x40a00000, float:5.0)
                r0.setStrokeWidth(r2)
                r2 = -65281(0xffffffffffff00ff, float:NaN)
                r0.setColor(r2)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void h(android.graphics.Canvas r7, androidx.recyclerview.widget.RecyclerView r8) {
                r6 = this;
                android.graphics.Paint r5 = r6.f54511a
                android.content.res.Resources r0 = r8.getResources()
                r1 = 2131165836(0x7f07028c, float:1.79459E38)
                float r0 = r0.getDimension(r1)
                r5.setStrokeWidth(r0)
                java.util.List<com.google.android.material.carousel.b$b> r6 = r6.f54512b
                java.util.Iterator r6 = r6.iterator()
            L16:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L82
                java.lang.Object r0 = r6.next()
                com.google.android.material.carousel.b$b r0 = (com.google.android.material.carousel.b.C0633b) r0
                float r1 = r0.f54530c
                r2 = -65281(0xffffffffffff00ff, float:NaN)
                r3 = -16776961(0xffffffffff0000ff, float:-1.7014636E38)
                int r1 = p272n2.a.c(r1, r2, r3)
                r5.setColor(r1)
                androidx.recyclerview.widget.RecyclerView$n r1 = r8.getLayoutManager()
                com.google.android.material.carousel.CarouselLayoutManager r1 = (com.google.android.material.carousel.CarouselLayoutManager) r1
                boolean r1 = r1.h1()
                if (r1 == 0) goto L5f
                androidx.recyclerview.widget.RecyclerView$n r1 = r8.getLayoutManager()
                com.google.android.material.carousel.CarouselLayoutManager r1 = (com.google.android.material.carousel.CarouselLayoutManager) r1
                gf.f r1 = r1.f54502a0
                int r1 = r1.i()
                float r2 = (float) r1
                androidx.recyclerview.widget.RecyclerView$n r1 = r8.getLayoutManager()
                com.google.android.material.carousel.CarouselLayoutManager r1 = (com.google.android.material.carousel.CarouselLayoutManager) r1
                gf.f r1 = r1.f54502a0
                int r1 = r1.d()
                float r4 = (float) r1
                float r1 = r0.f54529b
                r3 = r1
                r0 = r7
                r0.drawLine(r1, r2, r3, r4, r5)
                goto L80
            L5f:
                androidx.recyclerview.widget.RecyclerView$n r1 = r8.getLayoutManager()
                com.google.android.material.carousel.CarouselLayoutManager r1 = (com.google.android.material.carousel.CarouselLayoutManager) r1
                gf.f r1 = r1.f54502a0
                int r1 = r1.f()
                float r1 = (float) r1
                androidx.recyclerview.widget.RecyclerView$n r2 = r8.getLayoutManager()
                com.google.android.material.carousel.CarouselLayoutManager r2 = (com.google.android.material.carousel.CarouselLayoutManager) r2
                gf.f r2 = r2.f54502a0
                int r2 = r2.g()
                float r3 = (float) r2
                float r2 = r0.f54529b
                r4 = r2
                r0 = r7
                r0.drawLine(r1, r2, r3, r4, r5)
            L80:
                r7 = r0
                goto L16
            L82:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.material.carousel.b.C0633b f54513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.android.material.carousel.b.C0633b f54514b;

        public c(com.google.android.material.carousel.b.C0633b r3, com.google.android.material.carousel.b.C0633b r4) {
                r2 = this;
                r2.<init>()
                float r0 = r3.f54528a
                float r1 = r4.f54528a
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 > 0) goto L10
                r2.f54513a = r3
                r2.f54514b = r4
                return
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                r2.<init>()
                throw r2
        }
    }

    public CarouselLayoutManager() {
            r3 = this;
            gf.i r0 = new gf.i
            r0.<init>()
            r3.<init>()
            com.google.android.material.carousel.CarouselLayoutManager$b r1 = new com.google.android.material.carousel.CarouselLayoutManager$b
            r1.<init>()
            r3.f54496U = r1
            r1 = 0
            r3.f54500Y = r1
            gf.b r2 = new gf.b
            r2.<init>(r3)
            r3.f54503b0 = r2
            r2 = -1
            r3.f54505d0 = r2
            r3.f54506e0 = r1
            r3.f54497V = r0
            r3.n1()
            r3.p1(r1)
            return
    }

    @android.annotation.SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            com.google.android.material.carousel.CarouselLayoutManager$b r3 = new com.google.android.material.carousel.CarouselLayoutManager$b
            r3.<init>()
            r0.f54496U = r3
            r3 = 0
            r0.f54500Y = r3
            gf.b r4 = new gf.b
            r4.<init>(r0)
            r0.f54503b0 = r4
            r4 = -1
            r0.f54505d0 = r4
            r0.f54506e0 = r3
            gf.i r4 = new gf.i
            r4.<init>()
            r0.f54497V = r4
            r0.n1()
            if (r2 == 0) goto L3e
            int[] r4 = We.a.f25040i
            android.content.res.TypedArray r1 = r1.obtainStyledAttributes(r2, r4)
            int r2 = r1.getInt(r3, r3)
            r0.f54506e0 = r2
            r0.n1()
            int r2 = r1.getInt(r3, r3)
            r0.p1(r2)
            r1.recycle()
        L3e:
            return
    }

    public static com.google.android.material.carousel.CarouselLayoutManager.c g1(java.util.List<com.google.android.material.carousel.b.C0633b> r13, float r14, boolean r15) {
            r0 = -1
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r2 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r3 = 0
            r6 = r0
            r7 = r6
            r8 = r7
            r9 = r8
            r4 = r2
            r5 = r3
            r2 = r1
            r3 = r2
        L10:
            int r10 = r13.size()
            if (r5 >= r10) goto L4c
            java.lang.Object r10 = r13.get(r5)
            com.google.android.material.carousel.b$b r10 = (com.google.android.material.carousel.b.C0633b) r10
            if (r15 == 0) goto L21
            float r10 = r10.f54529b
            goto L23
        L21:
            float r10 = r10.f54528a
        L23:
            float r11 = r10 - r14
            float r11 = java.lang.Math.abs(r11)
            int r12 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r12 > 0) goto L33
            int r12 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r12 > 0) goto L33
            r6 = r5
            r1 = r11
        L33:
            int r12 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r12 <= 0) goto L3d
            int r12 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r12 > 0) goto L3d
            r8 = r5
            r2 = r11
        L3d:
            int r11 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r11 > 0) goto L43
            r7 = r5
            r3 = r10
        L43:
            int r11 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r11 <= 0) goto L49
            r9 = r5
            r4 = r10
        L49:
            int r5 = r5 + 1
            goto L10
        L4c:
            if (r6 != r0) goto L4f
            r6 = r7
        L4f:
            if (r8 != r0) goto L52
            r8 = r9
        L52:
            com.google.android.material.carousel.CarouselLayoutManager$c r14 = new com.google.android.material.carousel.CarouselLayoutManager$c
            java.lang.Object r15 = r13.get(r6)
            com.google.android.material.carousel.b$b r15 = (com.google.android.material.carousel.b.C0633b) r15
            java.lang.Object r13 = r13.get(r8)
            com.google.android.material.carousel.b$b r13 = (com.google.android.material.carousel.b.C0633b) r13
            r14.<init>(r15, r13)
            return r14
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int A(androidx.recyclerview.widget.RecyclerView.z r3) {
            r2 = this;
            int r0 = r2.J()
            if (r0 == 0) goto L24
            com.google.android.material.carousel.c r0 = r2.f54498W
            if (r0 == 0) goto L24
            int r0 = r2.T()
            r1 = 1
            if (r0 > r1) goto L12
            goto L24
        L12:
            com.google.android.material.carousel.c r0 = r2.f54498W
            com.google.android.material.carousel.b r0 = r0.f54536a
            float r0 = r0.f54515a
            int r3 = r2.C(r3)
            float r3 = (float) r3
            float r0 = r0 / r3
            int r2 = r2.f33250L
            float r2 = (float) r2
            float r2 = r2 * r0
            int r2 = (int) r2
            return r2
        L24:
            r2 = 0
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int B(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.f54493M
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int C(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r1 = r0.f54495T
            int r0 = r0.f54494Q
            int r1 = r1 - r0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean E0(androidx.recyclerview.widget.RecyclerView r4, android.view.View r5, android.graphics.Rect r6, boolean r7, boolean r8) {
            r3 = this;
            com.google.android.material.carousel.c r6 = r3.f54498W
            r7 = 0
            if (r6 != 0) goto L6
            goto L18
        L6:
            int r6 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            int r8 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            com.google.android.material.carousel.b r8 = r3.d1(r8)
            int r6 = r3.f1(r6, r8)
            if (r6 != 0) goto L19
        L18:
            return r7
        L19:
            int r8 = r3.f54493M
            int r0 = r3.f54494Q
            int r1 = r3.f54495T
            int r2 = r8 + r6
            if (r2 >= r0) goto L26
            int r6 = r0 - r8
            goto L2a
        L26:
            if (r2 <= r1) goto L2a
            int r6 = r1 - r8
        L2a:
            com.google.android.material.carousel.c r2 = r3.f54498W
            int r8 = r8 + r6
            float r6 = (float) r8
            float r8 = (float) r0
            float r0 = (float) r1
            com.google.android.material.carousel.b r6 = r2.b(r6, r8, r0)
            int r5 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            int r5 = r3.f1(r5, r6)
            boolean r3 = r3.h1()
            if (r3 == 0) goto L46
            r4.scrollBy(r5, r7)
            goto L49
        L46:
            r4.scrollBy(r7, r5)
        L49:
            r3 = 1
            return r3
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final androidx.recyclerview.widget.RecyclerView.o F() {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView$o r1 = new androidx.recyclerview.widget.RecyclerView$o
            r0 = -2
            r1.<init>(r0, r0)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int G0(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r1 = this;
            boolean r0 = r1.h1()
            if (r0 == 0) goto Lb
            int r1 = r1.o1(r2, r3, r4)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void H0(int r3) {
            r2 = this;
            r2.f54505d0 = r3
            com.google.android.material.carousel.c r0 = r2.f54498W
            if (r0 != 0) goto L7
            return
        L7:
            com.google.android.material.carousel.b r0 = r2.d1(r3)
            int r0 = r2.e1(r3, r0)
            r2.f54493M = r0
            int r0 = r2.T()
            int r0 = r0 + (-1)
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            int r3 = Bd.c.f(r3, r1, r0)
            r2.f54500Y = r3
            com.google.android.material.carousel.c r3 = r2.f54498W
            r2.r1(r3)
            r2.F0()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int I0(int r2, androidx.recyclerview.widget.RecyclerView.u r3, androidx.recyclerview.widget.RecyclerView.z r4) {
            r1 = this;
            boolean r0 = r1.s()
            if (r0 == 0) goto Lb
            int r1 = r1.o1(r2, r3, r4)
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void N(android.graphics.Rect r5, android.view.View r6) {
            r4 = this;
            super.N(r5, r6)
            int r6 = r5.centerY()
            float r6 = (float) r6
            boolean r0 = r4.h1()
            if (r0 == 0) goto L13
            int r6 = r5.centerX()
            float r6 = (float) r6
        L13:
            com.google.android.material.carousel.b r0 = r4.f54499X
            java.util.List<com.google.android.material.carousel.b$b> r0 = r0.f54516b
            r1 = 1
            com.google.android.material.carousel.CarouselLayoutManager$c r0 = g1(r0, r6, r1)
            com.google.android.material.carousel.b$b r1 = r0.f54513a
            float r2 = r1.f54531d
            com.google.android.material.carousel.b$b r0 = r0.f54514b
            float r3 = r0.f54531d
            float r1 = r1.f54529b
            float r0 = r0.f54529b
            float r6 = Xe.b.b(r2, r3, r1, r0, r6)
            boolean r0 = r4.h1()
            r1 = 0
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == 0) goto L3d
            int r0 = r5.width()
            float r0 = (float) r0
            float r0 = r0 - r6
            float r0 = r0 / r2
            goto L3e
        L3d:
            r0 = r1
        L3e:
            boolean r4 = r4.h1()
            if (r4 == 0) goto L45
            goto L4d
        L45:
            int r4 = r5.height()
            float r4 = (float) r4
            float r4 = r4 - r6
            float r1 = r4 / r2
        L4d:
            int r4 = r5.left
            float r4 = (float) r4
            float r4 = r4 + r0
            int r4 = (int) r4
            int r6 = r5.top
            float r6 = (float) r6
            float r6 = r6 + r1
            int r6 = (int) r6
            int r2 = r5.right
            float r2 = (float) r2
            float r2 = r2 - r0
            int r0 = (int) r2
            int r2 = r5.bottom
            float r2 = (float) r2
            float r2 = r2 - r1
            int r1 = (int) r2
            r5.set(r4, r6, r0, r1)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void R0(androidx.recyclerview.widget.RecyclerView r2, int r3) {
            r1 = this;
            gf.c r0 = new gf.c
            android.content.Context r2 = r2.getContext()
            r0.<init>(r1, r2)
            r0.f33290a = r3
            r1.S0(r0)
            return
    }

    public final void U0(android.view.View r3, int r4, com.google.android.material.carousel.CarouselLayoutManager.a r5) {
            r2 = this;
            com.google.android.material.carousel.b r0 = r2.f54499X
            float r0 = r0.f54515a
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            r1 = 0
            r2.n(r3, r4, r1)
            float r4 = r5.f54509c
            float r1 = r4 - r0
            int r1 = (int) r1
            float r4 = r4 + r0
            int r4 = (int) r4
            gf.f r0 = r2.f54502a0
            r0.j(r3, r1, r4)
            com.google.android.material.carousel.CarouselLayoutManager$c r4 = r5.f54510d
            float r5 = r5.f54508b
            r2.q1(r3, r5, r4)
            return
    }

    public final float V0(float r1, float r2) {
            r0 = this;
            boolean r0 = r0.i1()
            if (r0 == 0) goto L8
            float r1 = r1 - r2
            return r1
        L8:
            float r1 = r1 + r2
            return r1
    }

    public final void W0(int r6, androidx.recyclerview.widget.RecyclerView.u r7, androidx.recyclerview.widget.RecyclerView.z r8) {
            r5 = this;
            float r0 = r5.Z0(r6)
        L4:
            int r1 = r8.b()
            if (r6 >= r1) goto L31
            com.google.android.material.carousel.CarouselLayoutManager$a r1 = r5.l1(r7, r0, r6)
            float r2 = r1.f54509c
            com.google.android.material.carousel.CarouselLayoutManager$c r3 = r1.f54510d
            boolean r4 = r5.j1(r2, r3)
            if (r4 == 0) goto L19
            goto L31
        L19:
            com.google.android.material.carousel.b r4 = r5.f54499X
            float r4 = r4.f54515a
            float r0 = r5.V0(r0, r4)
            boolean r2 = r5.k1(r2, r3)
            if (r2 == 0) goto L28
            goto L2e
        L28:
            android.view.View r2 = r1.f54507a
            r3 = -1
            r5.U0(r2, r3, r1)
        L2e:
            int r6 = r6 + 1
            goto L4
        L31:
            return
    }

    public final void X0(int r7, androidx.recyclerview.widget.RecyclerView.u r8) {
            r6 = this;
            float r0 = r6.Z0(r7)
        L4:
            if (r7 < 0) goto L32
            com.google.android.material.carousel.CarouselLayoutManager$a r1 = r6.l1(r8, r0, r7)
            com.google.android.material.carousel.CarouselLayoutManager$c r2 = r1.f54510d
            float r3 = r1.f54509c
            boolean r4 = r6.k1(r3, r2)
            if (r4 == 0) goto L15
            goto L32
        L15:
            com.google.android.material.carousel.b r4 = r6.f54499X
            float r4 = r4.f54515a
            boolean r5 = r6.i1()
            if (r5 == 0) goto L21
            float r0 = r0 + r4
            goto L22
        L21:
            float r0 = r0 - r4
        L22:
            boolean r2 = r6.j1(r3, r2)
            if (r2 == 0) goto L29
            goto L2f
        L29:
            android.view.View r2 = r1.f54507a
            r3 = 0
            r6.U0(r2, r3, r1)
        L2f:
            int r7 = r7 + (-1)
            goto L4
        L32:
            return
    }

    public final float Y0(android.view.View r6, float r7, com.google.android.material.carousel.CarouselLayoutManager.c r8) {
            r5 = this;
            com.google.android.material.carousel.b$b r0 = r8.f54513a
            float r1 = r0.f54529b
            com.google.android.material.carousel.b$b r8 = r8.f54514b
            float r2 = r8.f54529b
            float r3 = r0.f54528a
            float r4 = r8.f54528a
            float r1 = Xe.b.b(r1, r2, r3, r4, r7)
            com.google.android.material.carousel.b r2 = r5.f54499X
            com.google.android.material.carousel.b$b r2 = r2.b()
            if (r8 == r2) goto L22
            com.google.android.material.carousel.b r2 = r5.f54499X
            com.google.android.material.carousel.b$b r2 = r2.d()
            if (r0 != r2) goto L21
            goto L22
        L21:
            return r1
        L22:
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r6 = (androidx.recyclerview.widget.RecyclerView.o) r6
            gf.f r0 = r5.f54502a0
            float r6 = r0.b(r6)
            com.google.android.material.carousel.b r5 = r5.f54499X
            float r5 = r5.f54515a
            float r6 = r6 / r5
            float r7 = r7 - r4
            r5 = 1065353216(0x3f800000, float:1.0)
            float r8 = r8.f54530c
            float r5 = r5 - r8
            float r5 = r5 + r6
            float r5 = r5 * r7
            float r5 = r5 + r1
            return r5
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean Z() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final float Z0(int r3) {
            r2 = this;
            gf.f r0 = r2.f54502a0
            int r0 = r0.h()
            int r1 = r2.f54493M
            int r0 = r0 - r1
            float r0 = (float) r0
            com.google.android.material.carousel.b r1 = r2.f54499X
            float r1 = r1.f54515a
            float r3 = (float) r3
            float r1 = r1 * r3
            float r2 = r2.V0(r0, r1)
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y.b
    public final android.graphics.PointF a(int r2) {
            r1 = this;
            com.google.android.material.carousel.c r0 = r1.f54498W
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            com.google.android.material.carousel.b r0 = r1.d1(r2)
            int r2 = r1.e1(r2, r0)
            int r0 = r1.f54493M
            int r2 = r2 - r0
            boolean r1 = r1.h1()
            r0 = 0
            if (r1 == 0) goto L1f
            android.graphics.PointF r1 = new android.graphics.PointF
            float r2 = (float) r2
            r1.<init>(r2, r0)
            return r1
        L1f:
            android.graphics.PointF r1 = new android.graphics.PointF
            float r2 = (float) r2
            r1.<init>(r0, r2)
            return r1
    }

    public final void a1(androidx.recyclerview.widget.RecyclerView.u r6, androidx.recyclerview.widget.RecyclerView.z r7) {
            r5 = this;
        L0:
            int r0 = r5.J()
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L25
            android.view.View r0 = r5.I(r1)
            float r3 = r5.c1(r0)
            com.google.android.material.carousel.b r4 = r5.f54499X
            java.util.List<com.google.android.material.carousel.b$b> r4 = r4.f54516b
            com.google.android.material.carousel.CarouselLayoutManager$c r4 = g1(r4, r3, r2)
            boolean r3 = r5.k1(r3, r4)
            if (r3 == 0) goto L25
            r5.D0(r0)
            r6.j(r0)
            goto L0
        L25:
            int r0 = r5.J()
            int r0 = r0 - r2
            if (r0 < 0) goto L4e
            int r0 = r5.J()
            int r0 = r0 - r2
            android.view.View r0 = r5.I(r0)
            float r3 = r5.c1(r0)
            com.google.android.material.carousel.b r4 = r5.f54499X
            java.util.List<com.google.android.material.carousel.b$b> r4 = r4.f54516b
            com.google.android.material.carousel.CarouselLayoutManager$c r4 = g1(r4, r3, r2)
            boolean r3 = r5.j1(r3, r4)
            if (r3 == 0) goto L4e
            r5.D0(r0)
            r6.j(r0)
            goto L25
        L4e:
            int r0 = r5.J()
            if (r0 != 0) goto L60
            int r0 = r5.f54500Y
            int r0 = r0 - r2
            r5.X0(r0, r6)
            int r0 = r5.f54500Y
            r5.W0(r0, r6, r7)
            return
        L60:
            android.view.View r0 = r5.I(r1)
            int r0 = androidx.recyclerview.widget.RecyclerView.n.V(r0)
            int r1 = r5.J()
            int r1 = r1 - r2
            android.view.View r1 = r5.I(r1)
            int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            int r0 = r0 - r2
            r5.X0(r0, r6)
            int r1 = r1 + r2
            r5.W0(r1, r6, r7)
            return
    }

    public final int b1() {
            r1 = this;
            boolean r0 = r1.h1()
            if (r0 == 0) goto L9
            int r1 = r1.f33249H
            return r1
        L9:
            int r1 = r1.f33250L
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void c0(android.view.View r10) {
            r9 = this;
            boolean r0 = r10 instanceof p147gf.h
            if (r0 == 0) goto L7d
            android.view.ViewGroup$LayoutParams r0 = r10.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r0 = (androidx.recyclerview.widget.RecyclerView.o) r0
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r9.q(r1, r10)
            int r2 = r1.left
            int r3 = r1.right
            int r2 = r2 + r3
            int r3 = r1.top
            int r1 = r1.bottom
            int r3 = r3 + r1
            com.google.android.material.carousel.c r1 = r9.f54498W
            if (r1 == 0) goto L2b
            gf.f r4 = r9.f54502a0
            int r4 = r4.f58842a
            if (r4 != 0) goto L2b
            com.google.android.material.carousel.b r4 = r1.f54536a
            float r4 = r4.f54515a
            goto L2e
        L2b:
            int r4 = r0.width
            float r4 = (float) r4
        L2e:
            if (r1 == 0) goto L3c
            gf.f r5 = r9.f54502a0
            int r5 = r5.f58842a
            r6 = 1
            if (r5 != r6) goto L3c
            com.google.android.material.carousel.b r1 = r1.f54536a
            float r1 = r1.f54515a
            goto L3f
        L3c:
            int r1 = r0.height
            float r1 = (float) r1
        L3f:
            int r5 = r9.f33249H
            int r6 = r9.f33261x
            int r7 = r9.getPaddingLeft()
            int r8 = r9.getPaddingRight()
            int r8 = r8 + r7
            int r7 = r0.leftMargin
            int r8 = r8 + r7
            int r7 = r0.rightMargin
            int r8 = r8 + r7
            int r8 = r8 + r2
            int r2 = (int) r4
            boolean r4 = r9.h1()
            int r2 = androidx.recyclerview.widget.RecyclerView.n.K(r4, r5, r6, r8, r2)
            int r4 = r9.f33250L
            int r5 = r9.f33262y
            int r6 = r9.getPaddingTop()
            int r7 = r9.getPaddingBottom()
            int r7 = r7 + r6
            int r6 = r0.topMargin
            int r7 = r7 + r6
            int r0 = r0.bottomMargin
            int r7 = r7 + r0
            int r7 = r7 + r3
            int r0 = (int) r1
            boolean r9 = r9.s()
            int r9 = androidx.recyclerview.widget.RecyclerView.n.K(r9, r4, r5, r7, r0)
            r10.measure(r2, r9)
            return
        L7d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup."
            r9.<init>(r10)
            throw r9
    }

    public final float c1(android.view.View r2) {
            r1 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            super.N(r0, r2)
            boolean r1 = r1.h1()
            if (r1 == 0) goto L14
            int r1 = r0.centerX()
        L12:
            float r1 = (float) r1
            return r1
        L14:
            int r1 = r0.centerY()
            goto L12
    }

    public final com.google.android.material.carousel.b d1(int r4) {
            r3 = this;
            java.util.HashMap r0 = r3.f54501Z
            if (r0 == 0) goto L20
            int r1 = r3.T()
            int r1 = r1 + (-1)
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            int r4 = Bd.c.f(r4, r2, r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r0.get(r4)
            com.google.android.material.carousel.b r4 = (com.google.android.material.carousel.b) r4
            if (r4 == 0) goto L20
            return r4
        L20:
            com.google.android.material.carousel.c r3 = r3.f54498W
            com.google.android.material.carousel.b r3 = r3.f54536a
            return r3
    }

    public final int e1(int r3, com.google.android.material.carousel.b r4) {
            r2 = this;
            boolean r0 = r2.i1()
            r1 = 1073741824(0x40000000, float:2.0)
            if (r0 == 0) goto L1d
            int r2 = r2.b1()
            float r2 = (float) r2
            com.google.android.material.carousel.b$b r0 = r4.c()
            float r0 = r0.f54528a
            float r2 = r2 - r0
            float r3 = (float) r3
            float r4 = r4.f54515a
            float r3 = r3 * r4
            float r2 = r2 - r3
            float r4 = r4 / r1
            float r2 = r2 - r4
            int r2 = (int) r2
            return r2
        L1d:
            float r2 = (float) r3
            float r3 = r4.f54515a
            float r2 = r2 * r3
            com.google.android.material.carousel.b$b r3 = r4.a()
            float r3 = r3.f54528a
            float r2 = r2 - r3
            float r3 = r4.f54515a
            float r3 = r3 / r1
            float r3 = r3 + r2
            int r2 = (int) r3
            return r2
    }

    public final int f1(int r7, com.google.android.material.carousel.b r8) {
            r6 = this;
            int r0 = r8.f54518d
            int r0 = r0 + 1
            java.util.List<com.google.android.material.carousel.b$b> r1 = r8.f54516b
            int r2 = r8.f54517c
            java.util.List r0 = r1.subList(r2, r0)
            java.util.Iterator r0 = r0.iterator()
            r1 = 2147483647(0x7fffffff, float:NaN)
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L4b
            java.lang.Object r2 = r0.next()
            com.google.android.material.carousel.b$b r2 = (com.google.android.material.carousel.b.C0633b) r2
            float r3 = (float) r7
            float r4 = r8.f54515a
            float r3 = r3 * r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            float r4 = r4 + r3
            boolean r3 = r6.i1()
            if (r3 == 0) goto L38
            int r3 = r6.b1()
            float r3 = (float) r3
            float r2 = r2.f54528a
            float r3 = r3 - r2
            float r3 = r3 - r4
            int r2 = (int) r3
            goto L3c
        L38:
            float r2 = r2.f54528a
            float r4 = r4 - r2
            int r2 = (int) r4
        L3c:
            int r3 = r6.f54493M
            int r2 = r2 - r3
            int r3 = java.lang.Math.abs(r1)
            int r4 = java.lang.Math.abs(r2)
            if (r3 <= r4) goto L13
            r1 = r2
            goto L13
        L4b:
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void g0(androidx.recyclerview.widget.RecyclerView r6) {
            r5 = this;
            gf.i r0 = r5.f54497V
            android.content.Context r1 = r6.getContext()
            float r2 = r0.f58843a
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 <= 0) goto Le
            goto L19
        Le:
            android.content.res.Resources r2 = r1.getResources()
            r4 = 2131165841(0x7f070291, float:1.794591E38)
            float r2 = r2.getDimension(r4)
        L19:
            r0.f58843a = r2
            float r2 = r0.f58844b
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 <= 0) goto L22
            goto L2d
        L22:
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165840(0x7f070290, float:1.7945908E38)
            float r2 = r1.getDimension(r2)
        L2d:
            r0.f58844b = r2
            r5.n1()
            android.view.View$OnLayoutChangeListener r5 = r5.f54503b0
            r6.addOnLayoutChangeListener(r5)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void h0(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView.u r2) {
            r0 = this;
            android.view.View$OnLayoutChangeListener r0 = r0.f54503b0
            r1.removeOnLayoutChangeListener(r0)
            return
    }

    public final boolean h1() {
            r0 = this;
            gf.f r0 = r0.f54502a0
            int r0 = r0.f58842a
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final android.view.View i0(android.view.View r5, int r6, androidx.recyclerview.widget.RecyclerView.u r7, androidx.recyclerview.widget.RecyclerView.z r8) {
            r4 = this;
            int r8 = r4.J()
            if (r8 != 0) goto L8
            goto L89
        L8:
            gf.f r8 = r4.f54502a0
            int r8 = r8.f58842a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = -1
            r2 = 1
            if (r6 == r2) goto L33
            r3 = 2
            if (r6 == r3) goto L29
            r3 = 17
            if (r6 == r3) goto L38
            r3 = 33
            if (r6 == r3) goto L35
            r3 = 66
            if (r6 == r3) goto L2b
            r3 = 130(0x82, float:1.82E-43)
            if (r6 == r3) goto L27
        L25:
            r6 = r0
            goto L41
        L27:
            if (r8 != r2) goto L25
        L29:
            r6 = r2
            goto L41
        L2b:
            if (r8 != 0) goto L25
            boolean r6 = r4.i1()
            if (r6 == 0) goto L29
        L33:
            r6 = r1
            goto L41
        L35:
            if (r8 != r2) goto L25
            goto L33
        L38:
            if (r8 != 0) goto L25
            boolean r6 = r4.i1()
            if (r6 == 0) goto L33
            goto L29
        L41:
            if (r6 != r0) goto L44
            goto L89
        L44:
            r8 = 0
            if (r6 != r1) goto L7e
            int r5 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            if (r5 != 0) goto L4e
            goto L89
        L4e:
            android.view.View r5 = r4.I(r8)
            int r5 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            int r5 = r5 - r2
            if (r5 < 0) goto L6d
            int r6 = r4.T()
            if (r5 < r6) goto L60
            goto L6d
        L60:
            float r6 = r4.Z0(r5)
            com.google.android.material.carousel.CarouselLayoutManager$a r5 = r4.l1(r7, r6, r5)
            android.view.View r6 = r5.f54507a
            r4.U0(r6, r8, r5)
        L6d:
            boolean r5 = r4.i1()
            if (r5 == 0) goto L79
            int r5 = r4.J()
            int r8 = r5 + (-1)
        L79:
            android.view.View r4 = r4.I(r8)
            return r4
        L7e:
            int r5 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            int r6 = r4.T()
            int r6 = r6 - r2
            if (r5 != r6) goto L8b
        L89:
            r4 = 0
            return r4
        L8b:
            int r5 = r4.J()
            int r5 = r5 - r2
            android.view.View r5 = r4.I(r5)
            int r5 = androidx.recyclerview.widget.RecyclerView.n.V(r5)
            int r5 = r5 + r2
            if (r5 < 0) goto Laf
            int r6 = r4.T()
            if (r5 < r6) goto La2
            goto Laf
        La2:
            float r6 = r4.Z0(r5)
            com.google.android.material.carousel.CarouselLayoutManager$a r5 = r4.l1(r7, r6, r5)
            android.view.View r6 = r5.f54507a
            r4.U0(r6, r1, r5)
        Laf:
            boolean r5 = r4.i1()
            if (r5 == 0) goto Lb6
            goto Lbc
        Lb6:
            int r5 = r4.J()
            int r8 = r5 + (-1)
        Lbc:
            android.view.View r4 = r4.I(r8)
            return r4
    }

    public final boolean i1() {
            r1 = this;
            boolean r0 = r1.h1()
            if (r0 == 0) goto Le
            int r1 = r1.U()
            r0 = 1
            if (r1 != r0) goto Le
            return r0
        Le:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void j0(android.view.accessibility.AccessibilityEvent r2) {
            r1 = this;
            super.j0(r2)
            int r0 = r1.J()
            if (r0 <= 0) goto L26
            r0 = 0
            android.view.View r0 = r1.I(r0)
            int r0 = androidx.recyclerview.widget.RecyclerView.n.V(r0)
            r2.setFromIndex(r0)
            int r0 = r1.J()
            int r0 = r0 + (-1)
            android.view.View r1 = r1.I(r0)
            int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r1)
            r2.setToIndex(r1)
        L26:
            return
    }

    public final boolean j1(float r4, com.google.android.material.carousel.CarouselLayoutManager.c r5) {
            r3 = this;
            com.google.android.material.carousel.b$b r0 = r5.f54513a
            float r1 = r0.f54531d
            com.google.android.material.carousel.b$b r5 = r5.f54514b
            float r2 = r5.f54531d
            float r0 = r0.f54529b
            float r5 = r5.f54529b
            float r5 = Xe.b.b(r1, r2, r0, r5, r4)
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            boolean r0 = r3.i1()
            if (r0 == 0) goto L1b
            float r4 = r4 + r5
            goto L1c
        L1b:
            float r4 = r4 - r5
        L1c:
            boolean r5 = r3.i1()
            if (r5 == 0) goto L28
            r3 = 0
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L33
            goto L31
        L28:
            int r3 = r3.b1()
            float r3 = (float) r3
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L33
        L31:
            r3 = 1
            return r3
        L33:
            r3 = 0
            return r3
    }

    public final boolean k1(float r4, com.google.android.material.carousel.CarouselLayoutManager.c r5) {
            r3 = this;
            com.google.android.material.carousel.b$b r0 = r5.f54513a
            float r1 = r0.f54531d
            com.google.android.material.carousel.b$b r5 = r5.f54514b
            float r2 = r5.f54531d
            float r0 = r0.f54529b
            float r5 = r5.f54529b
            float r5 = Xe.b.b(r1, r2, r0, r5, r4)
            r0 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r0
            float r4 = r3.V0(r4, r5)
            boolean r5 = r3.i1()
            if (r5 == 0) goto L27
            int r3 = r3.b1()
            float r3 = (float) r3
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L2c
        L27:
            r3 = 0
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L2e
        L2c:
            r3 = 1
            return r3
        L2e:
            r3 = 0
            return r3
    }

    public final com.google.android.material.carousel.CarouselLayoutManager.a l1(androidx.recyclerview.widget.RecyclerView.u r2, float r3, int r4) {
            r1 = this;
            android.view.View r2 = r2.e(r4)
            r1.c0(r2)
            com.google.android.material.carousel.b r4 = r1.f54499X
            float r4 = r4.f54515a
            r0 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r0
            float r3 = r1.V0(r3, r4)
            com.google.android.material.carousel.b r4 = r1.f54499X
            java.util.List<com.google.android.material.carousel.b$b> r4 = r4.f54516b
            r0 = 0
            com.google.android.material.carousel.CarouselLayoutManager$c r4 = g1(r4, r3, r0)
            float r1 = r1.Y0(r2, r3, r4)
            com.google.android.material.carousel.CarouselLayoutManager$a r0 = new com.google.android.material.carousel.CarouselLayoutManager$a
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    public final void m1(androidx.recyclerview.widget.RecyclerView.u r31) {
            r30 = this;
            r0 = r30
            r1 = 0
            r2 = r31
            android.view.View r2 = r2.e(r1)
            r0.c0(r2)
            gf.i r3 = r0.f54497V
            r3.getClass()
            int r4 = r0.f33250L
            float r4 = (float) r4
            boolean r5 = r0.h1()
            if (r5 == 0) goto L1d
            int r4 = r0.f33249H
            float r4 = (float) r4
        L1d:
            r5 = r4
            android.view.ViewGroup$LayoutParams r4 = r2.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r4 = (androidx.recyclerview.widget.RecyclerView.o) r4
            int r6 = r4.topMargin
            int r7 = r4.bottomMargin
            int r6 = r6 + r7
            float r6 = (float) r6
            int r7 = r2.getMeasuredHeight()
            float r7 = (float) r7
            boolean r8 = r0.h1()
            if (r8 == 0) goto L40
            int r6 = r4.leftMargin
            int r4 = r4.rightMargin
            int r6 = r6 + r4
            float r6 = (float) r6
            int r4 = r2.getMeasuredWidth()
            float r7 = (float) r4
        L40:
            r4 = r6
            float r6 = r3.f58843a
            float r6 = r6 + r4
            float r8 = r3.f58844b
            float r8 = r8 + r4
            float r8 = java.lang.Math.max(r8, r6)
            float r9 = r7 + r4
            float r12 = java.lang.Math.min(r9, r5)
            r9 = 1077936128(0x40400000, float:3.0)
            float r7 = r7 / r9
            float r7 = r7 + r4
            float r9 = r6 + r4
            float r10 = r8 + r4
            float r7 = Bd.c.e(r7, r9, r10)
            float r9 = r12 + r7
            r14 = 1073741824(0x40000000, float:2.0)
            float r10 = r9 / r14
            int[] r9 = p147gf.i.f58845d
            float r11 = r6 * r14
            int r11 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            r15 = 1
            if (r11 >= 0) goto L70
            int[] r9 = new int[r15]
            r9[r1] = r1
        L70:
            int[] r11 = p147gf.i.f58846e
            int r13 = r0.f54506e0
            if (r13 != r15) goto L99
            int r13 = r9.length
            r31 = r14
            int[] r14 = new int[r13]
            r16 = r15
        L7d:
            r15 = 2
            if (r1 >= r13) goto L89
            r17 = r9[r1]
            int r17 = r17 * 2
            r14[r1] = r17
            int r1 = r1 + 1
            goto L7d
        L89:
            int[] r1 = new int[r15]
            r9 = 0
        L8c:
            if (r9 >= r15) goto L96
            r13 = r11[r9]
            int r13 = r13 * r15
            r1[r9] = r13
            int r9 = r9 + 1
            goto L8c
        L96:
            r11 = r1
            r9 = r14
            goto L9d
        L99:
            r31 = r14
            r16 = r15
        L9d:
            int r1 = r11.length
            r14 = 0
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
        La1:
            if (r14 >= r1) goto Lab
            r13 = r11[r14]
            if (r13 <= r15) goto La8
            r15 = r13
        La8:
            int r14 = r14 + 1
            goto La1
        Lab:
            float r1 = (float) r15
            float r1 = r1 * r10
            float r1 = r5 - r1
            int r13 = r9.length
            r14 = -2147483648(0xffffffff80000000, float:-0.0)
            r15 = 0
        Lb3:
            if (r15 >= r13) goto Lc1
            r17 = r1
            r1 = r9[r15]
            if (r1 <= r14) goto Lbc
            r14 = r1
        Lbc:
            int r15 = r15 + 1
            r1 = r17
            goto Lb3
        Lc1:
            r17 = r1
            float r1 = (float) r14
            float r1 = r1 * r8
            float r1 = r17 - r1
            float r1 = r1 / r12
            double r13 = (double) r1
            double r13 = java.lang.Math.floor(r13)
            r15 = r2
            r1 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r1 = java.lang.Math.max(r1, r13)
            int r1 = (int) r1
            float r2 = r5 / r12
            double r13 = (double) r2
            double r13 = java.lang.Math.ceil(r13)
            int r2 = (int) r13
            int r1 = r2 - r1
            int r1 = r1 + 1
            int[] r13 = new int[r1]
            r14 = 0
        Le4:
            if (r14 >= r1) goto Led
            int r17 = r2 - r14
            r13[r14] = r17
            int r14 = r14 + 1
            goto Le4
        Led:
            r29 = r7
            r7 = r6
            r6 = r29
            gf.a r1 = p147gf.a.a(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            int r2 = r1.f58832c
            int r9 = r1.f58833d
            int r2 = r2 + r9
            int r9 = r1.f58836g
            int r2 = r2 + r9
            r3.f58847c = r2
            int r2 = r0.T()
            int r3 = r1.f58832c
            int r11 = r1.f58833d
            int r13 = r3 + r11
            int r13 = r13 + r9
            int r13 = r13 - r2
            if (r13 <= 0) goto L116
            if (r3 > 0) goto L114
            r2 = r16
            if (r11 <= r2) goto L116
        L114:
            r2 = 1
            goto L117
        L116:
            r2 = 0
        L117:
            if (r13 <= 0) goto L12e
            int r3 = r1.f58832c
            if (r3 <= 0) goto L122
            int r3 = r3 + (-1)
            r1.f58832c = r3
            goto L12b
        L122:
            int r3 = r1.f58833d
            r11 = 1
            if (r3 <= r11) goto L12b
            int r3 = r3 + (-1)
            r1.f58833d = r3
        L12b:
            int r13 = r13 + (-1)
            goto L117
        L12e:
            if (r2 == 0) goto L145
            int r2 = r1.f58832c
            int[] r2 = new int[]{r2}
            int r1 = r1.f58833d
            int[] r11 = new int[]{r1}
            int[] r13 = new int[]{r9}
            r9 = r2
            gf.a r1 = p147gf.a.a(r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L145:
            android.content.Context r2 = r15.getContext()
            int r3 = r0.f54506e0
            r6 = 2131165838(0x7f07028e, float:1.7945904E38)
            r7 = 0
            r11 = 1
            if (r3 != r11) goto L29c
            android.content.res.Resources r2 = r2.getResources()
            float r2 = r2.getDimension(r6)
            float r2 = r2 + r4
            float r3 = r1.f58835f
            float r11 = java.lang.Math.min(r2, r3)
            float r2 = r11 / r31
            float r9 = r7 - r2
            float r3 = r1.f58831b
            int r6 = r1.f58832c
            float r3 = com.google.android.material.carousel.a.b(r7, r3, r6)
            float r6 = r1.f58831b
            int r8 = r1.f58832c
            float r8 = (float) r8
            float r8 = r8 / r31
            double r12 = (double) r8
            double r12 = java.lang.Math.floor(r12)
            int r8 = (int) r12
            float r6 = com.google.android.material.carousel.a.a(r3, r6, r8)
            float r8 = r1.f58831b
            int r10 = r1.f58832c
            float r6 = com.google.android.material.carousel.a.c(r10, r7, r6, r8)
            float r8 = r1.f58834e
            int r10 = r1.f58833d
            float r14 = com.google.android.material.carousel.a.b(r6, r8, r10)
            float r8 = r1.f58834e
            int r10 = r1.f58833d
            float r10 = (float) r10
            float r10 = r10 / r31
            double r12 = (double) r10
            double r12 = java.lang.Math.floor(r12)
            int r10 = (int) r12
            float r8 = com.google.android.material.carousel.a.a(r14, r8, r10)
            float r10 = r1.f58834e
            int r12 = r1.f58833d
            float r6 = com.google.android.material.carousel.a.c(r12, r6, r8, r10)
            float r8 = r1.f58835f
            int r10 = r1.f58836g
            float r15 = com.google.android.material.carousel.a.b(r6, r8, r10)
            float r8 = r1.f58835f
            float r8 = com.google.android.material.carousel.a.a(r15, r8, r10)
            float r12 = r1.f58835f
            float r6 = com.google.android.material.carousel.a.c(r10, r6, r8, r12)
            float r8 = r1.f58834e
            int r10 = r1.f58833d
            float r8 = com.google.android.material.carousel.a.b(r6, r8, r10)
            float r10 = r1.f58834e
            int r12 = r1.f58833d
            float r12 = (float) r12
            float r12 = r12 / r31
            double r12 = (double) r12
            double r12 = java.lang.Math.ceil(r12)
            int r12 = (int) r12
            float r10 = com.google.android.material.carousel.a.a(r8, r10, r12)
            float r12 = r1.f58834e
            int r13 = r1.f58833d
            float r6 = com.google.android.material.carousel.a.c(r13, r6, r10, r12)
            float r10 = r1.f58831b
            int r12 = r1.f58832c
            float r6 = com.google.android.material.carousel.a.b(r6, r10, r12)
            float r2 = r2 + r5
            float r10 = r1.f58835f
            float r10 = p147gf.g.a(r11, r10, r4)
            float r12 = r1.f58831b
            float r13 = r1.f58835f
            float r19 = p147gf.g.a(r12, r13, r4)
            float r12 = r1.f58834e
            float r13 = r1.f58835f
            float r4 = p147gf.g.a(r12, r13, r4)
            r18 = r8
            com.google.android.material.carousel.b$a r8 = new com.google.android.material.carousel.b$a
            float r12 = r1.f58835f
            r8.<init>(r12, r5)
            r12 = 0
            r13 = 1
            r5 = r18
            r8.a(r9, r10, r11, r12, r13)
            r17 = r8
            int r8 = r1.f58832c
            if (r8 <= 0) goto L227
            float r9 = r1.f58831b
            float r8 = (float) r8
            float r8 = r8 / r31
            double r12 = (double) r8
            double r12 = java.lang.Math.floor(r12)
            int r8 = (int) r12
            r22 = 0
            r18 = r3
            r21 = r8
            r20 = r9
            r17.c(r18, r19, r20, r21, r22)
        L227:
            r3 = r19
            int r8 = r1.f58833d
            if (r8 <= 0) goto L245
            float r9 = r1.f58834e
            float r8 = (float) r8
            float r8 = r8 / r31
            double r12 = (double) r8
            double r12 = java.lang.Math.floor(r12)
            int r8 = (int) r12
            r22 = 0
            r19 = r4
            r21 = r8
            r20 = r9
            r18 = r14
            r17.c(r18, r19, r20, r21, r22)
        L245:
            float r8 = r1.f58835f
            r22 = 1
            r19 = 0
            int r9 = r1.f58836g
            r20 = r8
            r21 = r9
            r18 = r15
            r17.c(r18, r19, r20, r21, r22)
            int r8 = r1.f58833d
            if (r8 <= 0) goto L272
            float r9 = r1.f58834e
            float r8 = (float) r8
            float r8 = r8 / r31
            double r12 = (double) r8
            double r12 = java.lang.Math.ceil(r12)
            int r8 = (int) r12
            r22 = 0
            r19 = r4
            r18 = r5
            r21 = r8
            r20 = r9
            r17.c(r18, r19, r20, r21, r22)
        L272:
            int r4 = r1.f58832c
            if (r4 <= 0) goto L28e
            float r1 = r1.f58831b
            float r4 = (float) r4
            float r4 = r4 / r31
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            r22 = 0
            r20 = r1
            r19 = r3
            r21 = r4
            r18 = r6
            r17.c(r18, r19, r20, r21, r22)
        L28e:
            r12 = 0
            r13 = 1
            r9 = r2
            r8 = r17
            r8.a(r9, r10, r11, r12, r13)
            com.google.android.material.carousel.b r1 = r17.d()
            goto L343
        L29c:
            android.content.res.Resources r2 = r2.getResources()
            float r2 = r2.getDimension(r6)
            float r2 = r2 + r4
            float r3 = r1.f58835f
            float r11 = java.lang.Math.min(r2, r3)
            float r2 = r11 / r31
            float r9 = r7 - r2
            float r3 = r1.f58835f
            int r6 = r1.f58836g
            float r3 = com.google.android.material.carousel.a.b(r7, r3, r6)
            float r8 = r1.f58835f
            float r8 = com.google.android.material.carousel.a.a(r3, r8, r6)
            float r10 = r1.f58835f
            float r6 = com.google.android.material.carousel.a.c(r6, r7, r8, r10)
            float r8 = r1.f58834e
            int r10 = r1.f58833d
            float r14 = com.google.android.material.carousel.a.b(r6, r8, r10)
            float r8 = r1.f58834e
            int r10 = r1.f58833d
            float r6 = com.google.android.material.carousel.a.c(r10, r6, r14, r8)
            float r8 = r1.f58831b
            int r10 = r1.f58832c
            float r6 = com.google.android.material.carousel.a.b(r6, r8, r10)
            float r2 = r2 + r5
            float r8 = r1.f58835f
            float r10 = p147gf.g.a(r11, r8, r4)
            float r8 = r1.f58831b
            float r12 = r1.f58835f
            float r15 = p147gf.g.a(r8, r12, r4)
            float r8 = r1.f58834e
            float r12 = r1.f58835f
            float r4 = p147gf.g.a(r8, r12, r4)
            com.google.android.material.carousel.b$a r8 = new com.google.android.material.carousel.b$a
            float r12 = r1.f58835f
            r8.<init>(r12, r5)
            r12 = 0
            r13 = 1
            r8.a(r9, r10, r11, r12, r13)
            r17 = r8
            float r5 = r1.f58835f
            r22 = 1
            r19 = 0
            int r8 = r1.f58836g
            r18 = r3
            r20 = r5
            r21 = r8
            r17.c(r18, r19, r20, r21, r22)
            int r3 = r1.f58833d
            if (r3 <= 0) goto L324
            float r3 = r1.f58834e
            r22 = 0
            r21 = 0
            r20 = r3
            r19 = r4
            r18 = r14
            r17.a(r18, r19, r20, r21, r22)
        L324:
            int r3 = r1.f58832c
            if (r3 <= 0) goto L337
            float r1 = r1.f58831b
            r22 = 0
            r20 = r1
            r21 = r3
            r18 = r6
            r19 = r15
            r17.c(r18, r19, r20, r21, r22)
        L337:
            r12 = 0
            r13 = 1
            r9 = r2
            r8 = r17
            r8.a(r9, r10, r11, r12, r13)
            com.google.android.material.carousel.b r1 = r17.d()
        L343:
            boolean r2 = r0.i1()
            if (r2 == 0) goto L399
            int r2 = r0.b1()
            float r2 = (float) r2
            com.google.android.material.carousel.b$a r8 = new com.google.android.material.carousel.b$a
            float r3 = r1.f54515a
            r8.<init>(r3, r2)
            com.google.android.material.carousel.b$b r3 = r1.d()
            float r3 = r3.f54529b
            float r2 = r2 - r3
            com.google.android.material.carousel.b$b r3 = r1.d()
            float r3 = r3.f54531d
            float r3 = r3 / r31
            float r2 = r2 - r3
            java.util.List<com.google.android.material.carousel.b$b> r3 = r1.f54516b
            int r4 = r3.size()
            r16 = 1
            int r4 = r4 + (-1)
        L36f:
            if (r4 < 0) goto L395
            java.lang.Object r5 = r3.get(r4)
            com.google.android.material.carousel.b$b r5 = (com.google.android.material.carousel.b.C0633b) r5
            float r11 = r5.f54531d
            float r6 = r11 / r31
            float r9 = r6 + r2
            int r6 = r1.f54517c
            if (r4 < r6) goto L387
            int r6 = r1.f54518d
            if (r4 > r6) goto L387
            r12 = 1
            goto L388
        L387:
            r12 = 0
        L388:
            float r10 = r5.f54530c
            boolean r13 = r5.f54532e
            r8.a(r9, r10, r11, r12, r13)
            float r5 = r5.f54531d
            float r2 = r2 + r5
            int r4 = r4 + (-1)
            goto L36f
        L395:
            com.google.android.material.carousel.b r1 = r8.d()
        L399:
            r8 = r1
            int r1 = r0.J()
            if (r1 <= 0) goto L3bc
            r1 = 0
            android.view.View r2 = r0.I(r1)
            android.view.ViewGroup$LayoutParams r1 = r2.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r1 = (androidx.recyclerview.widget.RecyclerView.o) r1
            gf.f r2 = r0.f54502a0
            int r2 = r2.f58842a
            if (r2 != 0) goto L3b7
            int r2 = r1.leftMargin
            int r1 = r1.rightMargin
        L3b5:
            int r1 = r1 + r2
            goto L3bd
        L3b7:
            int r2 = r1.topMargin
            int r1 = r1.bottomMargin
            goto L3b5
        L3bc:
            r1 = 0
        L3bd:
            float r1 = (float) r1
            androidx.recyclerview.widget.RecyclerView r2 = r0.f33252b
            if (r2 == 0) goto L3c8
            boolean r2 = r2.f33183h
            if (r2 == 0) goto L3c8
            r2 = 0
            goto L3dd
        L3c8:
            gf.i r2 = r0.f54497V
            r2.getClass()
            gf.f r2 = r0.f54502a0
            int r2 = r2.f58842a
            r11 = 1
            if (r2 != r11) goto L3d9
            int r2 = r0.getPaddingTop()
            goto L3dd
        L3d9:
            int r2 = r0.getPaddingLeft()
        L3dd:
            float r2 = (float) r2
            androidx.recyclerview.widget.RecyclerView r3 = r0.f33252b
            if (r3 == 0) goto L3e8
            boolean r3 = r3.f33183h
            if (r3 == 0) goto L3e8
            r3 = 0
            goto L3fd
        L3e8:
            gf.i r3 = r0.f54497V
            r3.getClass()
            gf.f r3 = r0.f54502a0
            int r3 = r3.f58842a
            r11 = 1
            if (r3 != r11) goto L3f9
            int r3 = r0.getPaddingBottom()
            goto L3fd
        L3f9:
            int r3 = r0.getPaddingRight()
        L3fd:
            float r3 = (float) r3
            com.google.android.material.carousel.c r4 = new com.google.android.material.carousel.c
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r5.add(r8)
            r6 = 0
        L409:
            java.util.List<com.google.android.material.carousel.b$b> r15 = r8.f54516b
            int r9 = r15.size()
            if (r6 >= r9) goto L41f
            java.lang.Object r9 = r15.get(r6)
            com.google.android.material.carousel.b$b r9 = (com.google.android.material.carousel.b.C0633b) r9
            boolean r9 = r9.f54532e
            if (r9 != 0) goto L41c
            goto L420
        L41c:
            int r6 = r6 + 1
            goto L409
        L41f:
            r6 = -1
        L420:
            boolean r9 = r0.h1()
            if (r9 == 0) goto L42b
            int r9 = r0.f33249H
        L428:
            float r9 = (float) r9
            r14 = r9
            goto L42e
        L42b:
            int r9 = r0.f33250L
            goto L428
        L42e:
            com.google.android.material.carousel.b$b r9 = r8.a()
            float r9 = r9.f54529b
            com.google.android.material.carousel.b$b r11 = r8.a()
            float r11 = r11.f54531d
            float r11 = r11 / r31
            float r9 = r9 - r11
            int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            r24 = 0
            int r11 = r8.f54518d
            int r12 = r8.f54517c
            if (r9 < 0) goto L46a
            com.google.android.material.carousel.b$b r9 = r8.a()
            r25 = r7
            r13 = 0
        L44e:
            int r7 = r15.size()
            if (r13 >= r7) goto L462
            java.lang.Object r7 = r15.get(r13)
            com.google.android.material.carousel.b$b r7 = (com.google.android.material.carousel.b.C0633b) r7
            boolean r10 = r7.f54532e
            if (r10 != 0) goto L45f
            goto L464
        L45f:
            int r13 = r13 + 1
            goto L44e
        L462:
            r7 = r24
        L464:
            if (r9 != r7) goto L468
            r7 = -1
            goto L46f
        L468:
            r7 = -1
            goto L46d
        L46a:
            r25 = r7
            goto L468
        L46d:
            if (r6 != r7) goto L481
        L46f:
            int r6 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r6 <= 0) goto L47b
            r6 = 1
            com.google.android.material.carousel.b r2 = com.google.android.material.carousel.c.f(r8, r2, r14, r6, r1)
            r5.add(r2)
        L47b:
            r26 = r11
            r27 = r12
            goto L54e
        L481:
            int r9 = r12 - r6
            com.google.android.material.carousel.b$b r10 = r8.b()
            float r10 = r10.f54529b
            com.google.android.material.carousel.b$b r13 = r8.b()
            float r13 = r13.f54531d
            float r13 = r13 / r31
            float r10 = r10 - r13
            if (r9 > 0) goto L4bb
            com.google.android.material.carousel.b$b r13 = r8.a()
            float r13 = r13.f54533f
            int r13 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            if (r13 <= 0) goto L4bb
            com.google.android.material.carousel.b$b r2 = r8.a()
            float r2 = r2.f54533f
            float r10 = r10 + r2
            r9 = 0
            r2 = r12
            int r12 = r8.f54517c
            r6 = r11
            r11 = r10
            r10 = 0
            int r13 = r8.f54518d
            r27 = r2
            r26 = r6
            com.google.android.material.carousel.b r2 = com.google.android.material.carousel.c.e(r8, r9, r10, r11, r12, r13, r14)
            r5.add(r2)
            goto L54e
        L4bb:
            r26 = r11
            r27 = r12
            r12 = r25
            r11 = 0
        L4c2:
            if (r11 >= r9) goto L54e
            r13 = 1
            java.lang.Object r16 = J3.C1330c.b(r13, r5)
            r17 = r13
            r13 = r16
            com.google.android.material.carousel.b r13 = (com.google.android.material.carousel.b) r13
            int r7 = r6 + r11
            int r16 = r15.size()
            int r18 = r16 + (-1)
            java.lang.Object r16 = r15.get(r7)
            r19 = r6
            r6 = r16
            com.google.android.material.carousel.b$b r6 = (com.google.android.material.carousel.b.C0633b) r6
            float r6 = r6.f54533f
            float r12 = r12 + r6
            int r7 = r7 + (-1)
            if (r7 < 0) goto L51b
            java.lang.Object r6 = r15.get(r7)
            com.google.android.material.carousel.b$b r6 = (com.google.android.material.carousel.b.C0633b) r6
            float r6 = r6.f54530c
            int r7 = r13.f54518d
            r17 = r6
        L4f4:
            java.util.List<com.google.android.material.carousel.b$b> r6 = r13.f54516b
            r28 = r9
            int r9 = r6.size()
            if (r7 >= r9) goto L512
            java.lang.Object r6 = r6.get(r7)
            com.google.android.material.carousel.b$b r6 = (com.google.android.material.carousel.b.C0633b) r6
            float r6 = r6.f54530c
            int r6 = (r17 > r6 ? 1 : (r17 == r6 ? 0 : -1))
            if (r6 != 0) goto L50d
            r6 = r7
            r7 = 1
            goto L518
        L50d:
            int r7 = r7 + 1
            r9 = r28
            goto L4f4
        L512:
            int r6 = r6.size()
            r7 = 1
            int r6 = r6 - r7
        L518:
            int r18 = r6 + (-1)
            goto L51e
        L51b:
            r28 = r9
            r7 = 1
        L51e:
            int r6 = r27 - r11
            int r21 = r6 + (-1)
            int r6 = r26 - r11
            int r22 = r6 + (-1)
            float r20 = r10 + r12
            r17 = r19
            r19 = r18
            r18 = r17
            r17 = r13
            r23 = r14
            com.google.android.material.carousel.b r6 = com.google.android.material.carousel.c.e(r17, r18, r19, r20, r21, r22, r23)
            int r9 = r28 + (-1)
            if (r11 != r9) goto L542
            int r9 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r9 <= 0) goto L542
            com.google.android.material.carousel.b r6 = com.google.android.material.carousel.c.f(r6, r2, r14, r7, r1)
        L542:
            r5.add(r6)
            int r11 = r11 + 1
            r6 = r18
            r9 = r28
            r7 = -1
            goto L4c2
        L54e:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r8)
            int r6 = r15.size()
            r16 = 1
            int r6 = r6 + (-1)
            r10 = r6
        L55f:
            if (r10 < 0) goto L56f
            java.lang.Object r6 = r15.get(r10)
            com.google.android.material.carousel.b$b r6 = (com.google.android.material.carousel.b.C0633b) r6
            boolean r6 = r6.f54532e
            if (r6 != 0) goto L56c
            goto L570
        L56c:
            int r10 = r10 + (-1)
            goto L55f
        L56f:
            r10 = -1
        L570:
            boolean r6 = r0.h1()
            if (r6 == 0) goto L57b
            int r6 = r0.f33249H
        L578:
            float r6 = (float) r6
            r14 = r6
            goto L57e
        L57b:
            int r6 = r0.f33250L
            goto L578
        L57e:
            int r6 = r0.f33250L
            boolean r7 = r0.h1()
            if (r7 == 0) goto L588
            int r6 = r0.f33249H
        L588:
            com.google.android.material.carousel.b$b r7 = r8.c()
            float r7 = r7.f54529b
            com.google.android.material.carousel.b$b r9 = r8.c()
            float r9 = r9.f54531d
            float r9 = r9 / r31
            float r9 = r9 + r7
            float r6 = (float) r6
            int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r6 > 0) goto L5bd
            com.google.android.material.carousel.b$b r6 = r8.c()
            int r7 = r15.size()
            r16 = 1
            int r7 = r7 + (-1)
        L5a8:
            if (r7 < 0) goto L5b8
            java.lang.Object r9 = r15.get(r7)
            com.google.android.material.carousel.b$b r9 = (com.google.android.material.carousel.b.C0633b) r9
            boolean r11 = r9.f54532e
            if (r11 != 0) goto L5b5
            goto L5ba
        L5b5:
            int r7 = r7 + (-1)
            goto L5a8
        L5b8:
            r9 = r24
        L5ba:
            if (r6 != r9) goto L5bd
            goto L5c0
        L5bd:
            r7 = -1
            if (r10 != r7) goto L5ce
        L5c0:
            int r6 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r6 <= 0) goto L683
            r6 = 0
            com.google.android.material.carousel.b r1 = com.google.android.material.carousel.c.f(r8, r3, r14, r6, r1)
            r2.add(r1)
            goto L683
        L5ce:
            int r6 = r10 - r26
            com.google.android.material.carousel.b$b r7 = r8.b()
            float r7 = r7.f54529b
            com.google.android.material.carousel.b$b r9 = r8.b()
            float r9 = r9.f54531d
            float r9 = r9 / r31
            float r7 = r7 - r9
            if (r6 > 0) goto L602
            com.google.android.material.carousel.b$b r9 = r8.c()
            float r9 = r9.f54533f
            int r9 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r9 <= 0) goto L602
            com.google.android.material.carousel.b$b r1 = r8.c()
            float r1 = r1.f54533f
            float r11 = r7 - r1
            r9 = 0
            int r12 = r8.f54517c
            r10 = 0
            int r13 = r8.f54518d
            com.google.android.material.carousel.b r1 = com.google.android.material.carousel.c.e(r8, r9, r10, r11, r12, r13, r14)
            r2.add(r1)
            goto L683
        L602:
            r11 = r25
            r9 = 0
        L605:
            if (r9 >= r6) goto L683
            r13 = 1
            java.lang.Object r12 = J3.C1330c.b(r13, r2)
            com.google.android.material.carousel.b r12 = (com.google.android.material.carousel.b) r12
            r16 = r13
            int r13 = r10 - r9
            java.lang.Object r17 = r15.get(r13)
            r31 = r6
            r6 = r17
            com.google.android.material.carousel.b$b r6 = (com.google.android.material.carousel.b.C0633b) r6
            float r6 = r6.f54533f
            float r11 = r11 + r6
            int r13 = r13 + 1
            int r6 = r15.size()
            if (r13 >= r6) goto L654
            java.lang.Object r6 = r15.get(r13)
            com.google.android.material.carousel.b$b r6 = (com.google.android.material.carousel.b.C0633b) r6
            float r6 = r6.f54530c
            int r13 = r12.f54517c
            int r13 = r13 + (-1)
        L633:
            if (r13 < 0) goto L64d
            r17 = r6
            java.util.List<com.google.android.material.carousel.b$b> r6 = r12.f54516b
            java.lang.Object r6 = r6.get(r13)
            com.google.android.material.carousel.b$b r6 = (com.google.android.material.carousel.b.C0633b) r6
            float r6 = r6.f54530c
            int r6 = (r17 > r6 ? 1 : (r17 == r6 ? 0 : -1))
            if (r6 != 0) goto L648
        L645:
            r16 = 1
            goto L64f
        L648:
            int r13 = r13 + (-1)
            r6 = r17
            goto L633
        L64d:
            r13 = 0
            goto L645
        L64f:
            int r6 = r13 + 1
            r19 = r6
            goto L656
        L654:
            r19 = 0
        L656:
            int r6 = r27 + r9
            int r21 = r6 + 1
            int r6 = r26 + r9
            int r22 = r6 + 1
            float r20 = r7 - r11
            r18 = r10
            r17 = r12
            r23 = r14
            com.google.android.material.carousel.b r6 = com.google.android.material.carousel.c.e(r17, r18, r19, r20, r21, r22, r23)
            int r10 = r31 + (-1)
            if (r9 != r10) goto L678
            int r10 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r10 <= 0) goto L678
            r10 = 0
            com.google.android.material.carousel.b r6 = com.google.android.material.carousel.c.f(r6, r3, r14, r10, r1)
            goto L679
        L678:
            r10 = 0
        L679:
            r2.add(r6)
            int r9 = r9 + 1
            r6 = r31
            r10 = r18
            goto L605
        L683:
            r4.<init>(r8, r5, r2)
            r0.f54498W = r4
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void n0(int r1, int r2) {
            r0 = this;
            r0.s1()
            return
    }

    public final void n1() {
            r1 = this;
            r0 = 0
            r1.f54498W = r0
            r1.F0()
            return
    }

    public final int o1(int r12, androidx.recyclerview.widget.RecyclerView.u r13, androidx.recyclerview.widget.RecyclerView.z r14) {
            r11 = this;
            int r0 = r11.J()
            r1 = 0
            if (r0 == 0) goto La3
            if (r12 != 0) goto Lb
            goto La3
        Lb:
            com.google.android.material.carousel.c r0 = r11.f54498W
            if (r0 != 0) goto L12
            r11.m1(r13)
        L12:
            int r0 = r11.f54493M
            int r2 = r11.f54494Q
            int r3 = r11.f54495T
            int r4 = r0 + r12
            if (r4 >= r2) goto L1f
            int r12 = r2 - r0
            goto L23
        L1f:
            if (r4 <= r3) goto L23
            int r12 = r3 - r0
        L23:
            int r0 = r0 + r12
            r11.f54493M = r0
            com.google.android.material.carousel.c r0 = r11.f54498W
            r11.r1(r0)
            com.google.android.material.carousel.b r0 = r11.f54499X
            float r0 = r0.f54515a
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r2
            android.view.View r2 = r11.I(r1)
            int r2 = androidx.recyclerview.widget.RecyclerView.n.V(r2)
            float r2 = r11.Z0(r2)
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            boolean r4 = r11.i1()
            if (r4 == 0) goto L52
            com.google.android.material.carousel.b r4 = r11.f54499X
            com.google.android.material.carousel.b$b r4 = r4.c()
            float r4 = r4.f54529b
            goto L5a
        L52:
            com.google.android.material.carousel.b r4 = r11.f54499X
            com.google.android.material.carousel.b$b r4 = r4.a()
            float r4 = r4.f54529b
        L5a:
            r5 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r6 = r1
        L5e:
            int r7 = r11.J()
            if (r6 >= r7) goto L9f
            android.view.View r7 = r11.I(r6)
            float r8 = r11.V0(r2, r0)
            com.google.android.material.carousel.b r9 = r11.f54499X
            java.util.List<com.google.android.material.carousel.b$b> r9 = r9.f54516b
            com.google.android.material.carousel.CarouselLayoutManager$c r9 = g1(r9, r8, r1)
            float r10 = r11.Y0(r7, r8, r9)
            super.N(r3, r7)
            r11.q1(r7, r8, r9)
            gf.f r8 = r11.f54502a0
            r8.l(r7, r3, r0, r10)
            float r8 = r4 - r10
            float r8 = java.lang.Math.abs(r8)
            int r9 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r9 >= 0) goto L94
            int r5 = androidx.recyclerview.widget.RecyclerView.n.V(r7)
            r11.f54505d0 = r5
            r5 = r8
        L94:
            com.google.android.material.carousel.b r7 = r11.f54499X
            float r7 = r7.f54515a
            float r2 = r11.V0(r2, r7)
            int r6 = r6 + 1
            goto L5e
        L9f:
            r11.a1(r13, r14)
            return r12
        La3:
            return r1
    }

    public final void p1(int r3) {
            r2 = this;
            r0 = 1
            if (r3 == 0) goto L12
            if (r3 != r0) goto L6
            goto L12
        L6:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "invalid orientation:"
            java.lang.String r3 = F9.c.a(r3, r0)
            r2.<init>(r3)
            throw r2
        L12:
            r1 = 0
            r2.o(r1)
            gf.f r1 = r2.f54502a0
            if (r1 == 0) goto L20
            int r1 = r1.f58842a
            if (r3 == r1) goto L1f
            goto L20
        L1f:
            return
        L20:
            if (r3 == 0) goto L32
            if (r3 != r0) goto L2a
            gf.d r3 = new gf.d
            r3.<init>(r2)
            goto L37
        L2a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "invalid orientation"
            r2.<init>(r3)
            throw r2
        L32:
            gf.e r3 = new gf.e
            r3.<init>(r2)
        L37:
            r2.f54502a0 = r3
            r2.n1()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void q0(int r1, int r2) {
            r0 = this;
            r0.s1()
            return
    }

    public final void q1(android.view.View r9, float r10, com.google.android.material.carousel.CarouselLayoutManager.c r11) {
            r8 = this;
            boolean r0 = r9 instanceof p147gf.h
            if (r0 != 0) goto L5
            return
        L5:
            com.google.android.material.carousel.b$b r0 = r11.f54513a
            float r1 = r0.f54530c
            com.google.android.material.carousel.b$b r2 = r11.f54514b
            float r3 = r2.f54530c
            float r0 = r0.f54528a
            float r2 = r2.f54528a
            float r0 = Xe.b.b(r1, r3, r0, r2, r10)
            int r1 = r9.getHeight()
            float r1 = (float) r1
            int r2 = r9.getWidth()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r4 = r2 / r3
            r5 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            float r4 = Xe.b.b(r5, r4, r5, r6, r0)
            float r7 = r1 / r3
            float r0 = Xe.b.b(r5, r7, r5, r6, r0)
            gf.f r5 = r8.f54502a0
            android.graphics.RectF r0 = r5.c(r1, r2, r0, r4)
            float r10 = r8.Y0(r9, r10, r11)
            float r11 = r0.height()
            float r11 = r11 / r3
            float r11 = r10 - r11
            float r1 = r0.height()
            float r1 = r1 / r3
            float r1 = r1 + r10
            float r2 = r0.width()
            float r2 = r2 / r3
            float r2 = r10 - r2
            float r4 = r0.width()
            float r4 = r4 / r3
            float r4 = r4 + r10
            android.graphics.RectF r10 = new android.graphics.RectF
            r10.<init>(r2, r11, r4, r1)
            android.graphics.RectF r11 = new android.graphics.RectF
            gf.f r1 = r8.f54502a0
            int r1 = r1.f()
            float r1 = (float) r1
            gf.f r2 = r8.f54502a0
            int r2 = r2.i()
            float r2 = (float) r2
            gf.f r3 = r8.f54502a0
            int r3 = r3.g()
            float r3 = (float) r3
            gf.f r4 = r8.f54502a0
            int r4 = r4.d()
            float r4 = (float) r4
            r11.<init>(r1, r2, r3, r4)
            gf.i r1 = r8.f54497V
            r1.getClass()
            gf.f r1 = r8.f54502a0
            r1.a(r0, r10, r11)
            gf.f r8 = r8.f54502a0
            r8.k(r0, r10, r11)
            gf.h r9 = (p147gf.h) r9
            r9.a()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean r() {
            r0 = this;
            boolean r0 = r0.h1()
            return r0
    }

    public final void r1(com.google.android.material.carousel.c r4) {
            r3 = this;
            int r0 = r3.f54495T
            int r1 = r3.f54494Q
            if (r0 > r1) goto L18
            boolean r0 = r3.i1()
            if (r0 == 0) goto L11
            com.google.android.material.carousel.b r4 = r4.a()
            goto L15
        L11:
            com.google.android.material.carousel.b r4 = r4.c()
        L15:
            r3.f54499X = r4
            goto L23
        L18:
            int r2 = r3.f54493M
            float r2 = (float) r2
            float r1 = (float) r1
            float r0 = (float) r0
            com.google.android.material.carousel.b r4 = r4.b(r2, r1, r0)
            r3.f54499X = r4
        L23:
            com.google.android.material.carousel.b r4 = r3.f54499X
            java.util.List<com.google.android.material.carousel.b$b> r4 = r4.f54516b
            com.google.android.material.carousel.CarouselLayoutManager$b r3 = r3.f54496U
            r3.getClass()
            java.util.List r4 = java.util.Collections.unmodifiableList(r4)
            r3.f54512b = r4
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean s() {
            r0 = this;
            boolean r0 = r0.h1()
            r0 = r0 ^ 1
            return r0
    }

    public final void s1() {
            r5 = this;
            int r0 = r5.T()
            int r1 = r5.f54504c0
            if (r0 == r1) goto L2c
            com.google.android.material.carousel.c r2 = r5.f54498W
            if (r2 != 0) goto Ld
            goto L2c
        Ld:
            gf.i r2 = r5.f54497V
            int r3 = r2.f58847c
            if (r1 >= r3) goto L1b
            int r3 = r5.T()
            int r4 = r2.f58847c
            if (r3 >= r4) goto L27
        L1b:
            int r3 = r2.f58847c
            if (r1 < r3) goto L2a
            int r1 = r5.T()
            int r2 = r2.f58847c
            if (r1 >= r2) goto L2a
        L27:
            r5.n1()
        L2a:
            r5.f54504c0 = r0
        L2c:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void t0(androidx.recyclerview.widget.RecyclerView.u r17, androidx.recyclerview.widget.RecyclerView.z r18) {
            r16 = this;
            r0 = r16
            int r1 = r18.b()
            r2 = 0
            if (r1 <= 0) goto L19c
            int r1 = r0.b1()
            float r1 = (float) r1
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L15
            goto L19c
        L15:
            boolean r1 = r0.i1()
            com.google.android.material.carousel.c r3 = r0.f54498W
            r4 = 1
            if (r3 != 0) goto L20
            r3 = r4
            goto L21
        L20:
            r3 = r2
        L21:
            if (r3 == 0) goto L26
            r16.m1(r17)
        L26:
            com.google.android.material.carousel.c r5 = r0.f54498W
            boolean r6 = r0.i1()
            if (r6 == 0) goto L33
            com.google.android.material.carousel.b r5 = r5.a()
            goto L37
        L33:
            com.google.android.material.carousel.b r5 = r5.c()
        L37:
            if (r6 == 0) goto L3e
            com.google.android.material.carousel.b$b r6 = r5.c()
            goto L42
        L3e:
            com.google.android.material.carousel.b$b r6 = r5.a()
        L42:
            float r6 = r6.f54528a
            float r5 = r5.f54515a
            r7 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r7
            boolean r7 = r0.i1()
            if (r7 == 0) goto L51
            float r6 = r6 + r5
            goto L52
        L51:
            float r6 = r6 - r5
        L52:
            gf.f r5 = r0.f54502a0
            int r5 = r5.h()
            float r5 = (float) r5
            float r5 = r5 - r6
            int r5 = (int) r5
            com.google.android.material.carousel.c r6 = r0.f54498W
            boolean r7 = r0.i1()
            if (r7 == 0) goto L68
            com.google.android.material.carousel.b r6 = r6.c()
            goto L6c
        L68:
            com.google.android.material.carousel.b r6 = r6.a()
        L6c:
            if (r7 == 0) goto L73
            com.google.android.material.carousel.b$b r8 = r6.a()
            goto L77
        L73:
            com.google.android.material.carousel.b$b r8 = r6.c()
        L77:
            int r9 = r18.b()
            int r9 = r9 - r4
            float r9 = (float) r9
            float r6 = r6.f54515a
            float r9 = r9 * r6
            if (r7 == 0) goto L85
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L87
        L85:
            r6 = 1065353216(0x3f800000, float:1.0)
        L87:
            float r9 = r9 * r6
            if (r7 == 0) goto L8e
            float r6 = r8.f54534g
            float r6 = -r6
            goto L90
        L8e:
            float r6 = r8.f54535h
        L90:
            float r10 = r8.f54528a
            gf.f r11 = r0.f54502a0
            int r11 = r11.h()
            float r11 = (float) r11
            float r10 = r10 - r11
            gf.f r11 = r0.f54502a0
            int r11 = r11.e()
            float r11 = (float) r11
            float r8 = r8.f54528a
            float r11 = r11 - r8
            float r9 = r9 - r10
            float r9 = r9 + r11
            float r9 = r9 + r6
            int r6 = (int) r9
            if (r7 == 0) goto Laf
            int r6 = java.lang.Math.min(r2, r6)
            goto Lb3
        Laf:
            int r6 = java.lang.Math.max(r2, r6)
        Lb3:
            if (r1 == 0) goto Lb7
            r7 = r6
            goto Lb8
        Lb7:
            r7 = r5
        Lb8:
            r0.f54494Q = r7
            if (r1 == 0) goto Lbd
            r6 = r5
        Lbd:
            r0.f54495T = r6
            if (r3 == 0) goto L16b
            r0.f54493M = r5
            com.google.android.material.carousel.c r1 = r0.f54498W
            int r3 = r0.T()
            int r5 = r0.f54494Q
            int r6 = r0.f54495T
            boolean r7 = r0.i1()
            com.google.android.material.carousel.b r8 = r1.f54536a
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            r10 = r2
            r11 = r10
        Lda:
            r12 = -1
            float r13 = r8.f54515a
            if (r10 >= r3) goto L11b
            if (r7 == 0) goto Le5
            int r14 = r3 - r10
            int r14 = r14 - r4
            goto Le6
        Le5:
            r14 = r10
        Le6:
            float r15 = (float) r14
            float r15 = r15 * r13
            if (r7 == 0) goto Leb
            goto Lec
        Leb:
            r12 = r4
        Lec:
            float r12 = (float) r12
            float r15 = r15 * r12
            float r12 = (float) r6
            float r13 = r1.f54542g
            float r12 = r12 - r13
            int r12 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            java.util.List<com.google.android.material.carousel.b> r13 = r1.f54538c
            if (r12 > 0) goto L100
            int r12 = r13.size()
            int r12 = r3 - r12
            if (r10 < r12) goto L118
        L100:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            int r14 = r13.size()
            int r14 = r14 - r4
            int r14 = Bd.c.f(r11, r2, r14)
            java.lang.Object r13 = r13.get(r14)
            com.google.android.material.carousel.b r13 = (com.google.android.material.carousel.b) r13
            r9.put(r12, r13)
            int r11 = r11 + 1
        L118:
            int r10 = r10 + 1
            goto Lda
        L11b:
            int r6 = r3 + (-1)
            r8 = r2
        L11e:
            if (r6 < 0) goto L15b
            if (r7 == 0) goto L126
            int r10 = r3 - r6
            int r10 = r10 - r4
            goto L127
        L126:
            r10 = r6
        L127:
            float r11 = (float) r10
            float r11 = r11 * r13
            if (r7 == 0) goto L12d
            r14 = r12
            goto L12e
        L12d:
            r14 = r4
        L12e:
            float r14 = (float) r14
            float r11 = r11 * r14
            float r14 = (float) r5
            float r15 = r1.f54541f
            float r14 = r14 + r15
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            java.util.List<com.google.android.material.carousel.b> r14 = r1.f54537b
            if (r11 < 0) goto L140
            int r11 = r14.size()
            if (r6 >= r11) goto L158
        L140:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            int r11 = r14.size()
            int r11 = r11 - r4
            int r11 = Bd.c.f(r8, r2, r11)
            java.lang.Object r11 = r14.get(r11)
            com.google.android.material.carousel.b r11 = (com.google.android.material.carousel.b) r11
            r9.put(r10, r11)
            int r8 = r8 + 1
        L158:
            int r6 = r6 + (-1)
            goto L11e
        L15b:
            r0.f54501Z = r9
            int r1 = r0.f54505d0
            if (r1 == r12) goto L16b
            com.google.android.material.carousel.b r3 = r0.d1(r1)
            int r1 = r0.e1(r1, r3)
            r0.f54493M = r1
        L16b:
            int r1 = r0.f54493M
            int r3 = r0.f54494Q
            int r4 = r0.f54495T
            if (r1 >= r3) goto L175
            int r3 = r3 - r1
            goto L17b
        L175:
            if (r1 <= r4) goto L17a
            int r3 = r4 - r1
            goto L17b
        L17a:
            r3 = r2
        L17b:
            int r3 = r3 + r1
            r0.f54493M = r3
            int r1 = r0.f54500Y
            int r3 = r18.b()
            int r1 = Bd.c.f(r1, r2, r3)
            r0.f54500Y = r1
            com.google.android.material.carousel.c r1 = r0.f54498W
            r0.r1(r1)
            r16.D(r17)
            r16.a1(r17, r18)
            int r1 = r0.T()
            r0.f54504c0 = r1
            return
        L19c:
            r16.A0(r17)
            r0.f54500Y = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void u0(androidx.recyclerview.widget.RecyclerView.z r2) {
            r1 = this;
            int r2 = r1.J()
            r0 = 0
            if (r2 != 0) goto La
            r1.f54500Y = r0
            return
        La:
            android.view.View r2 = r1.I(r0)
            int r2 = androidx.recyclerview.widget.RecyclerView.n.V(r2)
            r1.f54500Y = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int x(androidx.recyclerview.widget.RecyclerView.z r3) {
            r2 = this;
            int r0 = r2.J()
            if (r0 == 0) goto L24
            com.google.android.material.carousel.c r0 = r2.f54498W
            if (r0 == 0) goto L24
            int r0 = r2.T()
            r1 = 1
            if (r0 > r1) goto L12
            goto L24
        L12:
            com.google.android.material.carousel.c r0 = r2.f54498W
            com.google.android.material.carousel.b r0 = r0.f54536a
            float r0 = r0.f54515a
            int r3 = r2.z(r3)
            float r3 = (float) r3
            float r0 = r0 / r3
            int r2 = r2.f33249H
            float r2 = (float) r2
            float r2 = r2 * r0
            int r2 = (int) r2
            return r2
        L24:
            r2 = 0
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int y(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r0 = r0.f54493M
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int z(androidx.recyclerview.widget.RecyclerView.z r1) {
            r0 = this;
            int r1 = r0.f54495T
            int r0 = r0.f54494Q
            int r1 = r1 - r0
            return r1
    }
}
