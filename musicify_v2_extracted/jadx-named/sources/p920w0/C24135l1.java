package p920w0;

import java.util.List;
import kotlin.Unit;
import p170I.C2050E0;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24266g;
import p921w1.C24281v;
import p941x0.AbstractC24786M;
import p941x0.C24789P;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24135l1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC23914H0 f81147a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24789P f81148b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC24786M f81149c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List<C24266g> f81150d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C23900F0 f81151e;

    public C24135l1(InterfaceC23914H0 interfaceC23914H0, C24789P c24789p, AbstractC24786M abstractC24786M, List<C24266g> list, C23900F0 c23900f0) {
        this.f81147a = interfaceC23914H0;
        this.f81148b = c24789p;
        this.f81149c = abstractC24786M;
        this.f81150d = list;
        this.f81151e = c23900f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            String strMo30284a = this.f81147a.mo30284a(Long.valueOf(this.f81148b.f84401e), this.f81149c.f84391a);
            if (strMo30284a == null) {
                strMo30284a = "-";
            }
            InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(InterfaceC4280i.a.f14547a, C24103h1.f80975a);
            List<C24266g> list = this.f81150d;
            boolean zMo31797C = interfaceC25604n2.mo31797C(list);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C2050E0(list, 10);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            C23995S5.m30325b(strMo30284a, C24281v.m30493b(interfaceC4280iM8147e, false, (InterfaceC21233l) objMo31795A), this.f81151e.f79909e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 262136);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
