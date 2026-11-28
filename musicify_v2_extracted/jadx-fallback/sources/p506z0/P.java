package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P implements p506z0.InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<p506z0.S, p506z0.Q> f85907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p506z0.Q f85908b;

    public P(p308oi.l<? super p506z0.S, ? extends p506z0.Q> r1) {
            r0 = this;
            r0.<init>()
            r0.f85907a = r1
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
            r2 = this;
            z0.S r0 = p506z0.V.f85954a
            oi.l<z0.S, z0.Q> r1 = r2.f85907a
            java.lang.Object r0 = r1.invoke(r0)
            z0.Q r0 = (p506z0.Q) r0
            r2.f85908b = r0
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
            r0 = this;
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
            r1 = this;
            z0.Q r0 = r1.f85908b
            if (r0 == 0) goto L7
            r0.dispose()
        L7:
            r0 = 0
            r1.f85908b = r0
            return
    }
}
