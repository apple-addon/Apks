package p920w0;

import kotlin.Unit;
import p212K.C2996b0;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24087f1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24167p1 f80924a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23900F0 f80925b;

    public C24087f1(C24167p1 c24167p1, C23900F0 c23900f0) {
        this.f80924a = c24167p1;
        this.f80925b = c23900f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(InterfaceC4280i.a.f14547a, C24004U0.f80416c);
            C24167p1 c24167p1 = this.f80924a;
            int iM30414a = c24167p1.m30414a();
            boolean zMo31809O = interfaceC25604n2.mo31809O(c24167p1);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2996b0(c24167p1, 11);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            C24004U0.m30341d(interfaceC4280iM8147e, iM30414a, (InterfaceC21233l) objMo31795A, this.f80925b, interfaceC25604n2, 6);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
