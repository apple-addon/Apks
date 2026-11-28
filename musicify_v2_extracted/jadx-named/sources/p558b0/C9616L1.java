package p558b0;

import bi.C10086y;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p424U5.C6624H;
import p757m1.AbstractC20556y0;
import p757m1.C20486O;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p902ui.C23539j;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p985z1.C25654L;
import p985z1.C25665X;
import p985z1.C25666Y;

/* JADX INFO: renamed from: b0.L1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9616L1 implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25665X f34830a;

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
        ((Integer) obj3).getClass();
        interfaceC25604n.mo31810P(1582736677);
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        AbstractC0751f.a aVar = (AbstractC0751f.a) interfaceC25604n.mo31835y(C21471o0.f69654k);
        EnumC4300n enumC4300n = (EnumC4300n) interfaceC25604n.mo31835y(C21471o0.f69657n);
        C25665X c25665x = this.f34830a;
        boolean zMo31809O = interfaceC25604n.mo31809O(c25665x) | interfaceC25604n.mo31815e(enumC4300n.ordinal());
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == c26305a) {
            objMo31795A = C25666Y.m31999a(c25665x, enumC4300n);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C25665X c25665x2 = (C25665X) objMo31795A;
        boolean zMo31809O2 = interfaceC25604n.mo31809O(aVar) | interfaceC25604n.mo31809O(c25665x2);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A2 == c26305a) {
            C25654L c25654l = c25665x2.f88249a;
            AbstractC0751f abstractC0751f = c25654l.f88203f;
            C0761p c0761p = c25654l.f88200c;
            if (c0761p == null) {
                c0761p = C0761p.f2516d;
            }
            C0759n c0759n = c25654l.f88201d;
            int i10 = c0759n != null ? c0759n.f2512a : 0;
            C0760o c0760o = c25654l.f88202e;
            objMo31795A2 = aVar.mo1387a(abstractC0751f, c0761p, i10, c0760o != null ? c0760o.f2513a : 65535);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A2;
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        Object obj4 = objMo31795A3;
        if (objMo31795A3 == c26305a) {
            Object value = interfaceC25516D1.getValue();
            C9613K1 c9613k1 = new C9613K1();
            c9613k1.f34807a = enumC4300n;
            c9613k1.f34808b = interfaceC4289c;
            c9613k1.f34809c = aVar;
            c9613k1.f34810d = c25665x;
            c9613k1.f34811e = value;
            c9613k1.f34812f = C9724u1.m14039a(c25665x, interfaceC4289c, aVar, C9724u1.f35229a, 1);
            interfaceC25604n.mo31830t(c9613k1);
            obj4 = c9613k1;
        }
        final C9613K1 c9613k2 = (C9613K1) obj4;
        Object value2 = interfaceC25516D1.getValue();
        if (enumC4300n != c9613k2.f34807a || !C19981l.m26521c(interfaceC4289c, c9613k2.f34808b) || !C19981l.m26521c(aVar, c9613k2.f34809c) || !C19981l.m26521c(c25665x2, c9613k2.f34810d) || !C19981l.m26521c(value2, c9613k2.f34811e)) {
            c9613k2.f34807a = enumC4300n;
            c9613k2.f34808b = interfaceC4289c;
            c9613k2.f34809c = aVar;
            c9613k2.f34810d = c25665x2;
            c9613k2.f34811e = value2;
            c9613k2.f34812f = C9724u1.m14039a(c25665x2, interfaceC4289c, aVar, C9724u1.f35229a, 1);
        }
        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
        boolean zMo31797C = interfaceC25604n.mo31797C(c9613k2);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A4 == c26305a) {
            objMo31795A4 = new InterfaceC21238q() { // from class: b0.M1
                @Override // p803oi.InterfaceC21238q
                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                    C4287a c4287a = (C4287a) obj7;
                    long j10 = c9613k2.f34812f;
                    long j11 = c4287a.f14574a;
                    int iM6455j = C4287a.m6455j(j11);
                    long j12 = c4287a.f14574a;
                    AbstractC20556y0 abstractC20556y0Mo27057z = ((InterfaceC20506Z) obj6).mo27057z(C4287a.m6446a(j11, C23539j.m29860h((int) (j10 >> 32), iM6455j, C4287a.m6453h(j12)), 0, C23539j.m29860h((int) (j10 & 4294967295L), C4287a.m6454i(j12), C4287a.m6452g(j12)), 0, 10));
                    return ((InterfaceC20514d0) obj5).mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new C6624H(abstractC20556y0Mo27057z, 2));
                }
            };
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        InterfaceC4280i interfaceC4280iM27037a = C20486O.m27037a(aVar2, (InterfaceC21238q) objMo31795A4);
        interfaceC25604n.mo31804J();
        return interfaceC4280iM27037a;
    }
}
