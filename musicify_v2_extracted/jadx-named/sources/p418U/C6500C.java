package p418U;

import bi.C10055G;
import kotlin.Pair;
import kotlin.Unit;
import p151H0.C1852h;
import p293O.EnumC4150D0;
import p295O1.C4287a;
import p295O1.C4292f;
import p424U5.C6623G;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21238q;
import p920w0.C23890D4;
import p920w0.C23953M4;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: U.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6500C implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21854a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f21855b;

    public /* synthetic */ C6500C(Object obj, int i10) {
        this.f21854a = i10;
        this.f21855b = obj;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iMo6324x0;
        switch (this.f21854a) {
            case 0:
                InterfaceC6518d interfaceC6518d = (InterfaceC6518d) obj;
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC25604n.mo31809O(interfaceC6518d) ? 4 : 2;
                }
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ((C1852h) this.f21855b).invoke(interfaceC6518d, 0, interfaceC25604n, Integer.valueOf((iIntValue & 14) | 48));
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                InterfaceC20514d0 interfaceC20514d0 = (InterfaceC20514d0) obj;
                AbstractC20556y0 abstractC20556y0Mo27057z = ((InterfaceC20506Z) obj2).mo27057z(((C4287a) obj3).f14574a);
                if (C4292f.m6472e(Float.NaN, Float.NaN)) {
                    iMo6324x0 = ((C23953M4) this.f21855b).f80173m == EnumC4150D0.Vertical ? abstractC20556y0Mo27057z.f66670a / 2 : abstractC20556y0Mo27057z.f66671b / 2;
                } else {
                    iMo6324x0 = interfaceC20514d0.mo6324x0(Float.NaN);
                }
                return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10055G.m14318o(new Pair(C23890D4.f79829f, Integer.valueOf(iMo6324x0))), new C6623G(abstractC20556y0Mo27057z, 12));
        }
    }
}
