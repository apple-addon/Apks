package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/q0;", "Lo1/Y;", "LW/r0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q0 extends p291o1.Y<W.r0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.m f24563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W.o0 f24564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.D0 f24565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24566d;

    public q0(p445vi.m r1, W.o0 r2, O.D0 r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f24563a = r1
            r0.f24564b = r2
            r0.f24565c = r3
            r0.f24566d = r4
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r4 = this;
            W.r0 r0 = new W.r0
            vi.m r1 = r4.f24563a
            boolean r2 = r4.f24566d
            W.o0 r3 = r4.f24564b
            O.D0 r4 = r4.f24565c
            r0.<init>(r1, r3, r4, r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r3) {
            r2 = this;
            W.r0 r3 = (W.r0) r3
            vi.m r0 = r2.f24563a
            r3.f24568L = r0
            W.o0 r0 = r2.f24564b
            r3.f24569M = r0
            O.D0 r0 = r3.f24570Q
            O.D0 r1 = r2.f24565c
            if (r0 == r1) goto L19
            r3.f24570Q = r1
            o1.E r0 = p291o1.C5571k.g(r3)
            r0.Q()
        L19:
            boolean r0 = r3.f24571T
            boolean r2 = r2.f24566d
            if (r0 != r2) goto L20
            return
        L20:
            r3.f24571T = r2
            r3.r2()
            o1.E r2 = p291o1.C5571k.g(r3)
            r2.Q()
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof W.q0
            if (r1 != 0) goto L9
            goto L2a
        L9:
            W.q0 r4 = (W.q0) r4
            vi.m r1 = r4.f24563a
            vi.m r2 = r3.f24563a
            if (r2 == r1) goto L12
            goto L2a
        L12:
            W.o0 r1 = r3.f24564b
            W.o0 r2 = r4.f24564b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L1d
            goto L2a
        L1d:
            O.D0 r1 = r3.f24565c
            O.D0 r2 = r4.f24565c
            if (r1 == r2) goto L24
            goto L2a
        L24:
            boolean r3 = r3.f24566d
            boolean r4 = r4.f24566d
            if (r3 == r4) goto L2c
        L2a:
            r3 = 0
            return r3
        L2c:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            vi.m r0 = r3.f24563a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            W.o0 r2 = r3.f24564b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            O.D0 r0 = r3.f24565c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r3 = r3.f24566d
            int r3 = F9.j.b(r0, r1, r3)
            r0 = 0
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r3
            return r0
    }
}
