package p377S;

import bi.C10086y;
import kotlin.Unit;
import p295O1.C4288b;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.C21008k;
import p786o1.InterfaceC20950B;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5606l0 extends AbstractC5594h0 implements InterfaceC20950B {

    /* JADX INFO: renamed from: Q */
    public InterfaceC5631t1 f19044Q;

    public C5606l0(InterfaceC5631t1 interfaceC5631t1) {
        this.f19044Q = interfaceC5631t1;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        final int iMo8134c = this.f19019M.mo8134c(interfaceC20514d0, interfaceC20514d0.getLayoutDirection()) - this.f19018L.mo8134c(interfaceC20514d0, interfaceC20514d0.getLayoutDirection());
        final int iMo8135d = this.f19019M.mo8135d(interfaceC20514d0) - this.f19018L.mo8135d(interfaceC20514d0);
        int iMo8133b = (this.f19019M.mo8133b(interfaceC20514d0, interfaceC20514d0.getLayoutDirection()) - this.f19018L.mo8133b(interfaceC20514d0, interfaceC20514d0.getLayoutDirection())) + iMo8134c;
        int iMo8132a = (this.f19019M.mo8132a(interfaceC20514d0) - this.f19018L.mo8132a(interfaceC20514d0)) + iMo8135d;
        final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4288b.m6467i(-iMo8133b, -iMo8132a, j10));
        return interfaceC20514d0.mo9770G0(C4288b.m6465g(abstractC20556y0Mo27057z.f66670a + iMo8133b, j10), C4288b.m6464f(abstractC20556y0Mo27057z.f66671b + iMo8132a, j10), C10086y.f36820a, new InterfaceC21233l() { // from class: S.k0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                ((AbstractC20556y0.a) obj).m27094h(abstractC20556y0Mo27057z, iMo8134c, iMo8135d, 0.0f);
                return Unit.f64582a;
            }
        });
    }

    @Override // p377S.AbstractC5594h0
    /* JADX INFO: renamed from: r2 */
    public final InterfaceC5631t1 mo8126r2(InterfaceC5631t1 interfaceC5631t1) {
        return new C5604k1(interfaceC5631t1, this.f19044Q);
    }

    @Override // p377S.AbstractC5594h0
    /* JADX INFO: renamed from: s2 */
    public final void mo8219s2() {
        super.mo8219s2();
        C21008k.m27770g(this).m27571P();
    }
}
