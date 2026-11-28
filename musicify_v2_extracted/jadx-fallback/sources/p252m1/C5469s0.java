package p252m1;

/* JADX INFO: renamed from: m1.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lm1/s0;", "Lo1/Y;", "Lm1/t0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C5469s0 extends p291o1.Y<p252m1.C5471t0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<O1.l, kotlin.Unit> f65001a;

    public C5469s0(p308oi.l<? super O1.l, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f65001a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            m1.t0 r0 = new m1.t0
            oi.l<O1.l, kotlin.Unit> r1 = r1.f65001a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r7) {
            r6 = this;
            m1.t0 r7 = (p252m1.C5471t0) r7
            oi.l<O1.l, kotlin.Unit> r6 = r6.f65001a
            r7.f65009L = r6
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            long r0 = (long) r6
            r6 = 32
            long r2 = r0 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            r7.f65011Q = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p252m1.C5469s0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m1.s0 r4 = (p252m1.C5469s0) r4
            oi.l<O1.l, kotlin.Unit> r4 = r4.f65001a
            oi.l<O1.l, kotlin.Unit> r3 = r3.f65001a
            if (r3 != r4) goto L13
            return r0
        L13:
            return r2
    }

    public final int hashCode() {
            r0 = this;
            oi.l<O1.l, kotlin.Unit> r0 = r0.f65001a
            int r0 = r0.hashCode()
            return r0
    }
}
