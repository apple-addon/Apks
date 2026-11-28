package p389Sb;

import ac.C8480g;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.t4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6148t4 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20746b;

    public /* synthetic */ C6148t4(Object obj, int i10) {
        this.f20745a = i10;
        this.f20746b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20745a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    C1852h c1852h = ((C6099m4) this.f20746b).f20577a;
                    if (c1852h != null) {
                        c1852h.invoke(interfaceC25604n, 0);
                    }
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    C8480g.m10975a(null, (String) this.f20746b, null, 0L, interfaceC25604n2, 0);
                }
                break;
        }
        return Unit.f64582a;
    }
}
