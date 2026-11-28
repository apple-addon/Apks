package p032Ba;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p377S.InterfaceC5512A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p920w0.C24179r;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0286I implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f1008a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f1009b;

    public C0286I(ArrayList arrayList, InterfaceC25623t0 interfaceC25623t0) {
        this.f1008a = arrayList;
        this.f1009b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A AppleMaterialDropdownMenu = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(AppleMaterialDropdownMenu, "$this$AppleMaterialDropdownMenu");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            for (C0280C.d dVar : this.f1008a) {
                C1852h c1852hM3073c = C1853i.m3073c(1941159963, true, new C0284G(dVar), interfaceC25604n2);
                interfaceC25604n2.mo31810P(-1911751081);
                boolean zMo31809O = interfaceC25604n2.mo31809O(dVar);
                InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f1009b;
                boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC25623t0);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C0283F(dVar, 0, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C24179r.m30430b(c1852hM3073c, (InterfaceC21222a) objMo31795A, null, C1853i.m3073c(1304280952, true, new C0285H(dVar), interfaceC25604n2), false, null, null, interfaceC25604n2, 3078, 500);
            }
        }
        return Unit.f64582a;
    }
}
