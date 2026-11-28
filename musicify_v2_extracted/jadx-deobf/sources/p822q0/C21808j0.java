package p822q0;

import bi.C10086y;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4294h;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.C21004i;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;

/* JADX INFO: renamed from: q0.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21808j0 extends InterfaceC4280i.c implements InterfaceC21002h, InterfaceC20950B {
    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        boolean z10 = this.f14548H && ((Boolean) C21004i.m27763a(this, C21790d0.f70823a)).booleanValue();
        long j11 = C21790d0.f70824b;
        final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        final int iMax = z10 ? Math.max(abstractC20556y0Mo27057z.f66670a, interfaceC20514d0.mo6324x0(C4294h.m6477c(j11))) : abstractC20556y0Mo27057z.f66670a;
        final int iMax2 = z10 ? Math.max(abstractC20556y0Mo27057z.f66671b, interfaceC20514d0.mo6324x0(C4294h.m6476b(j11))) : abstractC20556y0Mo27057z.f66671b;
        return interfaceC20514d0.mo9770G0(iMax, iMax2, C10086y.f36820a, new InterfaceC21233l() { // from class: q0.i0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
                ((AbstractC20556y0.a) obj).m27094h(abstractC20556y0, C22829a.m29134b((iMax - abstractC20556y0.f66670a) / 2.0f), C22829a.m29134b((iMax2 - abstractC20556y0.f66671b) / 2.0f), 0.0f);
                return Unit.f64582a;
            }
        });
    }
}
