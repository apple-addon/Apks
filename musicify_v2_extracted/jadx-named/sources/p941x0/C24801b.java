package p941x0;

import bi.C10086y;
import kotlin.Unit;
import p295O1.C4287a;
import p295O1.C4288b;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: x0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C24801b implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC20514d0 interfaceC20514d0 = (InterfaceC20514d0) obj;
        final int iMo6324x0 = interfaceC20514d0.mo6324x0(C24807e.f84444b);
        long j10 = ((C4287a) obj3).f14574a;
        int i10 = iMo6324x0 * 2;
        final AbstractC20556y0 abstractC20556y0Mo27057z = ((InterfaceC20506Z) obj2).mo27057z(C4288b.m6467i(0, i10, j10));
        int i11 = abstractC20556y0Mo27057z.f66671b - i10;
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, i11, C10086y.f36820a, new InterfaceC21233l() { // from class: x0.c
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj4) {
                ((AbstractC20556y0.a) obj4).m27094h(abstractC20556y0Mo27057z, 0, -iMo6324x0, 0.0f);
                return Unit.f64582a;
            }
        });
    }
}
