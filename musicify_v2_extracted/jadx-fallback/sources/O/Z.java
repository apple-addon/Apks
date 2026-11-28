package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LO/Z;", "Lo1/Y;", "LO/d0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Z extends p291o1.Y<O.C1745d0> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final K.C1523a0 f13920j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.InterfaceC1747e0 f13921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.D0 f13922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Q.k f13924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final O.C1737a0.a f13926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> f13927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13928h;

    static {
            K.a0 r0 = new K.a0
            r1 = 2
            r0.<init>(r1)
            O.Z.f13920j = r0
            return
    }

    public Z(O.InterfaceC1747e0 r1, O.D0 r2, boolean r3, Q.k r4, boolean r5, O.C1737a0.a r6, p308oi.q r7, boolean r8) {
            r0 = this;
            r0.<init>()
            r0.f13921a = r1
            r0.f13922b = r2
            r0.f13923c = r3
            r0.f13924d = r4
            r0.f13925e = r5
            r0.f13926f = r6
            r0.f13927g = r7
            r0.f13928h = r8
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r5 = this;
            O.d0 r0 = new O.d0
            K.a0 r1 = O.Z.f13920j
            boolean r2 = r5.f13923c
            Q.k r3 = r5.f13924d
            O.D0 r4 = r5.f13922b
            r0.<init>(r1, r2, r3, r4)
            O.e0 r1 = r5.f13921a
            r0.f13968k0 = r1
            r0.f13969l0 = r4
            boolean r1 = r5.f13925e
            r0.f13970m0 = r1
            O.a0$a r1 = r5.f13926f
            r0.f13971n0 = r1
            oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r5.f13927g
            r0.f13972o0 = r1
            boolean r5 = r5.f13928h
            r0.f13973p0 = r5
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r7) {
            r6 = this;
            r0 = r7
            O.d0 r0 = (O.C1745d0) r0
            K.a0 r1 = O.Z.f13920j
            O.e0 r7 = r0.f13968k0
            O.e0 r2 = r6.f13921a
            boolean r7 = kotlin.jvm.internal.l.c(r7, r2)
            r3 = 1
            if (r7 != 0) goto L14
            r0.f13968k0 = r2
            r7 = r3
            goto L15
        L14:
            r7 = 0
        L15:
            O.D0 r2 = r0.f13969l0
            O.D0 r4 = r6.f13922b
            if (r2 == r4) goto L1e
            r0.f13969l0 = r4
            r7 = r3
        L1e:
            boolean r2 = r0.f13973p0
            boolean r5 = r6.f13928h
            if (r2 == r5) goto L28
            r0.f13973p0 = r5
            r5 = r3
            goto L29
        L28:
            r5 = r7
        L29:
            O.a0$a r7 = r6.f13926f
            r0.f13971n0 = r7
            oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r6.f13927g
            r0.f13972o0 = r7
            boolean r7 = r6.f13925e
            r0.f13970m0 = r7
            boolean r2 = r6.f13923c
            Q.k r3 = r6.f13924d
            r0.L2(r1, r2, r3, r4, r5)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L5a
        L3:
            if (r3 != 0) goto L6
            goto L58
        L6:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<O.Z> r1 = O.Z.class
            if (r1 == r0) goto Lf
            goto L58
        Lf:
            O.Z r3 = (O.Z) r3
            O.e0 r0 = r2.f13921a
            O.e0 r1 = r3.f13921a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1c
            goto L58
        L1c:
            O.D0 r0 = r2.f13922b
            O.D0 r1 = r3.f13922b
            if (r0 == r1) goto L23
            goto L58
        L23:
            boolean r0 = r2.f13923c
            boolean r1 = r3.f13923c
            if (r0 == r1) goto L2a
            goto L58
        L2a:
            Q.k r0 = r2.f13924d
            Q.k r1 = r3.f13924d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L35
            goto L58
        L35:
            boolean r0 = r2.f13925e
            boolean r1 = r3.f13925e
            if (r0 == r1) goto L3c
            goto L58
        L3c:
            O.a0$a r0 = r2.f13926f
            O.a0$a r1 = r3.f13926f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L47
            goto L58
        L47:
            oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r2.f13927g
            oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r3.f13927g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L52
            goto L58
        L52:
            boolean r2 = r2.f13928h
            boolean r3 = r3.f13928h
            if (r2 == r3) goto L5a
        L58:
            r2 = 0
            return r2
        L5a:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            O.e0 r0 = r3.f13921a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            O.D0 r2 = r3.f13922b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r3.f13923c
            int r0 = F9.j.b(r2, r1, r0)
            Q.k r2 = r3.f13924d
            if (r2 == 0) goto L20
            int r2 = r2.hashCode()
            goto L21
        L20:
            r2 = 0
        L21:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.f13925e
            int r0 = F9.j.b(r0, r1, r2)
            O.a0$a r2 = r3.f13926f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            oi.q<Nj.G, java.lang.Float, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r0 = r3.f13927g
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r3 = r3.f13928h
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }
}
