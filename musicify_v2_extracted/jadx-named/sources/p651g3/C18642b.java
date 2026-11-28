package p651g3;

import bi.C10076o;
import kotlin.Unit;
import p234L0.C3428u;
import p234L0.InterfaceC3430w;
import p480X2.InterfaceC7616s;
import p803oi.InterfaceC21237p;
import p985z1.AbstractC25684o;
import p985z1.C25650H;

/* JADX INFO: renamed from: g3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18642b implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60111a;

    public /* synthetic */ C18642b(int i10) {
        this.f60111a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f60111a) {
            case 0:
                ((C18654n) obj).f60127d = (InterfaceC7616s) obj2;
                return Unit.f64582a;
            default:
                AbstractC25684o.b bVar = (AbstractC25684o.b) obj2;
                String str = bVar.f88305a;
                C3428u c3428u = C25650H.f88171j;
                return C10076o.m14386p(str, C25650H.m31963a(bVar.f88306b, c3428u, (InterfaceC3430w) obj));
        }
    }
}
