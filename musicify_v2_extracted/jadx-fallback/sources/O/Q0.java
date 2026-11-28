package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LO/Q0;", "Lo1/Y;", "LO/a1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class Q0 extends p291o1.Y<O.C1738a1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.e1 f13841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.D0 f13842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q.k f13845e;

    public Q0(O.e1 r1, O.D0 r2, boolean r3, boolean r4, Q.k r5) {
            r0 = this;
            r0.<init>()
            r0.f13841a = r1
            r0.f13842b = r2
            r0.f13843c = r3
            r0.f13844d = r4
            r0.f13845e = r5
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r9 = this;
            O.a1 r0 = new O.a1
            Q.k r5 = r9.f13845e
            r6 = 0
            O.e1 r4 = r9.f13841a
            r1 = 0
            r2 = 0
            O.D0 r3 = r9.f13842b
            boolean r7 = r9.f13843c
            boolean r8 = r9.f13844d
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r10) {
            r9 = this;
            r0 = r10
            O.a1 r0 = (O.C1738a1) r0
            Q.k r5 = r9.f13845e
            r6 = 0
            O.e1 r4 = r9.f13841a
            O.D0 r3 = r9.f13842b
            r1 = 0
            boolean r7 = r9.f13843c
            boolean r8 = r9.f13844d
            r2 = 0
            r0.M2(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L36
        L3:
            boolean r0 = r3 instanceof O.Q0
            if (r0 != 0) goto L8
            goto L34
        L8:
            O.Q0 r3 = (O.Q0) r3
            O.e1 r0 = r3.f13841a
            O.e1 r1 = r2.f13841a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L34
        L15:
            O.D0 r0 = r2.f13842b
            O.D0 r1 = r3.f13842b
            if (r0 == r1) goto L1c
            goto L34
        L1c:
            boolean r0 = r2.f13843c
            boolean r1 = r3.f13843c
            if (r0 == r1) goto L23
            goto L34
        L23:
            boolean r0 = r2.f13844d
            boolean r1 = r3.f13844d
            if (r0 == r1) goto L2a
            goto L34
        L2a:
            Q.k r2 = r2.f13845e
            Q.k r3 = r3.f13845e
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L36
        L34:
            r2 = 0
            return r2
        L36:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            O.e1 r0 = r4.f13841a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            O.D0 r2 = r4.f13842b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            r0 = 961(0x3c1, float:1.347E-42)
            int r2 = r2 * r0
            boolean r3 = r4.f13843c
            int r2 = F9.j.b(r2, r1, r3)
            boolean r3 = r4.f13844d
            int r0 = F9.j.b(r2, r0, r3)
            Q.k r4 = r4.f13845e
            if (r4 == 0) goto L28
            int r4 = r4.hashCode()
            goto L29
        L28:
            r4 = 0
        L29:
            int r0 = r0 + r4
            int r0 = r0 * r1
            return r0
    }
}
