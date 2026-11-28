package p443vg;

/* JADX INFO: renamed from: vg.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6360o implements Ve.j<Dg.d, java.lang.Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p443vg.CallableC6361p f77826a;

    public C6360o(p443vg.CallableC6361p r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f77826a = r1
            return
    }

    @Override // Ve.j
    public final Ve.k<java.lang.Void> a(Dg.d r3) throws java.lang.Exception {
            r2 = this;
            Dg.d r3 = (Dg.d) r3
            r0 = 0
            if (r3 != 0) goto La
            Ve.F r2 = Ve.n.e(r0)
            return r2
        La:
            vg.p r2 = r2.f77826a
            vg.u r2 = r2.f77831e
            Ve.F r3 = p443vg.u.a(r2)
            vg.S r1 = r2.f77849m
            wg.i r2 = r2.f77842e
            wg.b r2 = r2.f82338a
            Ve.F r2 = r1.f(r0, r2)
            r0 = 2
            Ve.k[] r0 = new Ve.k[r0]
            r1 = 0
            r0[r1] = r3
            r3 = 1
            r0[r3] = r2
            java.util.List r2 = java.util.Arrays.asList(r0)
            java.util.List r2 = (java.util.List) r2
            Ve.F r2 = Ve.n.f(r2)
            return r2
    }
}
