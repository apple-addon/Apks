package O2;

import K2.InterfaceC1581i;
import Qj.InterfaceC1832g;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC1581i<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1581i<e> f14420a;

    public c(InterfaceC1581i<e> interfaceC1581i) {
        this.f14420a = interfaceC1581i;
    }

    @Override // K2.InterfaceC1581i
    public final Object a(p pVar, p150gi.c cVar) {
        return this.f14420a.a(new b(pVar, null), cVar);
    }

    @Override // K2.InterfaceC1581i
    public final InterfaceC1832g<e> getData() {
        return this.f14420a.getData();
    }
}
