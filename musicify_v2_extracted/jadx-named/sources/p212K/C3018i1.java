package p212K;

import p228Kf.C3300f;
import p234L0.C3411d;
import p234L0.C3428u;
import p293O.EnumC4150D0;
import p294O0.InterfaceC4280i;
import p335Q.C4710l;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: K.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3018i1 {
    /* JADX INFO: renamed from: a */
    public static InterfaceC4280i m4848a(InterfaceC4280i interfaceC4280i, C3039p1 c3039p1, int i10) {
        return m4850c(interfaceC4280i, c3039p1, (i10 & 2) != 0, false);
    }

    /* JADX INFO: renamed from: b */
    public static final C3039p1 m4849b(InterfaceC25604n interfaceC25604n) {
        Object[] objArr = new Object[0];
        C3428u c3428u = C3039p1.f9870j;
        boolean zMo31815e = interfaceC25604n.mo31815e(0);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C3015h1(0);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (C3039p1) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4280i m4850c(InterfaceC4280i interfaceC4280i, C3039p1 c3039p1, boolean z10, boolean z11) {
        EnumC4150D0 enumC4150D0 = z11 ? EnumC4150D0.Vertical : EnumC4150D0.Horizontal;
        C4710l c4710l = c3039p1.f9874d;
        float f10 = C2986X.f9670a;
        EnumC4150D0 enumC4150D1 = EnumC4150D0.Vertical;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        return interfaceC4280i.mo6436d1(enumC4150D0 == enumC4150D1 ? C3300f.m5179f(aVar, C3063x1.f9948a) : C3300f.m5179f(aVar, C3041q0.f9884a)).mo6436d1(new C3042q1(null, null, enumC4150D0, c3039p1, c4710l, null, z10, true)).mo6436d1(new C3051t1(c3039p1, z11));
    }
}
