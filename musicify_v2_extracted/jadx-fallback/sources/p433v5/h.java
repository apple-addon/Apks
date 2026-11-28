package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class h extends androidx.fragment.app.Y {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends v5.p.c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements v5.p.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.view.View f77308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f77309b;

        public b(android.view.View r1, java.util.ArrayList r2) {
                r0 = this;
                r0.<init>()
                r0.f77308a = r1
                r0.f77309b = r2
                return
        }

        @Override // v5.p.d
        public final void a() {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void c(p433v5.p r1) {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void d() {
                r0 = this;
                return
        }

        @Override // v5.p.d
        public final void e(p433v5.p r4) {
                r3 = this;
                r4.y(r3)
                android.view.View r4 = r3.f77308a
                r0 = 8
                r4.setVisibility(r0)
                java.util.ArrayList r3 = r3.f77309b
                int r4 = r3.size()
                r0 = 0
                r1 = r0
            L12:
                if (r1 >= r4) goto L20
                java.lang.Object r2 = r3.get(r1)
                android.view.View r2 = (android.view.View) r2
                r2.setVisibility(r0)
                int r1 = r1 + 1
                goto L12
            L20:
                return
        }

        @Override // v5.p.d
        public final void f(p433v5.p r1) {
                r0 = this;
                r1.y(r0)
                r1.a(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends v5.p.c {
    }

    public h() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.Y
    public final void a(android.view.View r1, java.lang.Object r2) {
            r0 = this;
            v5.p r2 = (p433v5.p) r2
            r2.b(r1)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void b(java.lang.Object r4, java.util.ArrayList<android.view.View> r5) {
            r3 = this;
            v5.p r4 = (p433v5.p) r4
            if (r4 != 0) goto L5
            goto L51
        L5:
            boolean r0 = r4 instanceof p433v5.u
            r1 = 0
            if (r0 == 0) goto L2f
            v5.u r4 = (p433v5.u) r4
            java.util.ArrayList<v5.p> r0 = r4.f77377e0
            int r0 = r0.size()
        L12:
            if (r1 >= r0) goto L51
            if (r1 < 0) goto L28
            java.util.ArrayList<v5.p> r2 = r4.f77377e0
            int r2 = r2.size()
            if (r1 < r2) goto L1f
            goto L28
        L1f:
            java.util.ArrayList<v5.p> r2 = r4.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            goto L29
        L28:
            r2 = 0
        L29:
            r3.b(r2, r5)
            int r1 = r1 + 1
            goto L12
        L2f:
            java.util.ArrayList<java.lang.Integer> r3 = r4.f77348e
            boolean r3 = androidx.fragment.app.Y.h(r3)
            if (r3 == 0) goto L51
            java.util.ArrayList<android.view.View> r3 = r4.f77349f
            boolean r3 = androidx.fragment.app.Y.h(r3)
            if (r3 == 0) goto L51
            int r3 = r5.size()
        L43:
            if (r1 >= r3) goto L51
            java.lang.Object r0 = r5.get(r1)
            android.view.View r0 = (android.view.View) r0
            r4.b(r0)
            int r1 = r1 + 1
            goto L43
        L51:
            return
    }

    @Override // androidx.fragment.app.Y
    public final void c(android.view.ViewGroup r1, java.lang.Object r2) {
            r0 = this;
            v5.p r2 = (p433v5.p) r2
            p433v5.t.a(r1, r2)
            return
    }

    @Override // androidx.fragment.app.Y
    public final boolean e(java.lang.Object r1) {
            r0 = this;
            boolean r0 = r1 instanceof p433v5.p
            return r0
    }

    @Override // androidx.fragment.app.Y
    public final java.lang.Object f(java.lang.Object r1) {
            r0 = this;
            if (r1 == 0) goto L9
            v5.p r1 = (p433v5.p) r1
            v5.p r0 = r1.k()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // androidx.fragment.app.Y
    public final java.lang.Object i(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            v5.p r1 = (p433v5.p) r1
            v5.p r2 = (p433v5.p) r2
            v5.p r3 = (p433v5.p) r3
            if (r1 == 0) goto L1b
            if (r2 == 0) goto L1b
            v5.u r0 = new v5.u
            r0.<init>()
            r0.M(r1)
            r0.M(r2)
            r1 = 1
            r0.P(r1)
            r1 = r0
            goto L23
        L1b:
            if (r1 == 0) goto L1e
            goto L23
        L1e:
            if (r2 == 0) goto L22
            r1 = r2
            goto L23
        L22:
            r1 = 0
        L23:
            if (r3 == 0) goto L33
            v5.u r0 = new v5.u
            r0.<init>()
            if (r1 == 0) goto L2f
            r0.M(r1)
        L2f:
            r0.M(r3)
            return r0
        L33:
            return r1
    }

    @Override // androidx.fragment.app.Y
    public final java.lang.Object j(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            v5.u r0 = new v5.u
            r0.<init>()
            if (r1 == 0) goto Lc
            v5.p r1 = (p433v5.p) r1
            r0.M(r1)
        Lc:
            v5.p r2 = (p433v5.p) r2
            r0.M(r2)
            return r0
    }

    @Override // androidx.fragment.app.Y
    public final void k(java.lang.Object r1, android.view.View r2, java.util.ArrayList<android.view.View> r3) {
            r0 = this;
            v5.p r1 = (p433v5.p) r1
            v5.h$b r0 = new v5.h$b
            r0.<init>(r2, r3)
            r1.a(r0)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void l(java.lang.Object r7, java.lang.Object r8, java.util.ArrayList r9, java.lang.Object r10, java.util.ArrayList r11) {
            r6 = this;
            v5.p r7 = (p433v5.p) r7
            v5.i r0 = new v5.i
            r1 = r6
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r7.a(r0)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void m(android.view.View r1, java.lang.Object r2) {
            r0 = this;
            if (r1 == 0) goto L14
            v5.p r2 = (p433v5.p) r2
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            androidx.fragment.app.Y.g(r0, r1)
            v5.h$a r0 = new v5.h$a
            r0.<init>()
            r2.D(r0)
        L14:
            return
    }

    @Override // androidx.fragment.app.Y
    public final void n(java.lang.Object r1, android.graphics.Rect r2) {
            r0 = this;
            v5.p r1 = (p433v5.p) r1
            v5.h$c r0 = new v5.h$c
            r0.<init>()
            r1.D(r0)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void o(java.lang.Object r1, p352r2.d r2, C3.RunnableC0987e r3) {
            r0 = this;
            v5.p r1 = (p433v5.p) r1
            I6.O r0 = new I6.O
            r0.<init>(r1, r3)
            r2.a(r0)
            v5.j r0 = new v5.j
            r0.<init>(r3)
            r1.a(r0)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void p(java.lang.Object r5, android.view.View r6, java.util.ArrayList<android.view.View> r7) {
            r4 = this;
            v5.u r5 = (p433v5.u) r5
            java.util.ArrayList<android.view.View> r0 = r5.f77349f
            r0.clear()
            int r1 = r7.size()
            r2 = 0
        Lc:
            if (r2 >= r1) goto L1a
            java.lang.Object r3 = r7.get(r2)
            android.view.View r3 = (android.view.View) r3
            androidx.fragment.app.Y.d(r3, r0)
            int r2 = r2 + 1
            goto Lc
        L1a:
            r0.add(r6)
            r7.add(r6)
            r4.b(r5, r7)
            return
    }

    @Override // androidx.fragment.app.Y
    public final void q(java.lang.Object r2, java.util.ArrayList<android.view.View> r3, java.util.ArrayList<android.view.View> r4) {
            r1 = this;
            v5.u r2 = (p433v5.u) r2
            if (r2 == 0) goto Lf
            java.util.ArrayList<android.view.View> r0 = r2.f77349f
            r0.clear()
            r0.addAll(r4)
            r1.s(r2, r3, r4)
        Lf:
            return
    }

    @Override // androidx.fragment.app.Y
    public final java.lang.Object r(java.lang.Object r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            v5.u r0 = new v5.u
            r0.<init>()
            v5.p r1 = (p433v5.p) r1
            r0.M(r1)
            return r0
    }

    public final void s(java.lang.Object r4, @android.annotation.SuppressLint({"UnknownNullness"}) java.util.ArrayList<android.view.View> r5, @android.annotation.SuppressLint({"UnknownNullness"}) java.util.ArrayList<android.view.View> r6) {
            r3 = this;
            v5.p r4 = (p433v5.p) r4
            boolean r0 = r4 instanceof p433v5.u
            r1 = 0
            if (r0 == 0) goto L2c
            v5.u r4 = (p433v5.u) r4
            java.util.ArrayList<v5.p> r0 = r4.f77377e0
            int r0 = r0.size()
        Lf:
            if (r1 >= r0) goto L70
            if (r1 < 0) goto L25
            java.util.ArrayList<v5.p> r2 = r4.f77377e0
            int r2 = r2.size()
            if (r1 < r2) goto L1c
            goto L25
        L1c:
            java.util.ArrayList<v5.p> r2 = r4.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            goto L26
        L25:
            r2 = 0
        L26:
            r3.s(r2, r5, r6)
            int r1 = r1 + 1
            goto Lf
        L2c:
            java.util.ArrayList<java.lang.Integer> r3 = r4.f77348e
            boolean r3 = androidx.fragment.app.Y.h(r3)
            if (r3 == 0) goto L70
            java.util.ArrayList<android.view.View> r3 = r4.f77349f
            int r0 = r3.size()
            int r2 = r5.size()
            if (r0 != r2) goto L70
            boolean r3 = r3.containsAll(r5)
            if (r3 == 0) goto L70
            if (r6 != 0) goto L4a
            r3 = r1
            goto L4e
        L4a:
            int r3 = r6.size()
        L4e:
            if (r1 >= r3) goto L5c
            java.lang.Object r0 = r6.get(r1)
            android.view.View r0 = (android.view.View) r0
            r4.b(r0)
            int r1 = r1 + 1
            goto L4e
        L5c:
            int r3 = r5.size()
            int r3 = r3 + (-1)
        L62:
            if (r3 < 0) goto L70
            java.lang.Object r6 = r5.get(r3)
            android.view.View r6 = (android.view.View) r6
            r4.z(r6)
            int r3 = r3 + (-1)
            goto L62
        L70:
            return
    }
}
