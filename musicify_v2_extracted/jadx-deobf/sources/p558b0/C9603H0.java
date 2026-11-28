package p558b0;

import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p377S.C5589f1;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p985z1.C25654L;
import p985z1.C25665X;
import p985z1.C25666Y;

/* JADX INFO: renamed from: b0.H0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9603H0 implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34772a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f34773b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25665X f34774c;

    public /* synthetic */ C9603H0(int i10, int i11, C25665X c25665x) {
        this.f34772a = i10;
        this.f34773b = i11;
        this.f34774c = c25665x;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
        ((Integer) obj3).getClass();
        interfaceC25604n.mo31810P(408240218);
        int i10 = this.f34772a;
        int i11 = this.f34773b;
        C9606I0.m13970a(i10, i11);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        if (i10 == 1 && i11 == Integer.MAX_VALUE) {
            interfaceC25604n.mo31804J();
            return aVar;
        }
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h);
        AbstractC0751f.a aVar2 = (AbstractC0751f.a) interfaceC25604n.mo31835y(C21471o0.f69654k);
        EnumC4300n enumC4300n = (EnumC4300n) interfaceC25604n.mo31835y(C21471o0.f69657n);
        C25665X c25665x = this.f34774c;
        boolean zMo31809O = interfaceC25604n.mo31809O(c25665x) | interfaceC25604n.mo31815e(enumC4300n.ordinal());
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == c26305a) {
            objMo31795A = C25666Y.m31999a(c25665x, enumC4300n);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C25665X c25665x2 = (C25665X) objMo31795A;
        boolean zMo31809O2 = interfaceC25604n.mo31809O(aVar2) | interfaceC25604n.mo31809O(c25665x2);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A2 == c26305a) {
            C25654L c25654l = c25665x2.f88249a;
            AbstractC0751f abstractC0751f = c25654l.f88203f;
            C0761p c0761p = c25654l.f88200c;
            if (c0761p == null) {
                c0761p = C0761p.f2516d;
            }
            C0759n c0759n = c25654l.f88201d;
            int i12 = c0759n != null ? c0759n.f2512a : 0;
            C0760o c0760o = c25654l.f88202e;
            objMo31795A2 = aVar2.mo1387a(abstractC0751f, c0761p, i12, c0760o != null ? c0760o.f2513a : 65535);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A2;
        boolean zMo31809O3 = interfaceC25604n.mo31809O(interfaceC25516D1.getValue()) | interfaceC25604n.mo31809O(interfaceC4289c) | interfaceC25604n.mo31809O(aVar2) | interfaceC25604n.mo31809O(c25665x) | interfaceC25604n.mo31815e(enumC4300n.ordinal());
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O3 || objMo31795A3 == c26305a) {
            objMo31795A3 = Integer.valueOf((int) (C9724u1.m14039a(c25665x2, interfaceC4289c, aVar2, C9724u1.f35229a, 1) & 4294967295L));
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        int iIntValue = ((Number) objMo31795A3).intValue();
        boolean zMo31809O4 = interfaceC25604n.mo31809O(c25665x) | interfaceC25604n.mo31809O(interfaceC4289c) | interfaceC25604n.mo31809O(aVar2) | interfaceC25604n.mo31815e(enumC4300n.ordinal()) | interfaceC25604n.mo31809O(interfaceC25516D1.getValue());
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31809O4 || objMo31795A4 == c26305a) {
            StringBuilder sb2 = new StringBuilder();
            String str = C9724u1.f35229a;
            sb2.append(str);
            sb2.append('\n');
            sb2.append(str);
            objMo31795A4 = Integer.valueOf((int) (C9724u1.m14039a(c25665x2, interfaceC4289c, aVar2, sb2.toString(), 2) & 4294967295L));
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        int iIntValue2 = ((Number) objMo31795A4).intValue() - iIntValue;
        Integer numValueOf = i10 == 1 ? null : Integer.valueOf(((i10 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i11 != Integer.MAX_VALUE ? Integer.valueOf(((i11 - 1) * iIntValue2) + iIntValue) : null;
        InterfaceC4280i interfaceC4280iM8196g = C5589f1.m8196g(aVar, numValueOf != null ? interfaceC4289c.mo6322q1(numValueOf.intValue()) : Float.NaN, numValueOf2 != null ? interfaceC4289c.mo6322q1(numValueOf2.intValue()) : Float.NaN);
        interfaceC25604n.mo31804J();
        return interfaceC4280iM8196g;
    }
}
