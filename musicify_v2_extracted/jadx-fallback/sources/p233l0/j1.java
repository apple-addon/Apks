package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ll0/j1;", "Lo1/Y;", "Ll0/k1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j1 extends p291o1.Y<p233l0.k1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p233l0.l1 f63302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p233l0.m1 f63303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p507z1.X f63304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f63305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p024b0.T0 f63306e;

    public j1(p233l0.l1 r1, p233l0.m1 r2, p507z1.X r3, boolean r4, p024b0.T0 r5) {
            r0 = this;
            r0.<init>()
            r0.f63302a = r1
            r0.f63303b = r2
            r0.f63304c = r3
            r0.f63305d = r4
            r0.f63306e = r5
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r6 = this;
            l0.k1 r0 = new l0.k1
            l0.m1 r2 = r6.f63303b
            b0.T0 r5 = r6.f63306e
            l0.l1 r1 = r6.f63302a
            z1.X r3 = r6.f63304c
            boolean r4 = r6.f63305d
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r10) {
            r9 = this;
            l0.k1 r10 = (p233l0.k1) r10
            l0.l1 r0 = r10.f63310Q
            l0.l1 r1 = r9.f63302a
            r10.f63310Q = r1
            r1.getClass()
            boolean r5 = r9.f63305d
            r10.f63311T = r5
            r6 = r5 ^ 1
            l0.i1 r8 = r1.f63316a
            r8.getClass()
            l0.i1$c r2 = new l0.i1$c
            b0.T0 r3 = r9.f63306e
            int r3 = r3.f34372c
            r4 = 4
            if (r3 != r4) goto L22
            r3 = 1
        L20:
            r7 = r3
            goto L24
        L22:
            r3 = 0
            goto L20
        L24:
            l0.m1 r3 = r9.f63303b
            z1.X r4 = r9.f63304c
            r2.<init>(r3, r4, r5, r6, r7)
            z0.C0 r9 = r8.f63273a
            r9.setValue(r2)
            boolean r9 = kotlin.jvm.internal.l.c(r0, r1)
            if (r9 != 0) goto L3d
            Y.f r9 = r10.f63312U
            Y.d r10 = r1.f63322g
            r9.r2(r10)
        L3d:
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L3e
        L3:
            boolean r0 = r3 instanceof p233l0.j1
            if (r0 != 0) goto L8
            goto L3c
        L8:
            l0.j1 r3 = (p233l0.j1) r3
            boolean r0 = r3.f63305d
            boolean r1 = r2.f63305d
            if (r1 == r0) goto L11
            goto L3c
        L11:
            l0.l1 r0 = r2.f63302a
            l0.l1 r1 = r3.f63302a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1c
            goto L3c
        L1c:
            l0.m1 r0 = r2.f63303b
            l0.m1 r1 = r3.f63303b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L27
            goto L3c
        L27:
            z1.X r0 = r2.f63304c
            z1.X r1 = r3.f63304c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L32
            goto L3c
        L32:
            b0.T0 r2 = r2.f63306e
            b0.T0 r3 = r3.f63306e
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L3e
        L3c:
            r2 = 0
            return r2
        L3e:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f63305d
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            l0.l1 r1 = r3.f63302a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            l0.m1 r0 = r3.f63303b
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            z1.X r1 = r3.f63304c
            r2 = 961(0x3c1, float:1.347E-42)
            int r0 = J3.C.c(r0, r2, r1)
            b0.T0 r3 = r3.f63306e
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }
}
