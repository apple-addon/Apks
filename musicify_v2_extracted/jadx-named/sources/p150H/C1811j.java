package p150H;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p108F.C1184K;
import p253M0.C3584q;
import p295O1.C4298l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.C25555V;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1811j extends AbstractC19983n implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3584q<Object> f5855a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5856b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1827r<Object> f5857c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21239r<InterfaceC1817m, Object, InterfaceC25604n, Integer, Unit> f5858d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1811j(C3584q<Object> c3584q, Object obj, C1827r<Object> c1827r, InterfaceC21239r<? super InterfaceC1817m, Object, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r) {
        super(3);
        this.f5855a = c3584q;
        this.f5856b = obj;
        this.f5857c = c1827r;
        this.f5858d = interfaceC21239r;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1775U interfaceC1775U2 = interfaceC1775U;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC25604n2.mo31809O(interfaceC1775U2) : interfaceC25604n2.mo31797C(interfaceC1775U2) ? 4 : 2;
        }
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C3584q<Object> c3584q = this.f5855a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c3584q);
            Object obj = this.f5856b;
            boolean zMo31797C = zMo31809O | interfaceC25604n2.mo31797C(obj);
            C1827r<Object> c1827r = this.f5857c;
            boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(c1827r);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C2 || objMo31795A == c26305a) {
                objMo31795A = new C1809i(c3584q, obj, c1827r);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            C25555V.m31750c(interfaceC1775U2, (InterfaceC21233l) objMo31795A, interfaceC25604n2);
            C1184K<Object, InterfaceC25516D1<C4298l>> c1184k = c1827r.f5904e;
            C19981l.m26523e(interfaceC1775U2, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
            c1184k.m2046m(obj, ((C1777V) interfaceC1775U2).f5748b);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C1819n(interfaceC1775U2);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            this.f5858d.invoke((C1819n) objMo31795A2, obj, interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
