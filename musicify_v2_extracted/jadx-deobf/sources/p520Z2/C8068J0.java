package p520Z2;

import p480X2.InterfaceC7616s;
import p651g3.C18640E;
import p651g3.C18658r;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8068J0 implements InterfaceC21237p {
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        C8090V c8090v = (C8090V) obj;
        InterfaceC7616s.b bVar = (InterfaceC7616s.b) obj2;
        if ((bVar instanceof C18640E) || (bVar instanceof C18658r) || (bVar instanceof C8065I) || (bVar instanceof C8121h)) {
            return new C8090V(c8090v.f28079a.mo10110d(bVar), c8090v.f28080b);
        }
        return new C8090V(c8090v.f28079a, c8090v.f28080b.mo10110d(bVar));
    }
}
