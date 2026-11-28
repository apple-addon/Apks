package p559b1;

import kotlin.Unit;
import p295O1.InterfaceC4289c;
import p419U0.C6546f;
import p438V0.C7010r;
import p808p1.C21471o0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9754o {
    /* JADX INFO: renamed from: a */
    public static final void m14065a(C9742c c9742c, C9750k c9750k) {
        int size = c9750k.f35500k.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC9752m abstractC9752m = c9750k.f35500k.get(i10);
            if (abstractC9752m instanceof C9755p) {
                C9745f c9745f = new C9745f();
                C9755p c9755p = (C9755p) abstractC9752m;
                c9745f.f35395d = c9755p.f35512b;
                c9745f.f35405n = true;
                c9745f.m14063c();
                c9745f.f35410s.mo9401y(c9755p.f35513c);
                c9745f.m14063c();
                c9745f.m14063c();
                c9745f.f35393b = c9755p.f35514d;
                c9745f.m14063c();
                c9745f.f35394c = c9755p.f35515e;
                c9745f.m14063c();
                c9745f.f35398g = c9755p.f35516f;
                c9745f.m14063c();
                c9745f.f35396e = c9755p.f35517g;
                c9745f.m14063c();
                c9745f.f35397f = c9755p.f35518h;
                c9745f.f35406o = true;
                c9745f.m14063c();
                c9745f.f35399h = c9755p.f35519j;
                c9745f.f35406o = true;
                c9745f.m14063c();
                c9745f.f35400i = c9755p.f35520k;
                c9745f.f35406o = true;
                c9745f.m14063c();
                c9745f.f35401j = c9755p.f35521l;
                c9745f.f35406o = true;
                c9745f.m14063c();
                c9745f.f35402k = c9755p.f35522x;
                c9745f.f35407p = true;
                c9745f.m14063c();
                c9745f.f35403l = c9755p.f35523y;
                c9745f.f35407p = true;
                c9745f.m14063c();
                c9745f.f35404m = c9755p.f35510H;
                c9745f.f35407p = true;
                c9745f.m14063c();
                c9742c.m14046e(i10, c9745f);
            } else if (abstractC9752m instanceof C9750k) {
                C9742c c9742c2 = new C9742c();
                C9750k c9750k2 = (C9750k) abstractC9752m;
                c9742c2.f35349k = c9750k2.f35491a;
                c9742c2.m14063c();
                c9742c2.f35350l = c9750k2.f35492b;
                c9742c2.f35357s = true;
                c9742c2.m14063c();
                c9742c2.f35353o = c9750k2.f35495e;
                c9742c2.f35357s = true;
                c9742c2.m14063c();
                c9742c2.f35354p = c9750k2.f35496f;
                c9742c2.f35357s = true;
                c9742c2.m14063c();
                c9742c2.f35355q = c9750k2.f35497g;
                c9742c2.f35357s = true;
                c9742c2.m14063c();
                c9742c2.f35356r = c9750k2.f35498h;
                c9742c2.f35357s = true;
                c9742c2.m14063c();
                c9742c2.f35351m = c9750k2.f35493c;
                c9742c2.f35357s = true;
                c9742c2.m14063c();
                c9742c2.f35352n = c9750k2.f35494d;
                c9742c2.f35357s = true;
                c9742c2.m14063c();
                c9742c2.f35344f = c9750k2.f35499j;
                c9742c2.f35345g = true;
                c9742c2.m14063c();
                m14065a(c9742c2, c9750k2);
                c9742c.m14046e(i10, c9742c2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C9753n m14066b(C9743d c9743d, InterfaceC25604n interfaceC25604n) {
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        boolean zMo31816f = interfaceC25604n.mo31816f((((long) Float.floatToRawIntBits(interfaceC4289c.getDensity())) & 4294967295L) | (((long) Float.floatToRawIntBits(c9743d.f35370j)) << 32));
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31816f || objMo31795A == InterfaceC25604n.a.f87992a) {
            C9742c c9742c = new C9742c();
            m14065a(c9742c, c9743d.f35366f);
            Unit unit = Unit.f64582a;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(interfaceC4289c.mo6312A1(c9743d.f35362b))) << 32) | (((long) Float.floatToRawIntBits(interfaceC4289c.mo6312A1(c9743d.f35363c))) & 4294967295L);
            float fIntBitsToFloat = c9743d.f35364d;
            if (Float.isNaN(fIntBitsToFloat)) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            }
            float fIntBitsToFloat2 = c9743d.f35365e;
            if (Float.isNaN(fIntBitsToFloat2)) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
            }
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
            C9753n c9753n = new C9753n(c9742c);
            long j10 = c9743d.f35367g;
            C7010r c7010r = j10 != 16 ? new C7010r(j10, c9743d.f35368h) : null;
            c9753n.f35503f.setValue(new C6546f(jFloatToRawIntBits));
            c9753n.f35504g.setValue(Boolean.valueOf(c9743d.f35369i));
            C9749j c9749j = c9753n.f35505h;
            c9749j.f35481g.setValue(c7010r);
            c9749j.f35483i.setValue(new C6546f(jFloatToRawIntBits2));
            c9749j.f35477c = c9743d.f35361a;
            interfaceC25604n.mo31830t(c9753n);
            objMo31795A = c9753n;
        }
        return (C9753n) objMo31795A;
    }
}
