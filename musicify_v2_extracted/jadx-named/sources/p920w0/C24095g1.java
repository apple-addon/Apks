package p920w0;

import kotlin.Unit;
import p170I.C2150t0;
import p398T0.C6219A;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p822q0.C21784b0;
import p941x0.AbstractC24786M;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24095g1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24167p1 f80952a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC24786M f80953b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC23914H0 f80954c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23900F0 f80955d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6219A f80956e;

    public C24095g1(C24167p1 c24167p1, AbstractC24786M abstractC24786M, InterfaceC23914H0 interfaceC23914H0, C23900F0 c23900f0, C6219A c6219a) {
        this.f80952a = c24167p1;
        this.f80953b = abstractC24786M;
        this.f80954c = interfaceC23914H0;
        this.f80955d = c23900f0;
        this.f80956e = c6219a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C24167p1 c24167p1 = this.f80952a;
            Long lM30417d = c24167p1.m30417d();
            Long lM30416c = c24167p1.m30416c();
            long jM30415b = c24167p1.m30415b();
            int iM30414a = c24167p1.m30414a();
            boolean zMo31809O = interfaceC25604n2.mo31809O(c24167p1);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C21784b0(c24167p1, 2);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(c24167p1);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C2150t0(c24167p1, 9);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            C24103h1.m30373c(lM30417d, lM30416c, jM30415b, iM30414a, interfaceC21237p, (InterfaceC21233l) objMo31795A2, this.f80953b, c24167p1.f81392a, this.f80954c, (InterfaceC24042Z3) c24167p1.f81395d.getValue(), this.f80955d, this.f80956e, interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
