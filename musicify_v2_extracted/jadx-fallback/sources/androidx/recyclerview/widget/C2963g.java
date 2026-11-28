package androidx.recyclerview.widget;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2963g extends androidx.recyclerview.widget.F {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static android.animation.TimeInterpolator f33409s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f33410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f33411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.ArrayList<androidx.recyclerview.widget.C2963g.e> f33412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.util.ArrayList<androidx.recyclerview.widget.C2963g.d> f33413k;
    public java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D>> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.C2963g.e>> f33414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.C2963g.d>> f33415n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f33416o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f33417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f33418q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public java.util.ArrayList<androidx.recyclerview.widget.RecyclerView.D> f33419r;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f33420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.C2963g f33421b;

        public a(androidx.recyclerview.widget.C2963g r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f33421b = r1
                r0.f33420a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r10 = this;
                java.util.ArrayList r0 = r10.f33420a
                java.util.Iterator r1 = r0.iterator()
            L6:
                boolean r2 = r1.hasNext()
                androidx.recyclerview.widget.g r4 = r10.f33421b
                if (r2 == 0) goto L56
                java.lang.Object r2 = r1.next()
                androidx.recyclerview.widget.g$e r2 = (androidx.recyclerview.widget.C2963g.e) r2
                androidx.recyclerview.widget.RecyclerView$D r5 = r2.f33432a
                r4.getClass()
                android.view.View r7 = r5.f33215a
                int r3 = r2.f33435d
                int r6 = r2.f33433b
                int r6 = r3 - r6
                int r3 = r2.f33436e
                int r2 = r2.f33434c
                int r8 = r3 - r2
                r2 = 0
                if (r6 == 0) goto L31
                android.view.ViewPropertyAnimator r3 = r7.animate()
                r3.translationX(r2)
            L31:
                if (r8 == 0) goto L3a
                android.view.ViewPropertyAnimator r3 = r7.animate()
                r3.translationY(r2)
            L3a:
                android.view.ViewPropertyAnimator r9 = r7.animate()
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r2 = r4.f33417p
                r2.add(r5)
                long r2 = r4.f33244e
                android.view.ViewPropertyAnimator r2 = r9.setDuration(r2)
                androidx.recyclerview.widget.j r3 = new androidx.recyclerview.widget.j
                r3.<init>(r4, r5, r6, r7, r8, r9)
                android.view.ViewPropertyAnimator r2 = r2.setListener(r3)
                r2.start()
                goto L6
            L56:
                r0.clear()
                java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$e>> r10 = r4.f33414m
                r10.remove(r0)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f33422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.C2963g f33423b;

        public b(androidx.recyclerview.widget.C2963g r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f33423b = r1
                r0.f33422a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r13 = this;
                java.util.ArrayList r0 = r13.f33422a
                java.util.Iterator r1 = r0.iterator()
            L6:
                boolean r2 = r1.hasNext()
                androidx.recyclerview.widget.g r3 = r13.f33423b
                if (r2 == 0) goto L86
                java.lang.Object r2 = r1.next()
                androidx.recyclerview.widget.g$d r2 = (androidx.recyclerview.widget.C2963g.d) r2
                r3.getClass()
                androidx.recyclerview.widget.RecyclerView$D r4 = r2.f33426a
                r5 = 0
                if (r4 != 0) goto L1e
                r4 = r5
                goto L20
            L1e:
                android.view.View r4 = r4.f33215a
            L20:
                androidx.recyclerview.widget.RecyclerView$D r6 = r2.f33427b
                if (r6 == 0) goto L26
                android.view.View r5 = r6.f33215a
            L26:
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r6 = r3.f33419r
                long r7 = r3.f33245f
                r9 = 0
                if (r4 == 0) goto L5c
                android.view.ViewPropertyAnimator r10 = r4.animate()
                android.view.ViewPropertyAnimator r10 = r10.setDuration(r7)
                androidx.recyclerview.widget.RecyclerView$D r11 = r2.f33426a
                r6.add(r11)
                int r11 = r2.f33430e
                int r12 = r2.f33428c
                int r11 = r11 - r12
                float r11 = (float) r11
                r10.translationX(r11)
                int r11 = r2.f33431f
                int r12 = r2.f33429d
                int r11 = r11 - r12
                float r11 = (float) r11
                r10.translationY(r11)
                android.view.ViewPropertyAnimator r11 = r10.alpha(r9)
                androidx.recyclerview.widget.k r12 = new androidx.recyclerview.widget.k
                r12.<init>(r3, r2, r10, r4)
                android.view.ViewPropertyAnimator r4 = r11.setListener(r12)
                r4.start()
            L5c:
                if (r5 == 0) goto L6
                android.view.ViewPropertyAnimator r4 = r5.animate()
                androidx.recyclerview.widget.RecyclerView$D r10 = r2.f33427b
                r6.add(r10)
                android.view.ViewPropertyAnimator r6 = r4.translationX(r9)
                android.view.ViewPropertyAnimator r6 = r6.translationY(r9)
                android.view.ViewPropertyAnimator r6 = r6.setDuration(r7)
                r7 = 1065353216(0x3f800000, float:1.0)
                android.view.ViewPropertyAnimator r6 = r6.alpha(r7)
                androidx.recyclerview.widget.l r7 = new androidx.recyclerview.widget.l
                r7.<init>(r3, r2, r4, r5)
                android.view.ViewPropertyAnimator r2 = r6.setListener(r7)
                r2.start()
                goto L6
            L86:
                r0.clear()
                java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$d>> r13 = r3.f33415n
                r13.remove(r0)
                return
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f33424a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.C2963g f33425b;

        public c(androidx.recyclerview.widget.C2963g r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f33425b = r1
                r0.f33424a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r9 = this;
                java.util.ArrayList r0 = r9.f33424a
                java.util.Iterator r1 = r0.iterator()
            L6:
                boolean r2 = r1.hasNext()
                androidx.recyclerview.widget.g r3 = r9.f33425b
                if (r2 == 0) goto L3b
                java.lang.Object r2 = r1.next()
                androidx.recyclerview.widget.RecyclerView$D r2 = (androidx.recyclerview.widget.RecyclerView.D) r2
                r3.getClass()
                android.view.View r4 = r2.f33215a
                android.view.ViewPropertyAnimator r5 = r4.animate()
                java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r6 = r3.f33416o
                r6.add(r2)
                r6 = 1065353216(0x3f800000, float:1.0)
                android.view.ViewPropertyAnimator r6 = r5.alpha(r6)
                long r7 = r3.f33242c
                android.view.ViewPropertyAnimator r6 = r6.setDuration(r7)
                androidx.recyclerview.widget.i r7 = new androidx.recyclerview.widget.i
                r7.<init>(r4, r5, r3, r2)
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

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.D f33426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.D f33427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33429d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33430e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33431f;

        @android.annotation.SuppressLint({"UnknownNullness"})
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ChangeInfo{oldHolder="
                r0.<init>(r1)
                androidx.recyclerview.widget.RecyclerView$D r1 = r2.f33426a
                r0.append(r1)
                java.lang.String r1 = ", newHolder="
                r0.append(r1)
                androidx.recyclerview.widget.RecyclerView$D r1 = r2.f33427b
                r0.append(r1)
                java.lang.String r1 = ", fromX="
                r0.append(r1)
                int r1 = r2.f33428c
                r0.append(r1)
                java.lang.String r1 = ", fromY="
                r0.append(r1)
                int r1 = r2.f33429d
                r0.append(r1)
                java.lang.String r1 = ", toX="
                r0.append(r1)
                int r1 = r2.f33430e
                r0.append(r1)
                java.lang.String r1 = ", toY="
                r0.append(r1)
                int r2 = r2.f33431f
                r1 = 125(0x7d, float:1.75E-43)
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.D f33432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f33434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f33435d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33436e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final boolean b(androidx.recyclerview.widget.RecyclerView.D r1, java.util.List<java.lang.Object> r2) {
            r0 = this;
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L13
            boolean r0 = r0.f33051g
            if (r0 == 0) goto L13
            boolean r0 = r1.h()
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = 0
            return r0
        L13:
            r0 = 1
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void e(androidx.recyclerview.widget.RecyclerView.D r9) {
            r8 = this;
            android.view.View r0 = r9.f33215a
            android.view.ViewPropertyAnimator r1 = r0.animate()
            r1.cancel()
            java.util.ArrayList<androidx.recyclerview.widget.g$e> r1 = r8.f33412j
            int r2 = r1.size()
            int r2 = r2 + (-1)
        L11:
            r3 = 0
            if (r2 < 0) goto L2d
            java.lang.Object r4 = r1.get(r2)
            androidx.recyclerview.widget.g$e r4 = (androidx.recyclerview.widget.C2963g.e) r4
            androidx.recyclerview.widget.RecyclerView$D r4 = r4.f33432a
            if (r4 != r9) goto L2a
            r0.setTranslationY(r3)
            r0.setTranslationX(r3)
            r8.c(r9)
            r1.remove(r2)
        L2a:
            int r2 = r2 + (-1)
            goto L11
        L2d:
            java.util.ArrayList<androidx.recyclerview.widget.g$d> r1 = r8.f33413k
            r8.v(r1, r9)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r1 = r8.f33410h
            boolean r1 = r1.remove(r9)
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L42
            r0.setAlpha(r2)
            r8.o(r9)
        L42:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r1 = r8.f33411i
            boolean r1 = r1.remove(r9)
            if (r1 == 0) goto L50
            r0.setAlpha(r2)
            r8.c(r9)
        L50:
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$d>> r1 = r8.f33415n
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
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$e>> r1 = r8.f33414m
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
            androidx.recyclerview.widget.g$e r7 = (androidx.recyclerview.widget.C2963g.e) r7
            androidx.recyclerview.widget.RecyclerView$D r7 = r7.f33432a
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
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33418q
            r0.remove(r9)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33416o
            r0.remove(r9)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33419r
            r0.remove(r9)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33417p
            r0.remove(r9)
            r8.u()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void f() {
            r8 = this;
            java.util.ArrayList<androidx.recyclerview.widget.g$e> r0 = r8.f33412j
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L8:
            r2 = 0
            if (r1 < 0) goto L26
            java.lang.Object r3 = r0.get(r1)
            androidx.recyclerview.widget.g$e r3 = (androidx.recyclerview.widget.C2963g.e) r3
            androidx.recyclerview.widget.RecyclerView$D r4 = r3.f33432a
            android.view.View r4 = r4.f33215a
            r4.setTranslationY(r2)
            r4.setTranslationX(r2)
            androidx.recyclerview.widget.RecyclerView$D r2 = r3.f33432a
            r8.c(r2)
            r0.remove(r1)
            int r1 = r1 + (-1)
            goto L8
        L26:
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33410h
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
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33411i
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
            java.util.ArrayList<androidx.recyclerview.widget.g$d> r0 = r8.f33413k
            int r1 = r0.size()
            int r1 = r1 + (-1)
        L67:
            if (r1 < 0) goto L80
            java.lang.Object r4 = r0.get(r1)
            androidx.recyclerview.widget.g$d r4 = (androidx.recyclerview.widget.C2963g.d) r4
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f33426a
            if (r5 == 0) goto L76
            r8.w(r4, r5)
        L76:
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f33427b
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
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$e>> r0 = r8.f33414m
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
            androidx.recyclerview.widget.g$e r6 = (androidx.recyclerview.widget.C2963g.e) r6
            androidx.recyclerview.widget.RecyclerView$D r7 = r6.f33432a
            android.view.View r7 = r7.f33215a
            r7.setTranslationY(r2)
            r7.setTranslationX(r2)
            androidx.recyclerview.widget.RecyclerView$D r6 = r6.f33432a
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
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$d>> r0 = r8.f33415n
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
            androidx.recyclerview.widget.g$d r4 = (androidx.recyclerview.widget.C2963g.d) r4
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f33426a
            if (r5 == 0) goto L126
            r8.w(r4, r5)
        L126:
            androidx.recyclerview.widget.RecyclerView$D r5 = r4.f33427b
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
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33418q
            r8.t(r0)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33417p
            r8.t(r0)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33416o
            r8.t(r0)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r8.f33419r
            r8.t(r0)
            r8.d()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final boolean g() {
            r1 = this;
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f33411i
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.g$d> r0 = r1.f33413k
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.g$e> r0 = r1.f33412j
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f33410h
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f33417p
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f33418q
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f33416o
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r1.f33419r
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$e>> r0 = r1.f33414m
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D>> r0 = r1.l
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$d>> r1 = r1.f33415n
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
            r15 = this;
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r15.f33410h
            boolean r1 = r0.isEmpty()
            java.util.ArrayList<androidx.recyclerview.widget.g$e> r2 = r15.f33412j
            boolean r3 = r2.isEmpty()
            java.util.ArrayList<androidx.recyclerview.widget.g$d> r4 = r15.f33413k
            boolean r5 = r4.isEmpty()
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r6 = r15.f33411i
            boolean r7 = r6.isEmpty()
            if (r1 == 0) goto L22
            if (r3 == 0) goto L22
            if (r7 == 0) goto L22
            if (r5 == 0) goto L22
            goto Lf5
        L22:
            java.util.Iterator r8 = r0.iterator()
        L26:
            boolean r9 = r8.hasNext()
            long r10 = r15.f33243d
            if (r9 == 0) goto L55
            java.lang.Object r9 = r8.next()
            androidx.recyclerview.widget.RecyclerView$D r9 = (androidx.recyclerview.widget.RecyclerView.D) r9
            android.view.View r12 = r9.f33215a
            android.view.ViewPropertyAnimator r13 = r12.animate()
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r14 = r15.f33418q
            r14.add(r9)
            android.view.ViewPropertyAnimator r10 = r13.setDuration(r10)
            r11 = 0
            android.view.ViewPropertyAnimator r10 = r10.alpha(r11)
            androidx.recyclerview.widget.h r11 = new androidx.recyclerview.widget.h
            r11.<init>(r12, r13, r15, r9)
            android.view.ViewPropertyAnimator r9 = r10.setListener(r11)
            r9.start()
            goto L26
        L55:
            r0.clear()
            r0 = 0
            if (r3 != 0) goto L85
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r8.addAll(r2)
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$e>> r9 = r15.f33414m
            r9.add(r8)
            r2.clear()
            androidx.recyclerview.widget.g$a r2 = new androidx.recyclerview.widget.g$a
            r2.<init>(r15, r8)
            if (r1 != 0) goto L82
            java.lang.Object r8 = r8.get(r0)
            androidx.recyclerview.widget.g$e r8 = (androidx.recyclerview.widget.C2963g.e) r8
            androidx.recyclerview.widget.RecyclerView$D r8 = r8.f33432a
            android.view.View r8 = r8.f33215a
            java.util.WeakHashMap<android.view.View, x2.Q> r9 = p468x2.E.f82782a
            r8.postOnAnimationDelayed(r2, r10)
            goto L85
        L82:
            r2.run()
        L85:
            if (r5 != 0) goto Lb1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.addAll(r4)
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.g$d>> r8 = r15.f33415n
            r8.add(r2)
            r4.clear()
            androidx.recyclerview.widget.g$b r4 = new androidx.recyclerview.widget.g$b
            r4.<init>(r15, r2)
            if (r1 != 0) goto Lae
            java.lang.Object r2 = r2.get(r0)
            androidx.recyclerview.widget.g$d r2 = (androidx.recyclerview.widget.C2963g.d) r2
            androidx.recyclerview.widget.RecyclerView$D r2 = r2.f33426a
            android.view.View r2 = r2.f33215a
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            r2.postOnAnimationDelayed(r4, r10)
            goto Lb1
        Lae:
            r4.run()
        Lb1:
            if (r7 != 0) goto Lf5
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.addAll(r6)
            java.util.ArrayList<java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D>> r4 = r15.l
            r4.add(r2)
            r6.clear()
            androidx.recyclerview.widget.g$c r4 = new androidx.recyclerview.widget.g$c
            r4.<init>(r15, r2)
            if (r1 == 0) goto Ld3
            if (r3 == 0) goto Ld3
            if (r5 != 0) goto Lcf
            goto Ld3
        Lcf:
            r4.run()
            return
        Ld3:
            r6 = 0
            if (r1 != 0) goto Ld8
            goto Ld9
        Ld8:
            r10 = r6
        Ld9:
            if (r3 != 0) goto Lde
            long r8 = r15.f33244e
            goto Ldf
        Lde:
            r8 = r6
        Ldf:
            if (r5 != 0) goto Le3
            long r6 = r15.f33245f
        Le3:
            long r5 = java.lang.Math.max(r8, r6)
            long r5 = r5 + r10
            java.lang.Object r15 = r2.get(r0)
            androidx.recyclerview.widget.RecyclerView$D r15 = (androidx.recyclerview.widget.RecyclerView.D) r15
            android.view.View r15 = r15.f33215a
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            r15.postOnAnimationDelayed(r4, r5)
        Lf5:
            return
    }

    @Override // androidx.recyclerview.widget.F
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void k(androidx.recyclerview.widget.RecyclerView.D r3) {
            r2 = this;
            r2.x(r3)
            android.view.View r0 = r3.f33215a
            r1 = 0
            r0.setAlpha(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r2 = r2.f33411i
            r2.add(r3)
            return
    }

    @Override // androidx.recyclerview.widget.F
    @android.annotation.SuppressLint({"UnknownNullness"})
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
            java.util.ArrayList<androidx.recyclerview.widget.g$d> r6 = r0.f33413k
            androidx.recyclerview.widget.g$d r7 = new androidx.recyclerview.widget.g$d
            r7.<init>()
            r7.f33426a = r1
            r7.f33427b = r8
            r7.f33428c = r2
            r7.f33429d = r3
            r7.f33430e = r4
            r7.f33431f = r5
            r6.add(r7)
            r6 = 1
            return r6
    }

    @Override // androidx.recyclerview.widget.F
    @android.annotation.SuppressLint({"UnknownNullness"})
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
            if (r1 != 0) goto L20
            if (r2 != 0) goto L20
            r3.c(r4)
            r3 = 0
            return r3
        L20:
            if (r1 == 0) goto L27
            int r1 = -r1
            float r1 = (float) r1
            r0.setTranslationX(r1)
        L27:
            if (r2 == 0) goto L2e
            int r1 = -r2
            float r1 = (float) r1
            r0.setTranslationY(r1)
        L2e:
            java.util.ArrayList<androidx.recyclerview.widget.g$e> r3 = r3.f33412j
            androidx.recyclerview.widget.g$e r0 = new androidx.recyclerview.widget.g$e
            r0.<init>()
            r0.f33432a = r4
            r0.f33433b = r5
            r0.f33434c = r6
            r0.f33435d = r7
            r0.f33436e = r8
            r3.add(r0)
            r3 = 1
            return r3
    }

    @Override // androidx.recyclerview.widget.F
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final void n(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            r0.x(r1)
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$D> r0 = r0.f33410h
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
            androidx.recyclerview.widget.g$d r1 = (androidx.recyclerview.widget.C2963g.d) r1
            boolean r2 = r3.w(r1, r5)
            if (r2 == 0) goto L1f
            androidx.recyclerview.widget.RecyclerView$D r2 = r1.f33426a
            if (r2 != 0) goto L1f
            androidx.recyclerview.widget.RecyclerView$D r2 = r1.f33427b
            if (r2 != 0) goto L1f
            r4.remove(r1)
        L1f:
            int r0 = r0 + (-1)
            goto L6
        L22:
            return
    }

    public final boolean w(androidx.recyclerview.widget.C2963g.d r3, androidx.recyclerview.widget.RecyclerView.D r4) {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView$D r0 = r3.f33427b
            r1 = 0
            if (r0 != r4) goto L8
            r3.f33427b = r1
            goto Le
        L8:
            androidx.recyclerview.widget.RecyclerView$D r0 = r3.f33426a
            if (r0 != r4) goto L23
            r3.f33426a = r1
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
            android.animation.TimeInterpolator r0 = androidx.recyclerview.widget.C2963g.f33409s
            if (r0 != 0) goto Lf
            android.animation.ValueAnimator r0 = new android.animation.ValueAnimator
            r0.<init>()
            android.animation.TimeInterpolator r0 = r0.getInterpolator()
            androidx.recyclerview.widget.C2963g.f33409s = r0
        Lf:
            android.view.View r0 = r3.f33215a
            android.view.ViewPropertyAnimator r0 = r0.animate()
            android.animation.TimeInterpolator r1 = androidx.recyclerview.widget.C2963g.f33409s
            r0.setInterpolator(r1)
            r2.e(r3)
            return
    }
}
