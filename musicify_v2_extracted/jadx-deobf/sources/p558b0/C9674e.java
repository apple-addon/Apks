package p558b0;

import p294O0.InterfaceC4280i;
import p378S0.C5656f;
import p378S0.C5662l;
import p438V0.C7010r;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p807p0.C21296A0;
import p807p0.C21298B0;
import p807p0.C21340j;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9674e implements InterfaceC21238q {
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC4280i interfaceC4280i = (InterfaceC4280i) obj;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
        ((Integer) obj3).getClass();
        interfaceC25604n.mo31810P(-2126899193);
        final long j10 = ((C21296A0) interfaceC25604n.mo31835y(C21298B0.f69175a)).f69169a;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        boolean zMo31816f = interfaceC25604n.mo31816f(j10);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31816f || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new InterfaceC21233l() { // from class: b0.f
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj4) {
                    C5656f c5656f = (C5656f) obj4;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (c5656f.f19163a.mo8250c() >> 32)) / 2.0f;
                    return c5656f.m8254d(new C9658a(fIntBitsToFloat, C21340j.m28091d(c5656f, fIntBitsToFloat), new C7010r(j10, 5)));
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280i.mo6436d1(C5662l.m8257b(aVar, (InterfaceC21233l) objMo31795A));
        interfaceC25604n.mo31804J();
        return interfaceC4280iMo6436d1;
    }
}
