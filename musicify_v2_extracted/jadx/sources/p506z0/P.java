package p506z0;

import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P implements InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<S, Q> f85907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Q f85908b;

    /* JADX WARN: Multi-variable type inference failed */
    public P(l<? super S, ? extends Q> lVar) {
        this.f85907a = lVar;
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
        this.f85908b = this.f85907a.invoke(V.f85954a);
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
        Q q2 = this.f85908b;
        if (q2 != null) {
            q2.dispose();
        }
        this.f85908b = null;
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
    }
}
