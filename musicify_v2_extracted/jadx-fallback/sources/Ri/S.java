package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S extends Dj.a.b<Ei.InterfaceC1072e, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ri.C2035n f18359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Set<java.lang.Object> f18360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p288nj.l, java.util.Collection<java.lang.Object>> f18361c;

    public S(Ri.C2035n r1, java.util.Set r2, p308oi.l r3) {
            r0 = this;
            r0.<init>()
            r0.f18359a = r1
            r0.f18360b = r2
            r0.f18361c = r3
            return
    }

    @Override // Dj.a.d
    public final /* bridge */ /* synthetic */ java.lang.Object a() {
            r0 = this;
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // Dj.a.d
    public final boolean c(java.lang.Object r2) {
            r1 = this;
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            java.lang.String r0 = "current"
            kotlin.jvm.internal.l.g(r2, r0)
            Ri.n r0 = r1.f18359a
            if (r2 != r0) goto Lc
            goto L28
        Lc:
            nj.l r2 = r2.j0()
            java.lang.String r0 = "getStaticScope(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            boolean r0 = r2 instanceof Ri.U
            if (r0 == 0) goto L28
            oi.l<nj.l, java.util.Collection<java.lang.Object>> r0 = r1.f18361c
            java.lang.Object r2 = r0.invoke(r2)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Set<java.lang.Object> r1 = r1.f18360b
            r1.addAll(r2)
            r1 = 0
            return r1
        L28:
            r1 = 1
            return r1
    }
}
