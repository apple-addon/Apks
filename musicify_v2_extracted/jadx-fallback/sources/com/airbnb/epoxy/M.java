package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.L f37421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.SparseArray<com.airbnb.epoxy.K> f37422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f37423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.epoxy.M.b f37424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.epoxy.M.a f37425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f37426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView.f<?> f37427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap f37428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f37429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f37430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.Integer f37431k;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends androidx.recyclerview.widget.RecyclerView.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.M f37432a;

        public a(com.airbnb.epoxy.M r1) {
                r0 = this;
                r0.f37432a = r1
                r0.<init>()
                return
        }

        public static boolean g(androidx.recyclerview.widget.RecyclerView r0) {
                if (r0 == 0) goto Ld
                androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
                boolean r0 = r0 instanceof com.airbnb.epoxy.AbstractC3229f
                if (r0 != 0) goto Lb
                goto Ld
            Lb:
                r0 = 0
                return r0
            Ld:
                r0 = 1
                return r0
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
                r1 = this;
                com.airbnb.epoxy.M r1 = r1.f37432a
                androidx.recyclerview.widget.RecyclerView r0 = r1.f37426f
                boolean r0 = g(r0)
                if (r0 == 0) goto Lb
                return
            Lb:
                android.util.SparseArray<com.airbnb.epoxy.K> r0 = r1.f37422b
                r0.clear()
                java.util.ArrayList r0 = r1.f37423c
                r0.clear()
                r0 = 1
                r1.f37429i = r0
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int r5, int r6) {
                r4 = this;
                com.airbnb.epoxy.M r4 = r4.f37432a
                androidx.recyclerview.widget.RecyclerView r0 = r4.f37426f
                boolean r0 = g(r0)
                if (r0 == 0) goto Lb
                goto L28
            Lb:
                java.util.ArrayList r0 = r4.f37423c
                java.util.Iterator r0 = r0.iterator()
            L11:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L28
                java.lang.Object r1 = r0.next()
                com.airbnb.epoxy.K r1 = (com.airbnb.epoxy.K) r1
                int r2 = r1.f37406b
                if (r2 < r5) goto L11
                r3 = 1
                r4.f37429i = r3
                int r2 = r2 + r6
                r1.f37406b = r2
                goto L11
            L28:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int r6, int r7) {
                r5 = this;
                com.airbnb.epoxy.M r5 = r5.f37432a
                androidx.recyclerview.widget.RecyclerView r0 = r5.f37426f
                boolean r0 = g(r0)
                if (r0 == 0) goto Lb
                return
            Lb:
                androidx.recyclerview.widget.RecyclerView r0 = r5.f37426f
                boolean r0 = g(r0)
                if (r0 == 0) goto L14
                goto L4f
            L14:
                java.util.ArrayList r0 = r5.f37423c
                java.util.Iterator r0 = r0.iterator()
            L1a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L4f
                java.lang.Object r1 = r0.next()
                com.airbnb.epoxy.K r1 = (com.airbnb.epoxy.K) r1
                int r2 = r1.f37406b
                r3 = 1
                if (r2 != r6) goto L33
                int r4 = r7 - r6
                int r4 = r4 + r2
                r1.f37406b = r4
                r5.f37429i = r3
                goto L1a
            L33:
                if (r6 >= r7) goto L42
                int r4 = r6 + 1
                if (r4 > r2) goto L1a
                if (r2 > r7) goto L1a
                int r2 = r2 + (-1)
                r1.f37406b = r2
                r5.f37429i = r3
                goto L1a
            L42:
                if (r6 <= r7) goto L1a
                if (r7 > r2) goto L1a
                if (r2 >= r6) goto L1a
                int r2 = r2 + 1
                r1.f37406b = r2
                r5.f37429i = r3
                goto L1a
            L4f:
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int r5, int r6) {
                r4 = this;
                com.airbnb.epoxy.M r4 = r4.f37432a
                androidx.recyclerview.widget.RecyclerView r0 = r4.f37426f
                boolean r0 = g(r0)
                if (r0 == 0) goto Lb
                goto L29
            Lb:
                java.util.ArrayList r0 = r4.f37423c
                java.util.Iterator r0 = r0.iterator()
            L11:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L29
                java.lang.Object r1 = r0.next()
                com.airbnb.epoxy.K r1 = (com.airbnb.epoxy.K) r1
                int r2 = r1.f37406b
                if (r2 < r5) goto L11
                r3 = 1
                r4.f37429i = r3
                int r3 = -r6
                int r2 = r2 + r3
                r1.f37406b = r2
                goto L11
            L29:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b extends androidx.recyclerview.widget.RecyclerView.s implements android.view.View.OnLayoutChangeListener, androidx.recyclerview.widget.RecyclerView.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.M f37433a;

        public b(com.airbnb.epoxy.M r1) {
                r0 = this;
                r0.f37433a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public final void b(android.view.View r3) {
                r2 = this;
                java.lang.String r0 = "child"
                kotlin.jvm.internal.l.g(r3, r0)
                boolean r0 = r3 instanceof androidx.recyclerview.widget.RecyclerView
                com.airbnb.epoxy.M r2 = r2.f37433a
                if (r0 == 0) goto L13
                r0 = r3
                androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
                java.util.HashMap r1 = r2.f37428h
                r1.remove(r0)
            L13:
                boolean r0 = r2.f37429i
                if (r0 == 0) goto L1e
                r2.e(r3)
                r3 = 0
                r2.f37429i = r3
                return
            L1e:
                r0 = 1
                r2.f(r3, r0)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void c(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3) {
                r0 = this;
                java.lang.String r2 = "recyclerView"
                kotlin.jvm.internal.l.g(r1, r2)
                com.airbnb.epoxy.M r0 = r0.f37433a
                r1 = 1
                r0.d(r1)
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public final void d(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "child"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                com.airbnb.epoxy.M r1 = r1.f37433a
                if (r0 == 0) goto L11
                r0 = r2
                androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
                r1.h(r0)
            L11:
                r0 = 0
                r1.f(r2, r0)
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                java.lang.String r2 = "recyclerView"
                kotlin.jvm.internal.l.g(r1, r2)
                com.airbnb.epoxy.M r0 = r0.f37433a
                r1 = 1
                r0.d(r1)
                return
        }
    }

    public M() {
            r1 = this;
            r1.<init>()
            com.airbnb.epoxy.L r0 = new com.airbnb.epoxy.L
            r0.<init>(r1)
            r1.f37421a = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.f37422b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f37423c = r0
            com.airbnb.epoxy.M$b r0 = new com.airbnb.epoxy.M$b
            r0.<init>(r1)
            r1.f37424d = r0
            com.airbnb.epoxy.M$a r0 = new com.airbnb.epoxy.M$a
            r0.<init>(r1)
            r1.f37425e = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f37428h = r0
            r0 = 1
            r1.f37430j = r0
            return
    }

    public void a(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f37426f = r2
            com.airbnb.epoxy.M$b r0 = r1.f37424d
            r2.j(r0)
            r2.addOnLayoutChangeListener(r0)
            r2.h(r0)
            r0 = 2131362664(0x7f0a0368, float:1.8345115E38)
            r2.setTag(r0, r1)
            return
    }

    public final void b() {
            r1 = this;
            android.util.SparseArray<com.airbnb.epoxy.K> r0 = r1.f37422b
            r0.clear()
            java.util.ArrayList r1 = r1.f37423c
            r1.clear()
            return
    }

    public void c(androidx.recyclerview.widget.RecyclerView r3) {
            r2 = this;
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r3, r0)
            com.airbnb.epoxy.M$b r0 = r2.f37424d
            r3.l0(r0)
            r3.removeOnLayoutChangeListener(r0)
            java.util.ArrayList r1 = r3.f33185i0
            if (r1 != 0) goto L12
            goto L15
        L12:
            r1.remove(r0)
        L15:
            r0 = 2131362664(0x7f0a0368, float:1.8345115E38)
            r1 = 0
            r3.setTag(r0, r1)
            r2.f37426f = r1
            return
    }

    public final void d(boolean r3) {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r2.f37426f
            if (r0 != 0) goto L5
            goto L19
        L5:
            androidx.recyclerview.widget.RecyclerView$k r0 = r0.getItemAnimator()
            r1 = 0
            if (r3 == 0) goto L1a
            if (r0 == 0) goto L1a
            com.airbnb.epoxy.L r3 = r2.f37421a
            boolean r3 = r0.h(r3)
            if (r3 == 0) goto L19
            r2.e(r1)
        L19:
            return
        L1a:
            r2.e(r1)
            return
    }

    public final void e(android.view.View r6) {
            r5 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r5.f37426f
            if (r0 != 0) goto L5
            goto L3d
        L5:
            androidx.recyclerview.widget.RecyclerView$f r1 = r0.getAdapter()
            if (r1 == 0) goto L21
            androidx.recyclerview.widget.RecyclerView$f<?> r2 = r5.f37427g
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            if (r2 != 0) goto L21
            androidx.recyclerview.widget.RecyclerView$f<?> r2 = r5.f37427g
            com.airbnb.epoxy.M$a r3 = r5.f37425e
            if (r2 == 0) goto L1c
            r2.v(r3)
        L1c:
            r1.t(r3)
            r5.f37427g = r1
        L21:
            if (r6 == 0) goto L27
            r1 = 1
            r5.f(r6, r1)
        L27:
            int r1 = r0.getChildCount()
            r2 = 0
            r3 = r2
        L2d:
            if (r3 >= r1) goto L3d
            android.view.View r4 = r0.getChildAt(r3)
            if (r4 == 0) goto L3a
            if (r4 == r6) goto L3a
            r5.f(r4, r2)
        L3a:
            int r3 = r3 + 1
            goto L2d
        L3d:
            return
    }

    public final void f(android.view.View r5, boolean r6) {
            r4 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r4.f37426f
            if (r0 != 0) goto L5
            goto L66
        L5:
            android.view.ViewParent r1 = r5.getParent()
            if (r1 == 0) goto L14
            android.view.ViewParent r1 = r5.getParent()
            if (r1 != r0) goto L12
            goto L14
        L12:
            r1 = 0
            goto L18
        L14:
            androidx.recyclerview.widget.RecyclerView$D r1 = r0.N(r5)
        L18:
            boolean r2 = r1 instanceof com.airbnb.epoxy.J
            if (r2 == 0) goto L66
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            r1.s()
            com.airbnb.epoxy.u r2 = r1.w
            r4.g(r0, r5, r6, r1)
            boolean r5 = r2 instanceof com.airbnb.epoxy.Y
            if (r5 == 0) goto L66
            com.airbnb.epoxy.Y r2 = (com.airbnb.epoxy.Y) r2
            java.util.ArrayList<com.airbnb.epoxy.J> r5 = r2.f37441b
            java.util.Iterator r5 = r5.iterator()
        L32:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r5.next()
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
            android.view.View r2 = r1.f33215a
            boolean r3 = r2 instanceof androidx.recyclerview.widget.RecyclerView
            if (r3 == 0) goto L5b
            java.lang.String r3 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView"
            if (r6 == 0) goto L53
            kotlin.jvm.internal.l.e(r2, r3)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            java.util.HashMap r3 = r4.f37428h
            r3.remove(r2)
            goto L5b
        L53:
            kotlin.jvm.internal.l.e(r2, r3)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r4.h(r2)
        L5b:
            java.lang.String r2 = "groupChildHolder.itemView"
            android.view.View r3 = r1.f33215a
            kotlin.jvm.internal.l.f(r3, r2)
            r4.g(r0, r3, r6, r1)
            goto L32
        L66:
            return
    }

    public final void g(androidx.recyclerview.widget.RecyclerView r12, android.view.View r13, boolean r14, com.airbnb.epoxy.J r15) {
            r11 = this;
            android.view.View r0 = r15.f33215a
            java.lang.String r1 = "epoxyHolder.itemView"
            kotlin.jvm.internal.l.f(r0, r1)
            int r1 = java.lang.System.identityHashCode(r0)
            android.util.SparseArray<com.airbnb.epoxy.K> r2 = r11.f37422b
            java.lang.Object r3 = r2.get(r1)
            if (r3 != 0) goto L29
            com.airbnb.epoxy.K r3 = new com.airbnb.epoxy.K
            int r4 = r15.c()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.<init>(r4)
            r2.put(r1, r3)
            java.util.ArrayList r1 = r11.f37423c
            r1.add(r3)
            goto L4f
        L29:
            int r1 = r15.c()
            r2 = -1
            if (r1 == r2) goto L4f
            r1 = r3
            com.airbnb.epoxy.K r1 = (com.airbnb.epoxy.K) r1
            int r2 = r1.f37406b
            int r4 = r15.c()
            if (r2 == r4) goto L4f
            int r2 = r15.c()
            r4 = 0
            r1.f37414j = r4
            r1.f37415k = r4
            r1.l = r4
            r1.f37406b = r2
            r2 = 0
            r1.f37417n = r2
            r1.f37418o = r2
            r1.f37419p = r2
        L4f:
            com.airbnb.epoxy.K r3 = (com.airbnb.epoxy.K) r3
            java.lang.String r1 = "parent"
            kotlin.jvm.internal.l.g(r12, r1)
            android.graphics.Rect r1 = r3.f37405a
            r1.setEmpty()
            boolean r2 = r0.getLocalVisibleRect(r1)
            r4 = 1
            r8 = 0
            if (r2 == 0) goto L67
            if (r14 != 0) goto L67
            r2 = r4
            goto L68
        L67:
            r2 = r8
        L68:
            int r5 = r0.getHeight()
            r3.f37407c = r5
            int r5 = r0.getWidth()
            r3.f37408d = r5
            int r5 = r12.getHeight()
            r3.f37411g = r5
            int r12 = r12.getWidth()
            r3.f37412h = r12
            if (r2 == 0) goto L87
            int r12 = r1.height()
            goto L88
        L87:
            r12 = r8
        L88:
            r3.f37409e = r12
            if (r2 == 0) goto L91
            int r12 = r1.width()
            goto L92
        L91:
            r12 = r8
        L92:
            r3.f37410f = r12
            int r12 = r0.getVisibility()
            r3.f37416m = r12
            int r0 = r3.f37407c
            if (r0 <= 0) goto L1e4
            int r0 = r3.f37408d
            if (r0 <= 0) goto L1e4
            boolean r0 = r3.f37415k
            if (r14 != 0) goto Lb2
            if (r12 != 0) goto Lb2
            int r12 = r3.f37409e
            if (r12 <= 0) goto Lb2
            int r12 = r3.f37410f
            if (r12 <= 0) goto Lb2
            r12 = r4
            goto Lb3
        Lb2:
            r12 = r8
        Lb3:
            r3.f37415k = r12
            if (r12 == r0) goto Lc0
            if (r12 == 0) goto Lbd
            r15.v(r8)
            goto Lc0
        Lbd:
            r15.v(r4)
        Lc0:
            java.lang.Integer r12 = r11.f37431k
            if (r12 == 0) goto L107
            int r12 = r12.intValue()
            boolean r0 = r3.f37413i
            if (r14 != 0) goto Lf7
            if (r12 != 0) goto Ldb
            int r12 = r3.f37416m
            if (r12 != 0) goto Lf7
            int r12 = r3.f37409e
            if (r12 <= 0) goto Lf7
            int r12 = r3.f37410f
            if (r12 <= 0) goto Lf7
            goto Lf5
        Ldb:
            int r1 = r3.f37407c
            int r2 = r3.f37408d
            int r1 = r1 * r2
            int r2 = r3.f37409e
            int r5 = r3.f37410f
            int r2 = r2 * r5
            float r2 = (float) r2
            float r1 = (float) r1
            float r2 = r2 / r1
            r1 = 100
            float r1 = (float) r1
            float r2 = r2 * r1
            int r1 = r3.f37416m
            if (r1 != 0) goto Lf7
            float r12 = (float) r12
            int r12 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r12 < 0) goto Lf7
        Lf5:
            r12 = r4
            goto Lf8
        Lf7:
            r12 = r8
        Lf8:
            r3.f37413i = r12
            if (r12 == r0) goto L107
            if (r12 == 0) goto L103
            r12 = 5
            r15.v(r12)
            goto L107
        L103:
            r12 = 6
            r15.v(r12)
        L107:
            boolean r12 = r3.l
            r0 = 2
            if (r14 != 0) goto L129
            int r1 = r3.f37411g
            int r2 = r3.f37412h
            int r1 = r1 * r2
            int r1 = r1 / r0
            int r2 = r3.f37407c
            int r5 = r3.f37408d
            int r2 = r2 * r5
            int r5 = r3.f37409e
            int r6 = r3.f37410f
            int r5 = r5 * r6
            int r6 = r3.f37416m
            if (r6 != 0) goto L129
            if (r2 < r1) goto L125
            if (r5 < r1) goto L129
            goto L127
        L125:
            if (r2 != r5) goto L129
        L127:
            r1 = r4
            goto L12a
        L129:
            r1 = r8
        L12a:
            r3.l = r1
            if (r1 == r12) goto L138
            if (r1 == 0) goto L134
            r15.v(r0)
            goto L138
        L134:
            r12 = 3
            r15.v(r12)
        L138:
            boolean r12 = r3.f37414j
            if (r14 != 0) goto L14e
            int r14 = r3.f37416m
            if (r14 != 0) goto L14e
            int r14 = r3.f37409e
            int r0 = r3.f37407c
            if (r14 != r0) goto L14e
            int r14 = r3.f37410f
            int r0 = r3.f37408d
            if (r14 != r0) goto L14e
            r14 = r4
            goto L14f
        L14e:
            r14 = r8
        L14f:
            r3.f37414j = r14
            if (r14 == r12) goto L159
            if (r14 == 0) goto L159
            r12 = 4
            r15.v(r12)
        L159:
            int r12 = r3.f37409e
            java.lang.Integer r14 = r3.f37417n
            if (r14 != 0) goto L160
            goto L180
        L160:
            int r14 = r14.intValue()
            if (r12 != r14) goto L180
            int r12 = r3.f37410f
            java.lang.Integer r14 = r3.f37418o
            if (r14 != 0) goto L16d
            goto L180
        L16d:
            int r14 = r14.intValue()
            if (r12 != r14) goto L180
            int r12 = r3.f37416m
            java.lang.Integer r14 = r3.f37419p
            if (r14 != 0) goto L17a
            goto L180
        L17a:
            int r14 = r14.intValue()
            if (r12 == r14) goto L1e4
        L180:
            boolean r12 = r11.f37430j
            if (r12 == 0) goto L1bb
            int r12 = r3.f37416m
            r14 = 8
            if (r12 != r14) goto L19a
            r15.s()
            com.airbnb.epoxy.w r5 = r15.f37401u
            java.lang.Object r10 = r15.u()
            r6 = 0
            r7 = r6
            r9 = r8
            r5.w(r6, r7, r8, r9, r10)
            goto L1bb
        L19a:
            int r12 = r3.f37407c
            float r12 = (float) r12
            r14 = 1120403456(0x42c80000, float:100.0)
            float r12 = r14 / r12
            int r8 = r3.f37409e
            float r0 = (float) r8
            float r6 = r12 * r0
            int r12 = r3.f37408d
            float r12 = (float) r12
            float r14 = r14 / r12
            int r9 = r3.f37410f
            float r12 = (float) r9
            float r7 = r14 * r12
            r15.s()
            com.airbnb.epoxy.w r5 = r15.f37401u
            java.lang.Object r10 = r15.u()
            r5.w(r6, r7, r8, r9, r10)
        L1bb:
            int r12 = r3.f37409e
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r3.f37417n = r12
            int r12 = r3.f37410f
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r3.f37418o = r12
            int r12 = r3.f37416m
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r3.f37419p = r12
            boolean r12 = r13 instanceof androidx.recyclerview.widget.RecyclerView
            if (r12 == 0) goto L1e4
            java.util.HashMap r11 = r11.f37428h
            java.lang.Object r11 = r11.get(r13)
            com.airbnb.epoxy.M r11 = (com.airbnb.epoxy.M) r11
            if (r11 == 0) goto L1e4
            r11.d(r4)
        L1e4:
            return
    }

    public final void h(androidx.recyclerview.widget.RecyclerView r3) {
            r2 = this;
            r0 = 2131362664(0x7f0a0368, float:1.8345115E38)
            java.lang.Object r0 = r3.getTag(r0)
            com.airbnb.epoxy.M r0 = (com.airbnb.epoxy.M) r0
            if (r0 != 0) goto L17
            com.airbnb.epoxy.M r0 = new com.airbnb.epoxy.M
            r0.<init>()
            java.lang.Integer r1 = r2.f37431k
            r0.f37431k = r1
            r0.a(r3)
        L17:
            java.util.HashMap r2 = r2.f37428h
            r2.put(r3, r0)
            return
    }
}
