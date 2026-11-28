package p377S;

import bi.C10086y;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4288b;
import p295O1.C4292f;
import p397T.C6218a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.InterfaceC20950B;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5563V0 extends InterfaceC4280i.c implements InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public InterfaceC5555R0 f18923L;

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        float fMo8155c = this.f18923L.mo8155c(interfaceC20514d0.getLayoutDirection());
        float fMo8156d = this.f18923L.mo8156d();
        float fMo8154b = this.f18923L.mo8154b(interfaceC20514d0.getLayoutDirection());
        float fMo8153a = this.f18923L.mo8153a();
        float f10 = 0;
        if (!((C4292f.m6471a(fMo8153a, f10) >= 0) & (C4292f.m6471a(fMo8155c, f10) >= 0) & (C4292f.m6471a(fMo8156d, f10) >= 0) & (C4292f.m6471a(fMo8154b, f10) >= 0))) {
            C6218a.m8500a("Padding must be non-negative");
        }
        final int iMo6324x0 = interfaceC20514d0.mo6324x0(fMo8155c);
        int iMo6324x1 = interfaceC20514d0.mo6324x0(fMo8154b) + iMo6324x0;
        final int iMo6324x2 = interfaceC20514d0.mo6324x0(fMo8156d);
        int iMo6324x3 = interfaceC20514d0.mo6324x0(fMo8153a) + iMo6324x2;
        final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6467i(-iMo6324x1, -iMo6324x3, j10));
        return interfaceC20514d0.mo9770G0(C4288b.m6465g(abstractC20556y0Mo27057z.f66670a + iMo6324x1, j10), C4288b.m6464f(abstractC20556y0Mo27057z.f66671b + iMo6324x3, j10), C10086y.f36820a, new InterfaceC21233l() { // from class: S.U0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                ((AbstractC20556y0.a) obj).m27094h(abstractC20556y0Mo27057z, iMo6324x0, iMo6324x2, 0.0f);
                return Unit.f64582a;
            }
        });
    }
}
