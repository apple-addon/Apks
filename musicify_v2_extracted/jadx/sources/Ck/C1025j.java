package Ck;

import Nj.C1699g;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1025j implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f2357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f2358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f2359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Nj.G f2360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q.k f2361e;

    public C1025j(Nj.G g10, Q.k kVar, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f2357a = aVar;
        this.f2358b = interfaceC7000t0;
        this.f2359c = interfaceC7000t1;
        this.f2360d = g10;
        this.f2361e = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.Q
    public final void dispose() {
        InterfaceC7000t0 interfaceC7000t0 = this.f2358b;
        if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
            Q.b bVar = (Q.b) this.f2359c.getValue();
            if (bVar != null) {
                C1699g.c(this.f2360d, null, null, new C1020e(this.f2361e, bVar, null), 3);
            }
            if (((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                this.f2357a.invoke();
            }
            interfaceC7000t0.setValue(Boolean.FALSE);
        }
    }
}
