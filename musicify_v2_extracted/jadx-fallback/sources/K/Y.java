package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/Y;", "Lo1/Y;", "LK/Z;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class Y extends p291o1.Y<K.Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K.I0 f9560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f9563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f9564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9565g;

    public Y() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public Y(Q.k r1, K.I0 r2, boolean r3, boolean r4, p308oi.a r5, p308oi.a r6) {
            r0 = this;
            r0.<init>()
            r0.f9559a = r1
            r0.f9560b = r2
            r0.f9561c = r3
            r0.f9562d = r4
            r0.f9563e = r5
            r0.f9564f = r6
            r1 = 1
            r0.f9565g = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r8 = this;
            K.Z r0 = new K.Z
            K.I0 r5 = r8.f9560b
            boolean r6 = r8.f9561c
            oi.a<kotlin.Unit> r1 = r8.f9563e
            oi.a<kotlin.Unit> r2 = r8.f9564f
            boolean r3 = r8.f9565g
            Q.k r4 = r8.f9559a
            boolean r7 = r8.f9562d
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r9) {
            r8 = this;
            r0 = r9
            K.Z r0 = (K.Z) r0
            boolean r9 = r8.f9565g
            r0.f9567p0 = r9
            oi.a<kotlin.Unit> r9 = r0.f9566o0
            r1 = 1
            r2 = 0
            if (r9 != 0) goto Lf
            r9 = r1
            goto L10
        Lf:
            r9 = r2
        L10:
            oi.a<kotlin.Unit> r3 = r8.f9564f
            if (r3 != 0) goto L16
            r4 = r1
            goto L17
        L16:
            r4 = r2
        L17:
            if (r9 == r4) goto L24
            r0.x2()
            o1.E r9 = p291o1.C5571k.g(r0)
            r9.Q()
            r2 = r1
        L24:
            r0.f9566o0 = r3
            boolean r9 = r0.f9588X
            boolean r4 = r8.f9562d
            if (r9 == r4) goto L2e
            r9 = r1
            goto L2f
        L2e:
            r9 = r2
        L2f:
            boolean r3 = r8.f9561c
            r5 = 0
            Q.k r1 = r8.f9559a
            K.I0 r2 = r8.f9560b
            r6 = 0
            oi.a<kotlin.Unit> r7 = r8.f9563e
            r0.F2(r1, r2, r3, r4, r5, r6, r7)
            if (r9 == 0) goto L47
            i1.O r8 = r0.f9592b0
            if (r8 == 0) goto L47
            r8.M0()
            kotlin.Unit r8 = kotlin.Unit.f62964a
        L47:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L4b
        L3:
            if (r3 != 0) goto L6
            goto L49
        L6:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<K.Y> r1 = K.Y.class
            if (r1 == r0) goto Lf
            goto L49
        Lf:
            K.Y r3 = (K.Y) r3
            Q.k r0 = r2.f9559a
            Q.k r1 = r3.f9559a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1c
            goto L49
        L1c:
            K.I0 r0 = r2.f9560b
            K.I0 r1 = r3.f9560b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L27
            goto L49
        L27:
            boolean r0 = r2.f9561c
            boolean r1 = r3.f9561c
            if (r0 == r1) goto L2e
            goto L49
        L2e:
            boolean r0 = r2.f9562d
            boolean r1 = r3.f9562d
            if (r0 == r1) goto L35
            goto L49
        L35:
            oi.a<kotlin.Unit> r0 = r2.f9563e
            oi.a<kotlin.Unit> r1 = r3.f9563e
            if (r0 == r1) goto L3c
            goto L49
        L3c:
            oi.a<kotlin.Unit> r0 = r2.f9564f
            oi.a<kotlin.Unit> r1 = r3.f9564f
            if (r0 == r1) goto L43
            goto L49
        L43:
            boolean r2 = r2.f9565g
            boolean r3 = r3.f9565g
            if (r2 == r3) goto L4b
        L49:
            r2 = 0
            return r2
        L4b:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            Q.k r1 = r4.f9559a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            r2 = 31
            int r1 = r1 * r2
            K.I0 r3 = r4.f9560b
            if (r3 == 0) goto L17
            int r3 = r3.hashCode()
            goto L18
        L17:
            r3 = r0
        L18:
            int r1 = r1 + r3
            int r1 = r1 * r2
            boolean r3 = r4.f9561c
            int r1 = F9.j.b(r1, r2, r3)
            boolean r2 = r4.f9562d
            r3 = 29791(0x745f, float:4.1746E-41)
            int r1 = F9.j.b(r1, r3, r2)
            oi.a<kotlin.Unit> r2 = r4.f9563e
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            int r2 = r2 * 961
            oi.a<kotlin.Unit> r1 = r4.f9564f
            if (r1 == 0) goto L39
            int r0 = r1.hashCode()
        L39:
            int r2 = r2 + r0
            int r2 = r2 * 961
            boolean r4 = r4.f9565g
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r2
            return r4
    }
}
