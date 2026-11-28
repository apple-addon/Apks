package p941x0;

import bi.C10086y;
import p066D0.C0737g;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4292f;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: x0.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C24828o0 implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a f84502a;

    public /* synthetic */ C24828o0(InterfaceC21222a interfaceC21222a) {
        this.f84502a = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC20514d0 interfaceC20514d0 = (InterfaceC20514d0) obj;
        InterfaceC20506Z interfaceC20506Z = (InterfaceC20506Z) obj2;
        C4287a c4287a = (C4287a) obj3;
        float f10 = ((C4292f) this.f84502a.invoke()).f14580a;
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4287a.m6446a(c4287a.f14574a, 0, 0, C4288b.m6464f(!C4292f.m6472e(f10, Float.NaN) ? interfaceC20514d0.mo6324x0(f10) : 0, c4287a.f14574a), 0, 11));
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C0737g(abstractC20556y0Mo27057z, 10));
    }
}
