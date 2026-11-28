package p133g1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends O0.i.c implements p133g1.f {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p308oi.l<? super p133g1.b, java.lang.Boolean> f58489L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p308oi.l<? super p133g1.b, java.lang.Boolean> f58490M;

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p133g1.f
    public final boolean O0(android.view.KeyEvent r2) {
            r1 = this;
            oi.l<? super g1.b, java.lang.Boolean> r1 = r1.f58490M
            if (r1 == 0) goto L14
            g1.b r0 = new g1.b
            r0.<init>(r2)
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
        L14:
            r1 = 0
            return r1
    }

    @Override // p133g1.f
    public final boolean g1(android.view.KeyEvent r2) {
            r1 = this;
            oi.l<? super g1.b, java.lang.Boolean> r1 = r1.f58489L
            if (r1 == 0) goto L14
            g1.b r0 = new g1.b
            r0.<init>(r2)
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
        L14:
            r1 = 0
            return r1
    }
}
