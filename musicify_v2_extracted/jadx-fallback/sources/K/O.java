package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/O;", "Lo1/Y;", "LK/V;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class O extends p291o1.Y<K.V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K.I0 f9511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f9514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p447w1.C6557l f9515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f9516g;

    public O() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public O(Q.k r1, K.I0 r2, boolean r3, boolean r4, java.lang.String r5, p447w1.C6557l r6, p308oi.a r7) {
            r0 = this;
            r0.<init>()
            r0.f9510a = r1
            r0.f9511b = r2
            r0.f9512c = r3
            r0.f9513d = r4
            r0.f9514e = r5
            r0.f9515f = r6
            r0.f9516g = r7
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r8 = this;
            K.V r0 = new K.V
            Q.k r1 = r8.f9510a
            K.I0 r2 = r8.f9511b
            boolean r3 = r8.f9512c
            boolean r4 = r8.f9513d
            java.lang.String r5 = r8.f9514e
            w1.l r6 = r8.f9515f
            oi.a<kotlin.Unit> r7 = r8.f9516g
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r9) {
            r8 = this;
            r0 = r9
            K.V r0 = (K.V) r0
            boolean r4 = r8.f9513d
            java.lang.String r5 = r8.f9514e
            Q.k r1 = r8.f9510a
            K.I0 r2 = r8.f9511b
            boolean r3 = r8.f9512c
            w1.l r6 = r8.f9515f
            oi.a<kotlin.Unit> r7 = r8.f9516g
            r0.F2(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L53
        L3:
            if (r3 != 0) goto L6
            goto L51
        L6:
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<K.O> r1 = K.O.class
            if (r1 == r0) goto Lf
            goto L51
        Lf:
            K.O r3 = (K.O) r3
            Q.k r0 = r2.f9510a
            Q.k r1 = r3.f9510a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1c
            goto L51
        L1c:
            K.I0 r0 = r2.f9511b
            K.I0 r1 = r3.f9511b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L27
            goto L51
        L27:
            boolean r0 = r2.f9512c
            boolean r1 = r3.f9512c
            if (r0 == r1) goto L2e
            goto L51
        L2e:
            boolean r0 = r2.f9513d
            boolean r1 = r3.f9513d
            if (r0 == r1) goto L35
            goto L51
        L35:
            java.lang.String r0 = r2.f9514e
            java.lang.String r1 = r3.f9514e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L40
            goto L51
        L40:
            w1.l r0 = r2.f9515f
            w1.l r1 = r3.f9515f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L4b
            goto L51
        L4b:
            oi.a<kotlin.Unit> r2 = r2.f9516g
            oi.a<kotlin.Unit> r3 = r3.f9516g
            if (r2 == r3) goto L53
        L51:
            r2 = 0
            return r2
        L53:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            Q.k r1 = r4.f9510a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            r2 = 31
            int r1 = r1 * r2
            K.I0 r3 = r4.f9511b
            if (r3 == 0) goto L17
            int r3 = r3.hashCode()
            goto L18
        L17:
            r3 = r0
        L18:
            int r1 = r1 + r3
            int r1 = r1 * r2
            boolean r3 = r4.f9512c
            int r1 = F9.j.b(r1, r2, r3)
            boolean r3 = r4.f9513d
            int r1 = F9.j.b(r1, r2, r3)
            java.lang.String r3 = r4.f9514e
            if (r3 == 0) goto L2f
            int r3 = r3.hashCode()
            goto L30
        L2f:
            r3 = r0
        L30:
            int r1 = r1 + r3
            int r1 = r1 * r2
            w1.l r3 = r4.f9515f
            if (r3 == 0) goto L3c
            int r0 = r3.f80145a
            int r0 = java.lang.Integer.hashCode(r0)
        L3c:
            int r1 = r1 + r0
            int r1 = r1 * r2
            oi.a<kotlin.Unit> r4 = r4.f9516g
            int r4 = r4.hashCode()
            int r4 = r4 + r1
            return r4
    }
}
