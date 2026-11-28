package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lh0/l;", "Lo1/Y;", "Lh0/o;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l extends p291o1.Y<p153h0.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p153h0.q f58990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p311p0.i0 f58991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p311p0.j0 f58992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p035bb.a f58993d;

    public l(p153h0.q r1, p311p0.i0 r2, p311p0.j0 r3, p035bb.a r4) {
            r0 = this;
            r0.<init>()
            r0.f58990a = r1
            r0.f58991b = r2
            r0.f58992c = r3
            r0.f58993d = r4
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r4 = this;
            h0.o r0 = new h0.o
            p0.j0 r1 = r4.f58992c
            bb.a r2 = r4.f58993d
            h0.q r3 = r4.f58990a
            p0.i0 r4 = r4.f58991b
            r0.<init>(r3, r4, r1, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            h0.o r3 = (p153h0.o) r3
            h0.q r0 = r3.f58998Q
            r1 = 0
            r0.f59005a = r1
            h0.q r0 = r2.f58990a
            r3.f58998Q = r0
            r0.f59005a = r3
            boolean r1 = r3.f14366H
            if (r1 == 0) goto L14
            h0.p r1 = p153h0.p.Attached
            goto L16
        L14:
            h0.p r1 = p153h0.p.Detached
        L16:
            r0.f59006b = r1
            p0.i0 r0 = r2.f58991b
            r3.f58999T = r0
            p0.j0 r0 = r2.f58992c
            r3.f59000U = r0
            bb.a r2 = r2.f58993d
            r3.f59001V = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L27
        L3:
            boolean r0 = r3 instanceof p153h0.l
            if (r0 != 0) goto L8
            goto L25
        L8:
            h0.l r3 = (p153h0.l) r3
            h0.q r0 = r3.f58990a
            h0.q r1 = r2.f58990a
            if (r1 == r0) goto L11
            goto L25
        L11:
            p0.i0 r0 = r2.f58991b
            p0.i0 r1 = r3.f58991b
            if (r0 == r1) goto L18
            goto L25
        L18:
            p0.j0 r0 = r2.f58992c
            p0.j0 r1 = r3.f58992c
            if (r0 == r1) goto L1f
            goto L25
        L1f:
            bb.a r2 = r2.f58993d
            bb.a r3 = r3.f58993d
            if (r2 == r3) goto L27
        L25:
            r2 = 0
            return r2
        L27:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            h0.q r0 = r3.f58990a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            r1 = 0
            p0.i0 r2 = r3.f58991b
            if (r2 == 0) goto L12
            int r2 = r2.hashCode()
            goto L13
        L12:
            r2 = r1
        L13:
            int r0 = r0 + r2
            int r0 = r0 * 31
            p0.j0 r2 = r3.f58992c
            if (r2 == 0) goto L1e
            int r1 = r2.hashCode()
        L1e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            bb.a r3 = r3.f58993d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }
}
