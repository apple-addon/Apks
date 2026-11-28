package p088dk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p088dk.e, fk.InterfaceC4969l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p088dk.i f56962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f56963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.List<java.lang.annotation.Annotation> f56964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashSet f56965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String[] f56966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p088dk.e[] f56967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.List<java.lang.annotation.Annotation>[] f56968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f56969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.lang.Integer> f56970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p088dk.e[] f56971k;
    public final p020ai.t l;

    public f(java.lang.String r2, p088dk.i r3, int r4, java.util.List<? extends p088dk.e> r5, p088dk.a r6) {
            r1 = this;
            java.lang.String r0 = "serialName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f56961a = r2
            r1.f56962b = r3
            r1.f56963c = r4
            java.util.List<? extends java.lang.annotation.Annotation> r2 = r6.f56941b
            r1.f56964d = r2
            java.util.ArrayList r2 = r6.f56942c
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r2, r3)
            java.util.HashSet r3 = new java.util.HashSet
            r4 = 12
            int r4 = p042bi.p.A(r2, r4)
            int r4 = p042bi.G.n(r4)
            r3.<init>(r4)
            p042bi.v.J0(r2, r3)
            r1.f56965e = r3
            r3 = 0
            java.lang.String[] r4 = new java.lang.String[r3]
            java.lang.Object[] r2 = r2.toArray(r4)
            java.lang.String[] r2 = (java.lang.String[]) r2
            r1.f56966f = r2
            java.util.ArrayList r4 = r6.f56944e
            dk.e[] r4 = fk.C4956a0.b(r4)
            r1.f56967g = r4
            java.util.ArrayList r4 = r6.f56945f
            java.util.List[] r3 = new java.util.List[r3]
            java.lang.Object[] r3 = r4.toArray(r3)
            java.util.List[] r3 = (java.util.List[]) r3
            r1.f56968h = r3
            java.util.ArrayList r3 = r6.f56946g
            boolean[] r3 = p042bi.v.I0(r3)
            r1.f56969i = r3
            bi.B r2 = p042bi.n.r0(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L6c:
            r4 = r2
            bi.C r4 = (p042bi.C) r4
            java.util.Iterator<T> r6 = r4.f36212a
            boolean r6 = r6.hasNext()
            if (r6 == 0) goto L8e
            java.lang.Object r4 = r4.next()
            bi.A r4 = (p042bi.A) r4
            T r6 = r4.f36209b
            int r4 = r4.f36208a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r6, r4)
            r3.add(r0)
            goto L6c
        L8e:
            java.util.Map r2 = p042bi.H.y(r3)
            r1.f56970j = r2
            dk.e[] r2 = fk.C4956a0.b(r5)
            r1.f56971k = r2
            I.q0 r2 = new I.q0
            r3 = 10
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.l = r2
            return
    }

    @Override // fk.InterfaceC4969l
    public final java.util.Set<java.lang.String> a() {
            r0 = this;
            java.util.HashSet r0 = r0.f56965e
            return r0
    }

    @Override // p088dk.e
    public final int c(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r1.f56970j
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L14
            int r1 = r1.intValue()
            return r1
        L14:
            r1 = -3
            return r1
    }

    @Override // p088dk.e
    public final int d() {
            r0 = this;
            int r0 = r0.f56963c
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String e(int r1) {
            r0 = this;
            java.lang.String[] r0 = r0.f56966f
            r0 = r0[r1]
            return r0
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L3
            goto L61
        L3:
            boolean r0 = r7 instanceof p088dk.f
            r1 = 0
            if (r0 != 0) goto L9
            goto L5d
        L9:
            r0 = r7
            dk.e r0 = (p088dk.e) r0
            java.lang.String r2 = r0.h()
            java.lang.String r3 = r6.f56961a
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 != 0) goto L19
            goto L5d
        L19:
            dk.f r7 = (p088dk.f) r7
            dk.e[] r2 = r6.f56971k
            dk.e[] r7 = r7.f56971k
            boolean r7 = java.util.Arrays.equals(r2, r7)
            if (r7 != 0) goto L26
            goto L5d
        L26:
            int r7 = r0.d()
            int r2 = r6.f56963c
            if (r2 == r7) goto L2f
            goto L5d
        L2f:
            r7 = r1
        L30:
            if (r7 >= r2) goto L61
            dk.e[] r3 = r6.f56967g
            r4 = r3[r7]
            java.lang.String r4 = r4.h()
            dk.e r5 = r0.g(r7)
            java.lang.String r5 = r5.h()
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L49
            goto L5d
        L49:
            r3 = r3[r7]
            dk.i r3 = r3.getKind()
            dk.e r4 = r0.g(r7)
            dk.i r4 = r4.getKind()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L5e
        L5d:
            return r1
        L5e:
            int r7 = r7 + 1
            goto L30
        L61:
            r6 = 1
            return r6
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> f(int r1) {
            r0 = this;
            java.util.List<java.lang.annotation.Annotation>[] r0 = r0.f56968h
            r0 = r0[r1]
            return r0
    }

    @Override // p088dk.e
    public final p088dk.e g(int r1) {
            r0 = this;
            dk.e[] r0 = r0.f56967g
            r0 = r0[r1]
            return r0
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> getAnnotations() {
            r0 = this;
            java.util.List<java.lang.annotation.Annotation> r0 = r0.f56964d
            return r0
    }

    @Override // p088dk.e
    public final p088dk.i getKind() {
            r0 = this;
            dk.i r0 = r0.f56962b
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f56961a
            return r0
    }

    public final int hashCode() {
            r0 = this;
            ai.t r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    @Override // p088dk.e
    public final boolean i(int r1) {
            r0 = this;
            boolean[] r0 = r0.f56969i
            boolean r0 = r0[r1]
            return r0
    }

    public final java.lang.String toString() {
            r8 = this;
            r0 = 0
            int r1 = r8.f56963c
            ui.f r2 = p425ui.j.n(r0, r1)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r8.f56961a
            r3 = 40
            java.lang.String r4 = H.C1151a.f(r0, r1, r3)
            D0.b r6 = new D0.b
            r0 = 7
            r6.<init>(r8, r0)
            java.lang.String r3 = ", "
            java.lang.String r5 = ")"
            r7 = 24
            java.lang.String r8 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            return r8
    }
}
