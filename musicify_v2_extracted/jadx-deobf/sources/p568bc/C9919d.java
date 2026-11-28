package p568bc;

import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p803oi.InterfaceC21237p;
import p920w0.C24040Z1;
import p920w0.C24158o0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: bc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C9919d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24158o0 f36222a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f36223b;

    public C9919d(C24158o0 c24158o0, C1852h c1852h) {
        this.f36222a = c24158o0;
        this.f36223b = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C24040Z1.m30360b(this.f36222a, null, null, C1853i.m3073c(-435702183, true, new C9918c(this.f36223b), interfaceC25604n2), interfaceC25604n2, 3072);
        }
        return Unit.f64582a;
    }
}
