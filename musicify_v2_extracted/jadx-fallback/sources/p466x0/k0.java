package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lx0/k0;", "Lo1/Y;", "Lx0/j0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k0 extends p291o1.Y<p466x0.C6741j0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p466x0.C6756z f82628a;

    public k0(p466x0.C6756z r1) {
            r0 = this;
            r0.<init>()
            r0.f82628a = r1
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r1 = this;
            x0.j0 r0 = new x0.j0
            x0.z r1 = r1.f82628a
            r0.<init>(r1)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r1) {
            r0 = this;
            x0.j0 r1 = (p466x0.C6741j0) r1
            x0.z r0 = r0.f82628a
            r1.f82619L = r0
            o1.E r0 = p291o1.C5571k.g(r1)
            r0.Q()
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L10
        L3:
            boolean r0 = r2 instanceof p466x0.k0
            if (r0 != 0) goto L8
            goto L12
        L8:
            x0.k0 r2 = (p466x0.k0) r2
            x0.z r2 = r2.f82628a
            x0.z r1 = r1.f82628a
            if (r1 != r2) goto L12
        L10:
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            x0.z r0 = r0.f82628a
            int r0 = r0.hashCode()
            return r0
    }
}
