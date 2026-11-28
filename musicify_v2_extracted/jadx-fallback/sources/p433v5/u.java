package p433v5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class u extends p433v5.p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public java.util.ArrayList<p433v5.p> f77377e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f77378f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f77379g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f77380h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f77381i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public p433v5.p[] f77382j0;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p433v5.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p433v5.p f77383a;

        public a(p433v5.p r1) {
                r0 = this;
                r0.<init>()
                r0.f77383a = r1
                return
        }

        @Override // v5.p.d
        public final void e(p433v5.p r2) {
                r1 = this;
                v5.p r0 = r1.f77383a
                r0.B()
                r2.y(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p433v5.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p433v5.u f77384a;

        @Override // v5.p.d
        public final void e(p433v5.p r3) {
                r2 = this;
                v5.u r0 = r2.f77384a
                int r1 = r0.f77379g0
                int r1 = r1 + (-1)
                r0.f77379g0 = r1
                if (r1 != 0) goto L10
                r1 = 0
                r0.f77380h0 = r1
                r0.n()
            L10:
                r3.y(r2)
                return
        }

        @Override // p433v5.s, v5.p.d
        public final void f(p433v5.p r1) {
                r0 = this;
                v5.u r0 = r0.f77384a
                boolean r1 = r0.f77380h0
                if (r1 != 0) goto Lc
                r0.I()
                r1 = 1
                r0.f77380h0 = r1
            Lc:
                return
        }
    }

    public u() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f77377e0 = r0
            r0 = 1
            r1.f77378f0 = r0
            r0 = 0
            r1.f77380h0 = r0
            r1.f77381i0 = r0
            return
    }

    @Override // p433v5.p
    public final void A(android.view.View r6) {
            r5 = this;
            super.A(r6)
            v5.p[] r0 = r5.f77382j0
            r1 = 0
            r5.f77382j0 = r1
            if (r0 != 0) goto L12
            java.util.ArrayList<v5.p> r0 = r5.f77377e0
            int r0 = r0.size()
            v5.p[] r0 = new p433v5.p[r0]
        L12:
            java.util.ArrayList<v5.p> r2 = r5.f77377e0
            java.lang.Object[] r0 = r2.toArray(r0)
            v5.p[] r0 = (p433v5.p[]) r0
            java.util.ArrayList<v5.p> r2 = r5.f77377e0
            int r2 = r2.size()
            r3 = 0
        L21:
            if (r3 >= r2) goto L2b
            r4 = r0[r3]
            r4.A(r6)
            int r3 = r3 + 1
            goto L21
        L2b:
            java.util.Arrays.fill(r0, r1)
            r5.f77382j0 = r0
            return
    }

    @Override // p433v5.p
    public final void B() {
            r4 = this;
            java.util.ArrayList<v5.p> r0 = r4.f77377e0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            r4.I()
            r4.n()
            return
        Lf:
            v5.u$b r0 = new v5.u$b
            r0.<init>()
            r0.f77384a = r4
            java.util.ArrayList<v5.p> r1 = r4.f77377e0
            java.util.Iterator r1 = r1.iterator()
        L1c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2c
            java.lang.Object r2 = r1.next()
            v5.p r2 = (p433v5.p) r2
            r2.a(r0)
            goto L1c
        L2c:
            java.util.ArrayList<v5.p> r0 = r4.f77377e0
            int r0 = r0.size()
            r4.f77379g0 = r0
            boolean r0 = r4.f77378f0
            if (r0 != 0) goto L6d
            r0 = 1
        L39:
            java.util.ArrayList<v5.p> r1 = r4.f77377e0
            int r1 = r1.size()
            if (r0 >= r1) goto L5e
            java.util.ArrayList<v5.p> r1 = r4.f77377e0
            int r2 = r0 + (-1)
            java.lang.Object r1 = r1.get(r2)
            v5.p r1 = (p433v5.p) r1
            java.util.ArrayList<v5.p> r2 = r4.f77377e0
            java.lang.Object r2 = r2.get(r0)
            v5.p r2 = (p433v5.p) r2
            v5.u$a r3 = new v5.u$a
            r3.<init>(r2)
            r1.a(r3)
            int r0 = r0 + 1
            goto L39
        L5e:
            java.util.ArrayList<v5.p> r4 = r4.f77377e0
            r0 = 0
            java.lang.Object r4 = r4.get(r0)
            v5.p r4 = (p433v5.p) r4
            if (r4 == 0) goto L83
            r4.B()
            return
        L6d:
            java.util.ArrayList<v5.p> r4 = r4.f77377e0
            java.util.Iterator r4 = r4.iterator()
        L73:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r0 = r4.next()
            v5.p r0 = (p433v5.p) r0
            r0.B()
            goto L73
        L83:
            return
    }

    @Override // p433v5.p
    public final /* bridge */ /* synthetic */ void C(long r1) {
            r0 = this;
            r0.N(r1)
            return
    }

    @Override // p433v5.p
    public final void D(v5.p.c r4) {
            r3 = this;
            r3.f77342Y = r4
            int r0 = r3.f77381i0
            r0 = r0 | 8
            r3.f77381i0 = r0
            java.util.ArrayList<v5.p> r0 = r3.f77377e0
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<v5.p> r2 = r3.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            r2.D(r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            return
    }

    @Override // p433v5.p
    public final /* bridge */ /* synthetic */ void E(android.animation.TimeInterpolator r1) {
            r0 = this;
            r0.O(r1)
            return
    }

    @Override // p433v5.p
    public final void F(v5.p.a r3) {
            r2 = this;
            super.F(r3)
            int r0 = r2.f77381i0
            r0 = r0 | 4
            r2.f77381i0 = r0
            java.util.ArrayList<v5.p> r0 = r2.f77377e0
            if (r0 == 0) goto L24
            r0 = 0
        Le:
            java.util.ArrayList<v5.p> r1 = r2.f77377e0
            int r1 = r1.size()
            if (r0 >= r1) goto L24
            java.util.ArrayList<v5.p> r1 = r2.f77377e0
            java.lang.Object r1 = r1.get(r0)
            v5.p r1 = (p433v5.p) r1
            r1.F(r3)
            int r0 = r0 + 1
            goto Le
        L24:
            return
    }

    @Override // p433v5.p
    public final void G() {
            r3 = this;
            int r0 = r3.f77381i0
            r0 = r0 | 2
            r3.f77381i0 = r0
            java.util.ArrayList<v5.p> r0 = r3.f77377e0
            int r0 = r0.size()
            r1 = 0
        Ld:
            if (r1 >= r0) goto L1d
            java.util.ArrayList<v5.p> r2 = r3.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            r2.G()
            int r1 = r1 + 1
            goto Ld
        L1d:
            return
    }

    @Override // p433v5.p
    public final void H(long r1) {
            r0 = this;
            r0.f77345b = r1
            return
    }

    @Override // p433v5.p
    public final java.lang.String J(java.lang.String r6) {
            r5 = this;
            java.lang.String r0 = super.J(r6)
            r1 = 0
        L5:
            java.util.ArrayList<v5.p> r2 = r5.f77377e0
            int r2 = r2.size()
            if (r1 >= r2) goto L3a
            java.lang.String r2 = "\n"
            java.lang.StringBuilder r0 = A.e.e(r0, r2)
            java.util.ArrayList<v5.p> r2 = r5.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r6)
            java.lang.String r4 = "  "
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r2 = r2.J(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            int r1 = r1 + 1
            goto L5
        L3a:
            return r0
    }

    public final void K(com.apple.android.music.player.fragment.p0 r1) {
            r0 = this;
            super.a(r1)
            return
    }

    public final void M(p433v5.p r5) {
            r4 = this;
            java.util.ArrayList<v5.p> r0 = r4.f77377e0
            r0.add(r5)
            r5.f77353k = r4
            long r0 = r4.f77346c
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L12
            r5.C(r0)
        L12:
            int r0 = r4.f77381i0
            r0 = r0 & 1
            if (r0 == 0) goto L1d
            android.animation.TimeInterpolator r0 = r4.f77347d
            r5.E(r0)
        L1d:
            int r0 = r4.f77381i0
            r0 = r0 & 2
            if (r0 == 0) goto L26
            r5.G()
        L26:
            int r0 = r4.f77381i0
            r0 = r0 & 4
            if (r0 == 0) goto L31
            v5.p$a r0 = r4.f77343Z
            r5.F(r0)
        L31:
            int r0 = r4.f77381i0
            r0 = r0 & 8
            if (r0 == 0) goto L3c
            v5.p$c r4 = r4.f77342Y
            r5.D(r4)
        L3c:
            return
    }

    public final void N(long r4) {
            r3 = this;
            r3.f77346c = r4
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L21
            java.util.ArrayList<v5.p> r0 = r3.f77377e0
            if (r0 == 0) goto L21
            int r0 = r0.size()
            r1 = 0
        L11:
            if (r1 >= r0) goto L21
            java.util.ArrayList<v5.p> r2 = r3.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            r2.C(r4)
            int r1 = r1 + 1
            goto L11
        L21:
            return
    }

    public final void O(android.animation.TimeInterpolator r4) {
            r3 = this;
            int r0 = r3.f77381i0
            r0 = r0 | 1
            r3.f77381i0 = r0
            java.util.ArrayList<v5.p> r0 = r3.f77377e0
            if (r0 == 0) goto L1f
            int r0 = r0.size()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L1f
            java.util.ArrayList<v5.p> r2 = r3.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            r2.E(r4)
            int r1 = r1 + 1
            goto Lf
        L1f:
            r3.f77347d = r4
            return
    }

    public final void P(int r2) {
            r1 = this;
            r0 = 1
            if (r2 == 0) goto L15
            if (r2 != r0) goto L9
            r2 = 0
            r1.f77378f0 = r2
            return
        L9:
            android.util.AndroidRuntimeException r1 = new android.util.AndroidRuntimeException
            java.lang.String r0 = "Invalid parameter for TransitionSet ordering: "
            java.lang.String r2 = F9.c.a(r2, r0)
            r1.<init>(r2)
            throw r1
        L15:
            r1.f77378f0 = r0
            return
    }

    @Override // p433v5.p
    public final void b(android.view.View r3) {
            r2 = this;
            r0 = 0
        L1:
            java.util.ArrayList<v5.p> r1 = r2.f77377e0
            int r1 = r1.size()
            if (r0 >= r1) goto L17
            java.util.ArrayList<v5.p> r1 = r2.f77377e0
            java.lang.Object r1 = r1.get(r0)
            v5.p r1 = (p433v5.p) r1
            r1.b(r3)
            int r0 = r0 + 1
            goto L1
        L17:
            java.util.ArrayList<android.view.View> r2 = r2.f77349f
            r2.add(r3)
            return
    }

    @Override // p433v5.p
    public final void cancel() {
            r5 = this;
            super.cancel()
            v5.p[] r0 = r5.f77382j0
            r1 = 0
            r5.f77382j0 = r1
            if (r0 != 0) goto L12
            java.util.ArrayList<v5.p> r0 = r5.f77377e0
            int r0 = r0.size()
            v5.p[] r0 = new p433v5.p[r0]
        L12:
            java.util.ArrayList<v5.p> r2 = r5.f77377e0
            java.lang.Object[] r0 = r2.toArray(r0)
            v5.p[] r0 = (p433v5.p[]) r0
            java.util.ArrayList<v5.p> r2 = r5.f77377e0
            int r2 = r2.size()
            r3 = 0
        L21:
            if (r3 >= r2) goto L2b
            r4 = r0[r3]
            r4.cancel()
            int r3 = r3 + 1
            goto L21
        L2b:
            java.util.Arrays.fill(r0, r1)
            r5.f77382j0 = r0
            return
    }

    @Override // p433v5.p
    public final /* bridge */ /* synthetic */ java.lang.Object clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            v5.p r0 = r0.k()
            return r0
    }

    @Override // p433v5.p
    public final void e(p433v5.v r3) {
            r2 = this;
            android.view.View r0 = r3.f77386b
            boolean r0 = r2.v(r0)
            if (r0 == 0) goto L2b
            java.util.ArrayList<v5.p> r2 = r2.f77377e0
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            v5.p r0 = (p433v5.p) r0
            android.view.View r1 = r3.f77386b
            boolean r1 = r0.v(r1)
            if (r1 == 0) goto Le
            r0.e(r3)
            java.util.ArrayList<v5.p> r1 = r3.f77387c
            r1.add(r0)
            goto Le
        L2b:
            return
    }

    @Override // p433v5.p
    public final void g(p433v5.v r4) {
            r3 = this;
            java.util.ArrayList<v5.p> r0 = r3.f77377e0
            int r0 = r0.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L17
            java.util.ArrayList<v5.p> r2 = r3.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            r2.g(r4)
            int r1 = r1 + 1
            goto L7
        L17:
            return
    }

    @Override // p433v5.p
    public final void h(p433v5.v r3) {
            r2 = this;
            android.view.View r0 = r3.f77386b
            boolean r0 = r2.v(r0)
            if (r0 == 0) goto L2b
            java.util.ArrayList<v5.p> r2 = r2.f77377e0
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2b
            java.lang.Object r0 = r2.next()
            v5.p r0 = (p433v5.p) r0
            android.view.View r1 = r3.f77386b
            boolean r1 = r0.v(r1)
            if (r1 == 0) goto Le
            r0.h(r3)
            java.util.ArrayList<v5.p> r1 = r3.f77387c
            r1.add(r0)
            goto Le
        L2b:
            return
    }

    @Override // p433v5.p
    public final p433v5.p k() {
            r5 = this;
            v5.p r0 = super.k()
            v5.u r0 = (p433v5.u) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f77377e0 = r1
            java.util.ArrayList<v5.p> r1 = r5.f77377e0
            int r1 = r1.size()
            r2 = 0
        L14:
            if (r2 >= r1) goto L2c
            java.util.ArrayList<v5.p> r3 = r5.f77377e0
            java.lang.Object r3 = r3.get(r2)
            v5.p r3 = (p433v5.p) r3
            v5.p r3 = r3.k()
            java.util.ArrayList<v5.p> r4 = r0.f77377e0
            r4.add(r3)
            r3.f77353k = r0
            int r2 = r2 + 1
            goto L14
        L2c:
            return r0
    }

    @Override // p433v5.p
    public final void m(android.view.ViewGroup r12, p433v5.w r13, p433v5.w r14, java.util.ArrayList<p433v5.v> r15, java.util.ArrayList<p433v5.v> r16) {
            r11 = this;
            long r0 = r11.f77345b
            java.util.ArrayList<v5.p> r2 = r11.f77377e0
            int r2 = r2.size()
            r3 = 0
        L9:
            if (r3 >= r2) goto L3d
            java.util.ArrayList<v5.p> r4 = r11.f77377e0
            java.lang.Object r4 = r4.get(r3)
            r5 = r4
            v5.p r5 = (p433v5.p) r5
            r6 = 0
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 <= 0) goto L21
            boolean r4 = r11.f77378f0
            if (r4 != 0) goto L28
            if (r3 != 0) goto L21
            goto L28
        L21:
            r6 = r12
            r7 = r13
            r8 = r14
            r9 = r15
            r10 = r16
            goto L37
        L28:
            long r8 = r5.f77345b
            int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r4 <= 0) goto L33
            long r8 = r8 + r0
            r5.H(r8)
            goto L21
        L33:
            r5.H(r0)
            goto L21
        L37:
            r5.m(r6, r7, r8, r9, r10)
            int r3 = r3 + 1
            goto L9
        L3d:
            return
    }

    @Override // p433v5.p
    public final void x(android.view.ViewGroup r4) {
            r3 = this;
            super.x(r4)
            java.util.ArrayList<v5.p> r0 = r3.f77377e0
            int r0 = r0.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L1a
            java.util.ArrayList<v5.p> r2 = r3.f77377e0
            java.lang.Object r2 = r2.get(r1)
            v5.p r2 = (p433v5.p) r2
            r2.x(r4)
            int r1 = r1 + 1
            goto La
        L1a:
            return
    }

    @Override // p433v5.p
    public final p433v5.p y(v5.p.d r1) {
            r0 = this;
            super.y(r1)
            return r0
    }

    @Override // p433v5.p
    public final void z(android.view.View r3) {
            r2 = this;
            r0 = 0
        L1:
            java.util.ArrayList<v5.p> r1 = r2.f77377e0
            int r1 = r1.size()
            if (r0 >= r1) goto L17
            java.util.ArrayList<v5.p> r1 = r2.f77377e0
            java.lang.Object r1 = r1.get(r0)
            v5.p r1 = (p433v5.p) r1
            r1.z(r3)
            int r0 = r0 + 1
            goto L1
        L17:
            java.util.ArrayList<android.view.View> r2 = r2.f77349f
            r2.remove(r3)
            return
    }
}
