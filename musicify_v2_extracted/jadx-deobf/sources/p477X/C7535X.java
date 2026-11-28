package p477X;

import bi.C10086y;
import java.util.Map;
import p234L0.C3411d;
import p234L0.C3428u;
import p292Nj.C4054H;
import p293O.EnumC4150D0;
import p295O1.C4288b;
import p295O1.InterfaceC4289c;
import p314P.InterfaceC4554o;
import p625ei.C18311f;
import p757m1.AbstractC20507a;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21222a;
import p902ui.C23539j;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: X.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7535X {

    /* JADX INFO: renamed from: a */
    public static final float f25607a = 56;

    /* JADX INFO: renamed from: b */
    public static final b f25608b;

    /* JADX INFO: renamed from: c */
    public static final C7522J f25609c;

    /* JADX INFO: renamed from: X.X$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC4289c {
        @Override // p295O1.InterfaceC4289c
        public final float getDensity() {
            return 1.0f;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: y1 */
        public final float mo6325y1() {
            return 1.0f;
        }
    }

    static {
        b bVar = new b();
        f25608b = bVar;
        f25609c = new C7522J(0, 0, 0, EnumC4150D0.Horizontal, 0, 0, 0, InterfaceC4554o.a.f15433a, new a(), C4054H.m6142a(C18311f.f58862a), bVar, C4288b.m6460b(0, 0, 15));
    }

    /* JADX INFO: renamed from: a */
    public static final long m9993a(InterfaceC7514B interfaceC7514B, int i10) {
        long jMo9970h = (((((long) i10) * ((long) (interfaceC7514B.mo9970h() + interfaceC7514B.mo9972k()))) + ((long) interfaceC7514B.mo9968d())) + ((long) interfaceC7514B.mo9969f())) - ((long) interfaceC7514B.mo9972k());
        int iMo9967c = (int) (interfaceC7514B.mo9965a() == EnumC4150D0.Horizontal ? interfaceC7514B.mo9967c() >> 32 : interfaceC7514B.mo9967c() & 4294967295L);
        interfaceC7514B.mo9973l().getClass();
        long jM29860h = jMo9970h - ((long) (iMo9967c - C23539j.m29860h(0, 0, iMo9967c)));
        if (jM29860h < 0) {
            return 0L;
        }
        return jM29860h;
    }

    /* JADX INFO: renamed from: b */
    public static final C7541d m9994b(final InterfaceC21222a interfaceC21222a, final int i10, InterfaceC25604n interfaceC25604n, int i11) {
        Object[] objArr = new Object[0];
        C3428u c3428u = C7541d.f25619K;
        boolean z10 = true;
        if ((((i11 & 14) ^ 6) <= 4 || !interfaceC25604n.mo31815e(i10)) && (i11 & 6) != 4) {
            z10 = false;
        }
        boolean zMo31814d = interfaceC25604n.mo31814d(0.0f) | z10 | interfaceC25604n.mo31809O(interfaceC21222a);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31814d || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new InterfaceC21222a() { // from class: X.W
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return new C7541d(i10, 0.0f, interfaceC21222a);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C7541d c7541d = (C7541d) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
        c7541d.f25620J.setValue(interfaceC21222a);
        return c7541d;
    }

    /* JADX INFO: renamed from: X.X$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20510b0 {
        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: e */
        public final int mo8763e() {
            return 0;
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: g */
        public final int mo8764g() {
            return 0;
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: j */
        public final Map<AbstractC20507a, Integer> mo8765j() {
            return C10086y.f36820a;
        }

        @Override // p757m1.InterfaceC20510b0
        /* JADX INFO: renamed from: n */
        public final void mo8766n() {
        }
    }
}
