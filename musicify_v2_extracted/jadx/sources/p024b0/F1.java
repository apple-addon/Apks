package p024b0;

import Q.k;
import Q.m;
import p506z0.InterfaceC7000t0;
import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F1 implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f34234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f34235b;

    public F1(k kVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f34234a = interfaceC7000t0;
        this.f34235b = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p506z0.Q
    public final void dispose() {
        InterfaceC7000t0 interfaceC7000t0 = this.f34234a;
        m.b bVar = (m.b) interfaceC7000t0.getValue();
        if (bVar != null) {
            m.a aVar = new m.a(bVar);
            k kVar = this.f34235b;
            if (kVar != null) {
                kVar.a(aVar);
            }
            interfaceC7000t0.setValue(null);
        }
    }
}
