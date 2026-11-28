package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class y extends androidx.recyclerview.widget.F {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static android.animation.TimeInterpolator f65422v;
    public static android.view.animation.PathInterpolator w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static android.view.animation.PathInterpolator f65423x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f65424y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f65425h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f65426i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList<mc.y.e> f65427j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList<mc.y.d> f65428k;
    public final java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D>> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.ArrayList<java.util.ArrayList<mc.y.e>> f65429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.util.ArrayList<java.util.ArrayList<mc.y.d>> f65430n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f65431o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f65432p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f65433q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f65434r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final android.util.SparseIntArray f65435s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final android.util.SparseArray<java.lang.Float> f65436t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f65437u;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f65438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p263mc.y f65439b;

        public a(p263mc.y r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f65439b = r1
                r0.f65438a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r17 = this;
                r0 = r17
                java.util.ArrayList r1 = r0.f65438a
                java.util.Iterator r2 = r1.iterator()
            L8:
                boolean r3 = r2.hasNext()
                mc.y r5 = r0.f65439b
                if (r3 == 0) goto La5
                java.lang.Object r3 = r2.next()
                mc.y$e r3 = (mc.y.e) r3
                androidx.recyclerview.widget.RecyclerView$D r6 = r3.f65450a
                r5.getClass()
                android.view.View r8 = r6.f33215a
                int r4 = r3.f65453d
                int r7 = r3.f65451b
                int r7 = r4 - r7
                int r4 = r3.f65454e
                int r3 = r3.f65452c
                int r9 = r4 - r3
                r3 = 0
                if (r7 == 0) goto L33
                android.view.ViewPropertyAnimator r4 = r8.animate()
                r4.translationX(r3)
            L33:
                if (r9 == 0) goto L3c
                android.view.ViewPropertyAnimator r4 = r8.animate()
                r4.translationY(r3)
            L3c:
                android.view.ViewPropertyAnimator r10 = r8.animate()
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r3 = r5.f65432p
                r3.add(r6)
                int r3 = r5.f65437u
                r4 = -1
                if (r3 == r4) goto L8a
                android.view.animation.PathInterpolator r3 = p263mc.y.f65423x
                if (r3 == 0) goto L8a
                int r3 = r6.c()
                int r4 = r5.f65437u
                if (r3 <= r4) goto L7d
                int r3 = r3 - r4
                int r4 = p263mc.y.f65424y
                long r11 = (long) r4
                r4 = 4
                int r3 = java.lang.Math.min(r3, r4)
                r4 = 5
                int r4 = r4 * r3
                double r13 = (double) r4
                int r4 = r3 + 1
                int r4 = r4 * r3
                double r3 = (double) r4
                r15 = 4611686018427387904(0x4000000000000000, double:2.0)
                double r3 = r3 / r15
                double r13 = r13 - r3
                r3 = 1048576000(0x3e800000, float:0.25)
                float r4 = (float) r11
                float r4 = r4 * r3
                double r3 = (double) r4
                double r3 = r3 * r13
                long r3 = java.lang.Math.round(r3)
                r10.setStartDelay(r3)
                android.view.animation.PathInterpolator r3 = p263mc.y.f65423x
                r10.setInterpolator(r3)
                goto L91
            L7d:
                r3 = 0
                r10.setStartDelay(r3)
                android.view.animation.PathInterpolator r3 = p263mc.y.w
                if (r3 == 0) goto L91
                r10.setInterpolator(r3)
                goto L91
            L8a:
                android.view.animation.PathInterpolator r3 = p263mc.y.w
                if (r3 == 0) goto L91
                r10.setInterpolator(r3)
            L91:
                long r3 = r5.f33244e
                android.view.ViewPropertyAnimator r3 = r10.setDuration(r3)
                mc.B r4 = new mc.B
                r4.<init>(r5, r6, r7, r8, r9, r10)
                android.view.ViewPropertyAnimator r3 = r3.setListener(r4)
                r3.start()
                goto L8
            La5:
                r1.clear()
                java.util.ArrayList<java.util.ArrayList<mc.y$e>> r0 = r5.f65429m
                r0.remove(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f65440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p263mc.y f65441b;

        public b(p263mc.y r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f65441b = r1
                r0.f65440a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r13 = this;
                java.util.ArrayList r0 = r13.f65440a
                java.util.Iterator r1 = r0.iterator()
            L6:
                boolean r2 = r1.hasNext()
                mc.y r3 = r13.f65441b
                if (r2 == 0) goto L86
                java.lang.Object r2 = r1.next()
                mc.y$d r2 = (mc.y.d) r2
                r3.getClass()
                androidx.recyclerview.widget.RecyclerView$D r4 = r2.f65444a
                r5 = 0
                if (r4 != 0) goto L1e
                r4 = r5
                goto L20
            L1e:
                android.view.View r4 = r4.f33215a
            L20:
                androidx.recyclerview.widget.RecyclerView$D r6 = r2.f65445b
                if (r6 == 0) goto L26
                android.view.View r5 = r6.f33215a
            L26:
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r6 = r3.f65434r
                long r7 = r3.f33245f
                r9 = 0
                if (r4 == 0) goto L5c
                android.view.ViewPropertyAnimator r10 = r4.animate()
                android.view.ViewPropertyAnimator r10 = r10.setDuration(r7)
                androidx.recyclerview.widget.RecyclerView$D r11 = r2.f65444a
                r6.add(r11)
                int r11 = r2.f65448e
                int r12 = r2.f65446c
                int r11 = r11 - r12
                float r11 = (float) r11
                r10.translationX(r11)
                int r11 = r2.f65449f
                int r12 = r2.f65447d
                int r11 = r11 - r12
                float r11 = (float) r11
                r10.translationY(r11)
                android.view.ViewPropertyAnimator r11 = r10.alpha(r9)
                mc.C r12 = new mc.C
                r12.<init>(r3, r2, r10, r4)
                android.view.ViewPropertyAnimator r4 = r11.setListener(r12)
                r4.start()
            L5c:
                if (r5 == 0) goto L6
                android.view.ViewPropertyAnimator r4 = r5.animate()
                androidx.recyclerview.widget.RecyclerView$D r10 = r2.f65445b
                r6.add(r10)
                android.view.ViewPropertyAnimator r6 = r4.translationX(r9)
                android.view.ViewPropertyAnimator r6 = r6.translationY(r9)
                android.view.ViewPropertyAnimator r6 = r6.setDuration(r7)
                r7 = 1065353216(0x3f800000, float:1.0)
                android.view.ViewPropertyAnimator r6 = r6.alpha(r7)
                mc.D r7 = new mc.D
                r7.<init>(r3, r2, r4, r5)
                android.view.ViewPropertyAnimator r2 = r6.setListener(r7)
                r2.start()
                goto L6
            L86:
                r0.clear()
                java.util.ArrayList<java.util.ArrayList<mc.y$d>> r13 = r3.f65430n
                r13.remove(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f65442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p263mc.y f65443b;

        public c(p263mc.y r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f65443b = r1
                r0.f65442a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r9 = this;
                java.util.ArrayList r0 = r9.f65442a
                java.util.Iterator r1 = r0.iterator()
            L6:
                boolean r2 = r1.hasNext()
                mc.y r3 = r9.f65443b
                if (r2 == 0) goto L3b
                java.lang.Object r2 = r1.next()
                androidx.recyclerview.widget.RecyclerView$D r2 = (androidx.recyclerview.widget.RecyclerView.D) r2
                r3.getClass()
                android.view.View r4 = r2.f33215a
                android.view.ViewPropertyAnimator r5 = r4.animate()
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r6 = r3.f65431o
                r6.add(r2)
                r6 = 1065353216(0x3f800000, float:1.0)
                android.view.ViewPropertyAnimator r6 = r5.alpha(r6)
                long r7 = r3.f33242c
                android.view.ViewPropertyAnimator r6 = r6.setDuration(r7)
                mc.A r7 = new mc.A
                r7.<init>(r4, r5, r2, r3)
                android.view.ViewPropertyAnimator r2 = r6.setListener(r7)
                r2.start()
                goto L6
            L3b:
                r0.clear()
                java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D>> r9 = r3.l
                r9.remove(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.D f65444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.D f65445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f65446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f65447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f65448e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f65449f;

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ChangeInfo{oldHolder="
                r0.<init>(r1)
                androidx.recyclerview.widget.RecyclerView$D r1 = r2.f65444a
                r0.append(r1)
                java.lang.String r1 = ", newHolder="
                r0.append(r1)
                androidx.recyclerview.widget.RecyclerView$D r1 = r2.f65445b
                r0.append(r1)
                java.lang.String r1 = ", fromX="
                r0.append(r1)
                int r1 = r2.f65446c
                r0.append(r1)
                java.lang.String r1 = ", fromY="
                r0.append(r1)
                int r1 = r2.f65447d
                r0.append(r1)
                java.lang.String r1 = ", toX="
                r0.append(r1)
                int r1 = r2.f65448e
                r0.append(r1)
                java.lang.String r1 = ", toY="
                r0.append(r1)
                int r2 = r2.f65449f
                r1 = 125(0x7d, float:1.75E-43)
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.D f65450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f65451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f65452c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f65453d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f65454e;
    }

    public y() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65425h = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65426i = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65427j = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65428k = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.l = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65429m = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65430n = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65431o = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65432p = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65433q = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f65434r = r0
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            r1.f65435s = r0
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.f65436t = r0
            r0 = -1
            r1.f65437u = r0
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void e(androidx.recyclerview.widget.RecyclerView.D r9) {
            r8 = this;
            android.view.View r0 = r9.f33215a
            android.view.ViewPropertyAnimator r1 = r0.animate()
            r1.cancel()
            java.util.ArrayList<mc.y$e> r1 = r8.f65427j
            int r2 = r1.size()
            int r2 = r2 + (-1)
        L11:
            r3 = 0
            if (r2 < 0) goto L2d
            java.lang.Object r4 = r1.get(r2)
            mc.y$e r4 = (mc.y.e) r4
            androidx.recyclerview.widget.RecyclerView$D r4 = r4.f65450a
            if (r4 != r9) goto L2a
            r0.setTranslationY(r3)
            r0.setTranslationX(r3)
            r8.c(r9)
            r1.remove(r2)
        L2a:
            int r2 = r2 + (-1)
            goto L11
        L2d:
            java.util.ArrayList<mc.y$d> r1 = r8.f65428k
            r8.v(r1, r9)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r1 = r8.f65425h
            boolean r1 = r1.remove(r9)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L42
            r0.setAlpha(r2)
            r8.o(r9)
        L42:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r1 = r8.f65426i
            boolean r1 = r1.remove(r9)
            if (r1 == 0) goto L50
            r0.setAlpha(r2)
            r8.c(r9)
        L50:
            java.util.ArrayList<java.util.ArrayList<mc.y$d>> r1 = r8.f65430n
            int r4 = r1.size()
            int r4 = r4 + (-1)
        L58:
            if (r4 < 0) goto L6f
            java.lang.Object r5 = r1.get(r4)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            r8.v(r5, r9)
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L6c
            r1.remove(r4)
        L6c:
            int r4 = r4 + (-1)
            goto L58
        L6f:
            java.util.ArrayList<java.util.ArrayList<mc.y$e>> r1 = r8.f65429m
            int r4 = r1.size()
            int r4 = r4 + (-1)
        L77:
            if (r4 < 0) goto Lad
            java.lang.Object r5 = r1.get(r4)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r6 = r5.size()
            int r6 = r6 + (-1)
        L85:
            if (r6 < 0) goto Laa
            java.lang.Object r7 = r5.get(r6)
            mc.y$e r7 = (mc.y.e) r7
            androidx.recyclerview.widget.RecyclerView$D r7 = r7.f65450a
            if (r7 != r9) goto La7
            r0.setTranslationY(r3)
            r0.setTranslationX(r3)
            r8.c(r9)
            r5.remove(r6)
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto Laa
            r1.remove(r4)
            goto Laa
        La7:
            int r6 = r6 + (-1)
            goto L85
        Laa:
            int r4 = r4 + (-1)
            goto L77
        Lad:
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D>> r1 = r8.l
            int r3 = r1.size()
            int r3 = r3 + (-1)
        Lb5:
            if (r3 < 0) goto Ld5
            java.lang.Object r4 = r1.get(r3)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            boolean r5 = r4.remove(r9)
            if (r5 == 0) goto Ld2
            r0.setAlpha(r2)
            r8.c(r9)
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto Ld2
            r1.remove(r3)
        Ld2:
            int r3 = r3 + (-1)
            goto Lb5
        Ld5:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65433q
            r0.remove(r9)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65431o
            r0.remove(r9)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65434r
            r0.remove(r9)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65432p
            r0.remove(r9)
            r8.u()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void f() {
            r8 = this;
            java.util.ArrayList<mc.y$e> r0 = r8.f65427j
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L8:
            r2 = 0
            if (r1 < 0) goto L26
            java.lang.Object r3 = r0.get(r1)
            mc.y$e r3 = (mc.y.e) r3
            androidx.recyclerview.widget.RecyclerView$D r4 = r3.f65450a
            android.view.View r4 = r4.f33215a
            r4.setTranslationY(r2)
            r4.setTranslationX(r2)
            androidx.recyclerview.widget.RecyclerView$D r2 = r3.f65450a
            r8.c(r2)
            r0.remove(r1)
            int r1 = r1 + (-1)
            goto L8
        L26:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65425h
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L2e:
            if (r1 < 0) goto L3f
            java.lang.Object r3 = r0.get(r1)
            androidx.recyclerview.widget.RecyclerView$D r3 = (androidx.recyclerview.widget.RecyclerView.D) r3
            r8.o(r3)
            r0.remove(r1)
            int r1 = r1 + (-1)
            goto L2e
        L3f:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65426i
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L47:
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r1 < 0) goto L5f
            java.lang.Object r4 = r0.get(r1)
            androidx.recyclerview.widget.RecyclerView$D r4 = (androidx.recyclerview.widget.RecyclerView.D) r4
            android.view.View r5 = r4.f33215a
            r5.setAlpha(r3)
            r8.c(r4)
            r0.remove(r1)
            int r1 = r1 + (-1)
            goto L47
        L5f:
            java.util.ArrayList<mc.y$d> r0 = r8.f65428k
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L67:
            if (r1 < 0) goto L80
            java.lang.Object r4 = r0.get(r1)
            mc.y$d r4 = (mc.y.d) r4
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f65444a
            if (r5 == 0) goto L76
            r8.w(r4, r5)
        L76:
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f65445b
            if (r5 == 0) goto L7d
            r8.w(r4, r5)
        L7d:
            int r1 = r1 + (-1)
            goto L67
        L80:
            r0.clear()
            boolean r0 = r8.g()
            if (r0 != 0) goto L8a
            return
        L8a:
            java.util.ArrayList<java.util.ArrayList<mc.y$e>> r0 = r8.f65429m
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L92:
            if (r1 < 0) goto Lc9
            java.lang.Object r4 = r0.get(r1)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            int r5 = r4.size()
            int r5 = r5 + (-1)
        La0:
            if (r5 < 0) goto Lc6
            java.lang.Object r6 = r4.get(r5)
            mc.y$e r6 = (mc.y.e) r6
            androidx.recyclerview.widget.RecyclerView$D r7 = r6.f65450a
            android.view.View r7 = r7.f33215a
            r7.setTranslationY(r2)
            r7.setTranslationX(r2)
            androidx.recyclerview.widget.RecyclerView$D r6 = r6.f65450a
            r8.c(r6)
            r4.remove(r5)
            boolean r6 = r4.isEmpty()
            if (r6 == 0) goto Lc3
            r0.remove(r4)
        Lc3:
            int r5 = r5 + (-1)
            goto La0
        Lc6:
            int r1 = r1 + (-1)
            goto L92
        Lc9:
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D>> r0 = r8.l
            int r1 = r0.size()
            int r1 = r1 + (-1)
        Ld1:
            if (r1 < 0) goto L101
            java.lang.Object r2 = r0.get(r1)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r4 = r2.size()
            int r4 = r4 + (-1)
        Ldf:
            if (r4 < 0) goto Lfe
            java.lang.Object r5 = r2.get(r4)
            androidx.recyclerview.widget.RecyclerView$D r5 = (androidx.recyclerview.widget.RecyclerView.D) r5
            android.view.View r6 = r5.f33215a
            r6.setAlpha(r3)
            r8.c(r5)
            r2.remove(r4)
            boolean r5 = r2.isEmpty()
            if (r5 == 0) goto Lfb
            r0.remove(r2)
        Lfb:
            int r4 = r4 + (-1)
            goto Ldf
        Lfe:
            int r1 = r1 + (-1)
            goto Ld1
        L101:
            java.util.ArrayList<java.util.ArrayList<mc.y$d>> r0 = r8.f65430n
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L109:
            if (r1 < 0) goto L13c
            java.lang.Object r2 = r0.get(r1)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r3 = r2.size()
            int r3 = r3 + (-1)
        L117:
            if (r3 < 0) goto L139
            java.lang.Object r4 = r2.get(r3)
            mc.y$d r4 = (mc.y.d) r4
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f65444a
            if (r5 == 0) goto L126
            r8.w(r4, r5)
        L126:
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f65445b
            if (r5 == 0) goto L12d
            r8.w(r4, r5)
        L12d:
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L136
            r0.remove(r2)
        L136:
            int r3 = r3 + (-1)
            goto L117
        L139:
            int r1 = r1 + (-1)
            goto L109
        L13c:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65433q
            r8.t(r0)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65432p
            r8.t(r0)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65431o
            r8.t(r0)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f65434r
            r8.t(r0)
            r8.d()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final boolean g() {
            r1 = this;
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f65426i
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<mc.y$d> r0 = r1.f65428k
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<mc.y$e> r0 = r1.f65427j
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f65425h
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f65432p
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f65433q
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f65431o
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f65434r
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<java.util.ArrayList<mc.y$e>> r0 = r1.f65429m
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D>> r0 = r1.l
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<java.util.ArrayList<mc.y$d>> r1 = r1.f65430n
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L59
            goto L5b
        L59:
            r1 = 0
            return r1
        L5b:
            r1 = 1
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void j() {
            r21 = this;
            r0 = r21
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r1 = r0.f65425h
            boolean r2 = r1.isEmpty()
            java.util.ArrayList<mc.y$e> r3 = r0.f65427j
            boolean r4 = r3.isEmpty()
            java.util.ArrayList<mc.y$d> r5 = r0.f65428k
            boolean r6 = r5.isEmpty()
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r7 = r0.f65426i
            boolean r8 = r7.isEmpty()
            if (r2 == 0) goto L24
            if (r4 == 0) goto L24
            if (r8 == 0) goto L24
            if (r6 == 0) goto L24
            goto L14e
        L24:
            java.util.Iterator r9 = r1.iterator()
            long r10 = r0.f33243d
            r12 = r10
        L2b:
            boolean r14 = r9.hasNext()
            if (r14 == 0) goto La6
            java.lang.Object r14 = r9.next()
            androidx.recyclerview.widget.RecyclerView$D r14 = (androidx.recyclerview.widget.RecyclerView.D) r14
            android.view.View r15 = r14.f33215a
            r16 = r1
            android.view.ViewPropertyAnimator r1 = r15.animate()
            r17 = r2
            android.util.SparseIntArray r2 = r0.f65435s
            r18 = r4
            int r4 = r15.getId()
            int r4 = r2.indexOfKey(r4)
            if (r4 >= 0) goto L54
            r4 = r8
            r19 = r9
            r8 = r10
            goto L60
        L54:
            int r4 = r15.getId()
            int r2 = r2.get(r4)
            r4 = r8
            r19 = r9
            long r8 = (long) r2
        L60:
            android.util.SparseArray<java.lang.Float> r2 = r0.f65436t
            r20 = r4
            int r4 = r15.getId()
            int r4 = r2.indexOfKey(r4)
            if (r4 >= 0) goto L70
            r2 = 0
            goto L7e
        L70:
            int r4 = r15.getId()
            java.lang.Object r2 = r2.get(r4)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
        L7e:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r4 = r0.f65433q
            r4.add(r14)
            android.view.ViewPropertyAnimator r4 = r1.setDuration(r8)
            android.view.ViewPropertyAnimator r2 = r4.alpha(r2)
            mc.z r4 = new mc.z
            r4.<init>(r15, r1, r14, r0)
            android.view.ViewPropertyAnimator r1 = r2.setListener(r4)
            r1.start()
            long r12 = java.lang.Math.max(r12, r8)
            r1 = r16
            r2 = r17
            r4 = r18
            r9 = r19
            r8 = r20
            goto L2b
        La6:
            r16 = r1
            r17 = r2
            r18 = r4
            r20 = r8
            r16.clear()
            r1 = 0
            if (r18 != 0) goto Lde
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.addAll(r3)
            java.util.ArrayList<java.util.ArrayList<mc.y$e>> r4 = r0.f65429m
            r4.add(r2)
            r3.clear()
            mc.y$a r3 = new mc.y$a
            r3.<init>(r0, r2)
            if (r17 != 0) goto Ldb
            java.lang.Object r2 = r2.get(r1)
            mc.y$e r2 = (mc.y.e) r2
            androidx.recyclerview.widget.RecyclerView$D r2 = r2.f65450a
            android.view.View r2 = r2.f33215a
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            r2.postOnAnimationDelayed(r3, r12)
            goto Lde
        Ldb:
            r3.run()
        Lde:
            if (r6 != 0) goto L10a
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.addAll(r5)
            java.util.ArrayList<java.util.ArrayList<mc.y$d>> r3 = r0.f65430n
            r3.add(r2)
            r5.clear()
            mc.y$b r3 = new mc.y$b
            r3.<init>(r0, r2)
            if (r17 != 0) goto L107
            java.lang.Object r2 = r2.get(r1)
            mc.y$d r2 = (mc.y.d) r2
            androidx.recyclerview.widget.RecyclerView$D r2 = r2.f65444a
            android.view.View r2 = r2.f33215a
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            r2.postOnAnimationDelayed(r3, r12)
            goto L10a
        L107:
            r3.run()
        L10a:
            if (r20 != 0) goto L14e
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.addAll(r7)
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D>> r3 = r0.l
            r3.add(r2)
            r7.clear()
            mc.y$c r3 = new mc.y$c
            r3.<init>(r0, r2)
            if (r17 == 0) goto L12c
            if (r18 == 0) goto L12c
            if (r6 != 0) goto L128
            goto L12c
        L128:
            r3.run()
            return
        L12c:
            r4 = 0
            if (r17 != 0) goto L131
            goto L132
        L131:
            r12 = r4
        L132:
            if (r18 != 0) goto L137
            long r7 = r0.f33244e
            goto L138
        L137:
            r7 = r4
        L138:
            if (r6 != 0) goto L13c
            long r4 = r0.f33245f
        L13c:
            long r4 = java.lang.Math.max(r7, r4)
            long r4 = r4 + r12
            java.lang.Object r0 = r2.get(r1)
            androidx.recyclerview.widget.RecyclerView$D r0 = (androidx.recyclerview.widget.RecyclerView.D) r0
            android.view.View r0 = r0.f33215a
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r0.postOnAnimationDelayed(r3, r4)
        L14e:
            return
    }

    @Override // androidx.recyclerview.widget.F
    public final void k(androidx.recyclerview.widget.RecyclerView.D r3) {
            r2 = this;
            r2.x(r3)
            android.view.View r0 = r3.f33215a
            r1 = 0
            r0.setAlpha(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r2 = r2.f65426i
            r2.add(r3)
            return
    }

    @Override // androidx.recyclerview.widget.F
    public final boolean l(androidx.recyclerview.widget.RecyclerView.D r7, androidx.recyclerview.widget.RecyclerView.D r8, int r9, int r10, int r11, int r12) {
            r6 = this;
            if (r7 != r8) goto Ld
            r0 = r6
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            boolean r6 = r0.m(r1, r2, r3, r4, r5)
            return r6
        Ld:
            r0 = r6
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            android.view.View r6 = r1.f33215a
            float r7 = r6.getTranslationX()
            float r9 = r6.getTranslationY()
            float r10 = r6.getAlpha()
            r0.x(r1)
            int r11 = r4 - r2
            float r11 = (float) r11
            float r11 = r11 - r7
            int r11 = (int) r11
            int r12 = r5 - r3
            float r12 = (float) r12
            float r12 = r12 - r9
            int r12 = (int) r12
            r6.setTranslationX(r7)
            r6.setTranslationY(r9)
            r6.setAlpha(r10)
            r0.x(r8)
            int r6 = -r11
            float r6 = (float) r6
            android.view.View r7 = r8.f33215a
            r7.setTranslationX(r6)
            int r6 = -r12
            float r6 = (float) r6
            r7.setTranslationY(r6)
            r6 = 0
            r7.setAlpha(r6)
            java.util.ArrayList<mc.y$d> r6 = r0.f65428k
            mc.y$d r7 = new mc.y$d
            r7.<init>()
            r7.f65444a = r1
            r7.f65445b = r8
            r7.f65446c = r2
            r7.f65447d = r3
            r7.f65448e = r4
            r7.f65449f = r5
            r6.add(r7)
            r6 = 1
            return r6
    }

    @Override // androidx.recyclerview.widget.F
    public final boolean m(androidx.recyclerview.widget.RecyclerView.D r4, int r5, int r6, int r7, int r8) {
            r3 = this;
            android.view.View r0 = r4.f33215a
            float r1 = r0.getTranslationX()
            int r1 = (int) r1
            int r5 = r5 + r1
            android.view.View r1 = r4.f33215a
            float r1 = r1.getTranslationY()
            int r1 = (int) r1
            int r6 = r6 + r1
            r3.x(r4)
            int r1 = r7 - r5
            int r2 = r8 - r6
            if (r1 != 0) goto L38
            if (r2 != 0) goto L38
            r5 = r3
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$u r5 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment.u) r5
            J4.t2 r6 = new J4.t2
            r7 = 2
            r6.<init>(r5, r7, r4)
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r5 = r5.f46623z
            boolean r7 = r5.f46549U0
            if (r7 != 0) goto L2e
            r6.run()
            goto L33
        L2e:
            java.util.LinkedList r5 = r5.f46550V0
            r5.offer(r6)
        L33:
            r3.c(r4)
            r3 = 0
            return r3
        L38:
            if (r1 == 0) goto L3f
            int r1 = -r1
            float r1 = (float) r1
            r0.setTranslationX(r1)
        L3f:
            if (r2 == 0) goto L46
            int r1 = -r2
            float r1 = (float) r1
            r0.setTranslationY(r1)
        L46:
            java.util.ArrayList<mc.y$e> r3 = r3.f65427j
            mc.y$e r0 = new mc.y$e
            r0.<init>()
            r0.f65450a = r4
            r0.f65451b = r5
            r0.f65452c = r6
            r0.f65453d = r7
            r0.f65454e = r8
            r3.add(r0)
            r3 = 1
            return r3
    }

    @Override // androidx.recyclerview.widget.F
    public final void n(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            r0.x(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r0.f65425h
            r0.add(r1)
            return
    }

    public final void t(java.util.ArrayList r2) {
            r1 = this;
            int r1 = r2.size()
            int r1 = r1 + (-1)
        L6:
            if (r1 < 0) goto L1a
            java.lang.Object r0 = r2.get(r1)
            androidx.recyclerview.widget.RecyclerView$D r0 = (androidx.recyclerview.widget.RecyclerView.D) r0
            android.view.View r0 = r0.f33215a
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r0.cancel()
            int r1 = r1 + (-1)
            goto L6
        L1a:
            return
    }

    public final void u() {
            r1 = this;
            boolean r0 = r1.g()
            if (r0 != 0) goto L9
            r1.d()
        L9:
            return
    }

    public final void v(java.util.ArrayList r4, androidx.recyclerview.widget.RecyclerView.D r5) {
            r3 = this;
            int r0 = r4.size()
            int r0 = r0 + (-1)
        L6:
            if (r0 < 0) goto L22
            java.lang.Object r1 = r4.get(r0)
            mc.y$d r1 = (mc.y.d) r1
            boolean r2 = r3.w(r1, r5)
            if (r2 == 0) goto L1f
            androidx.recyclerview.widget.RecyclerView$D r2 = r1.f65444a
            if (r2 != 0) goto L1f
            androidx.recyclerview.widget.RecyclerView$D r2 = r1.f65445b
            if (r2 != 0) goto L1f
            r4.remove(r1)
        L1f:
            int r0 = r0 + (-1)
            goto L6
        L22:
            return
    }

    public final boolean w(mc.y.d r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView$D r0 = r3.f65445b
            r1 = 0
            if (r0 != r4) goto L8
            r3.f65445b = r1
            goto Le
        L8:
            androidx.recyclerview.widget.RecyclerView$D r0 = r3.f65444a
            if (r0 != r4) goto L23
            r3.f65444a = r1
        Le:
            android.view.View r3 = r4.f33215a
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.setAlpha(r0)
            android.view.View r3 = r4.f33215a
            r0 = 0
            r3.setTranslationX(r0)
            r3.setTranslationY(r0)
            r2.c(r4)
            r2 = 1
            return r2
        L23:
            r2 = 0
            return r2
    }

    public final void x(androidx.recyclerview.widget.RecyclerView.D r3) {
            r2 = this;
            android.animation.TimeInterpolator r0 = p263mc.y.f65422v
            if (r0 != 0) goto Lf
            android.animation.ValueAnimator r0 = new android.animation.ValueAnimator
            r0.<init>()
            android.animation.TimeInterpolator r0 = r0.getInterpolator()
            p263mc.y.f65422v = r0
        Lf:
            android.view.View r0 = r3.f33215a
            android.view.ViewPropertyAnimator r0 = r0.animate()
            android.animation.TimeInterpolator r1 = p263mc.y.f65422v
            r0.setInterpolator(r1)
            r2.e(r3)
            return
    }
}
