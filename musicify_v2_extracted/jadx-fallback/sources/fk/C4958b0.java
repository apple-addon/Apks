package fk;

/* JADX INFO: renamed from: fk.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4958b0 implements p088dk.e, fk.InterfaceC4969l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f58297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fk.C<?> f58298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String[] f58301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.List<java.lang.annotation.Annotation>[] f58302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f58303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f58304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.lang.Object f58305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f58306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.Object f58307k;
    public final java.lang.Object l;

    public C4958b0(java.lang.String r2, fk.C<?> r3, int r4) {
            r1 = this;
            r1.<init>()
            r1.f58297a = r2
            r1.f58298b = r3
            r1.f58299c = r4
            r2 = -1
            r1.f58300d = r2
            java.lang.String[] r2 = new java.lang.String[r4]
            r3 = 0
        Lf:
            if (r3 >= r4) goto L18
            java.lang.String r0 = "[UNINITIALIZED]"
            r2[r3] = r0
            int r3 = r3 + 1
            goto Lf
        L18:
            r1.f58301e = r2
            int r2 = r1.f58299c
            java.util.List[] r3 = new java.util.List[r2]
            r1.f58302f = r3
            boolean[] r2 = new boolean[r2]
            r1.f58304h = r2
            bi.y r2 = p042bi.y.f36259a
            r1.f58305i = r2
            ai.m r2 = p020ai.m.PUBLICATION
            Ck.C r3 = new Ck.C
            r4 = 7
            r3.<init>(r1, r4)
            ai.k r3 = p020ai.l.a(r2, r3)
            r1.f58306j = r3
            Ck.D r3 = new Ck.D
            r4 = 4
            r3.<init>(r1, r4)
            ai.k r3 = p020ai.l.a(r2, r3)
            r1.f58307k = r3
            K.b r3 = new K.b
            r4 = 3
            r3.<init>(r1, r4)
            ai.k r2 = p020ai.l.a(r2, r3)
            r1.l = r2
            return
    }

    @Override // fk.InterfaceC4969l
    public final java.util.Set<java.lang.String> a() {
            r0 = this;
            java.lang.Object r0 = r0.f58305i
            java.util.Set r0 = r0.keySet()
            return r0
    }

    @Override // p088dk.e
    public final int c(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f58305i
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
            int r0 = r0.f58299c
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String e(int r1) {
            r0 = this;
            java.lang.String[] r0 = r0.f58301e
            r0 = r0[r1]
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            if (r5 != r6) goto L4
            goto L70
        L4:
            boolean r0 = r6 instanceof fk.C4958b0
            r1 = 0
            if (r0 != 0) goto La
            goto L6c
        La:
            java.lang.String r0 = r5.f58297a
            r2 = r6
            dk.e r2 = (p088dk.e) r2
            java.lang.String r3 = r2.h()
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L1a
            goto L6c
        L1a:
            fk.b0 r6 = (fk.C4958b0) r6
            java.lang.Object r0 = r5.f58307k
            java.lang.Object r0 = r0.getValue()
            dk.e[] r0 = (p088dk.e[]) r0
            java.lang.Object r6 = r6.f58307k
            java.lang.Object r6 = r6.getValue()
            dk.e[] r6 = (p088dk.e[]) r6
            boolean r6 = java.util.Arrays.equals(r0, r6)
            if (r6 != 0) goto L33
            goto L6c
        L33:
            int r6 = r2.d()
            int r0 = r5.f58299c
            if (r0 == r6) goto L3c
            goto L6c
        L3c:
            r6 = r1
        L3d:
            if (r6 >= r0) goto L70
            dk.e r3 = r5.g(r6)
            java.lang.String r3 = r3.h()
            dk.e r4 = r2.g(r6)
            java.lang.String r4 = r4.h()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L56
            goto L6c
        L56:
            dk.e r3 = r5.g(r6)
            dk.i r3 = r3.getKind()
            dk.e r4 = r2.g(r6)
            dk.i r4 = r4.getKind()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L6d
        L6c:
            return r1
        L6d:
            int r6 = r6 + 1
            goto L3d
        L70:
            r5 = 1
            return r5
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> f(int r1) {
            r0 = this;
            java.util.List<java.lang.annotation.Annotation>[] r0 = r0.f58302f
            r0 = r0[r1]
            if (r0 != 0) goto L8
            bi.x r0 = p042bi.x.f36258a
        L8:
            return r0
    }

    @Override // p088dk.e
    public p088dk.e g(int r1) {
            r0 = this;
            java.lang.Object r0 = r0.f58306j
            java.lang.Object r0 = r0.getValue()
            bk.c[] r0 = (p044bk.c[]) r0
            r0 = r0[r1]
            dk.e r0 = r0.getDescriptor()
            return r0
    }

    @Override // p088dk.e
    public final java.util.List<java.lang.annotation.Annotation> getAnnotations() {
            r0 = this;
            java.util.ArrayList r0 = r0.f58303g
            if (r0 != 0) goto L6
            bi.x r0 = p042bi.x.f36258a
        L6:
            return r0
    }

    @Override // p088dk.e
    public p088dk.i getKind() {
            r0 = this;
            dk.j$a r0 = dk.j.a.f56976a
            return r0
    }

    @Override // p088dk.e
    public final java.lang.String h() {
            r0 = this;
            java.lang.String r0 = r0.f58297a
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    @Override // p088dk.e
    public final boolean i(int r1) {
            r0 = this;
            boolean[] r0 = r0.f58304h
            boolean r0 = r0[r1]
            return r0
    }

    public final void j(java.lang.String r5, boolean r6) {
            r4 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r4.f58300d
            int r0 = r0 + 1
            r4.f58300d = r0
            java.lang.String[] r1 = r4.f58301e
            r1[r0] = r5
            boolean[] r5 = r4.f58304h
            r5[r0] = r6
            java.util.List<java.lang.annotation.Annotation>[] r5 = r4.f58302f
            r6 = 0
            r5[r0] = r6
            int r5 = r4.f58299c
            int r5 = r5 + (-1)
            if (r0 != r5) goto L35
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            int r6 = r1.length
            r0 = 0
        L25:
            if (r0 >= r6) goto L33
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r3 = r1[r0]
            r5.put(r3, r2)
            int r0 = r0 + 1
            goto L25
        L33:
            r4.f58305i = r5
        L35:
            return
    }

    public final void k(java.lang.annotation.Annotation r4) {
            r3 = this;
            java.lang.String r0 = "annotation"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r3.f58300d
            java.util.List<java.lang.annotation.Annotation>[] r1 = r3.f58302f
            r0 = r1[r0]
            if (r0 != 0) goto L17
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 1
            r0.<init>(r2)
            int r3 = r3.f58300d
            r1[r3] = r0
        L17:
            r0.add(r4)
            return
    }

    public final void l(java.lang.annotation.Annotation r3) {
            r2 = this;
            java.lang.String r0 = "a"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.ArrayList r0 = r2.f58303g
            if (r0 != 0) goto L11
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 1
            r0.<init>(r1)
            r2.f58303g = r0
        L11:
            java.util.ArrayList r2 = r2.f58303g
            kotlin.jvm.internal.l.d(r2)
            r2.add(r3)
            return
    }

    public java.lang.String toString() {
            r8 = this;
            r0 = 0
            int r1 = r8.f58299c
            ui.f r2 = p425ui.j.n(r0, r1)
            java.lang.String r0 = r8.f58297a
            java.lang.String r1 = "("
            java.lang.String r4 = r0.concat(r1)
            Ac.a r6 = new Ac.a
            r0 = 7
            r6.<init>(r8, r0)
            java.lang.String r3 = ", "
            java.lang.String r5 = ")"
            r7 = 24
            java.lang.String r8 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            return r8
    }
}
