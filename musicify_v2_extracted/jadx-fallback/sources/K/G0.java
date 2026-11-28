package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/G0;", "Lo1/Y;", "LK/H0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class G0 extends p291o1.Y<K.H0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K.I0 f9451b;

    public G0(Q.k r1, K.I0 r2) {
            r0 = this;
            r0.<init>()
            r0.f9450a = r1
            r0.f9451b = r2
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            K.H0 r0 = new K.H0
            K.I0 r1 = r2.f9451b
            Q.k r2 = r2.f9450a
            o1.j r2 = r1.a(r2)
            r0.<init>()
            r0.f9455Q = r2
            r0.r2(r2)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r2) {
            r1 = this;
            K.H0 r2 = (K.H0) r2
            K.I0 r0 = r1.f9451b
            Q.k r1 = r1.f9450a
            o1.j r1 = r0.a(r1)
            o1.j r0 = r2.f9455Q
            r2.s2(r0)
            r2.f9455Q = r1
            r2.r2(r1)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof K.G0
            if (r0 != 0) goto L8
            goto L1f
        L8:
            K.G0 r3 = (K.G0) r3
            Q.k r0 = r3.f9450a
            Q.k r1 = r2.f9450a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            K.I0 r2 = r2.f9451b
            K.I0 r3 = r3.f9451b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            Q.k r0 = r1.f9450a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            K.I0 r1 = r1.f9451b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }
}
