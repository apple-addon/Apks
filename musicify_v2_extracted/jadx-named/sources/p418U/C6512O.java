package p418U;

import bi.C10085x;
import bi.C10086y;
import java.util.Map;
import p234L0.C3411d;
import p234L0.C3428u;
import p292Nj.C4054H;
import p293O.EnumC4150D0;
import p295O1.C4288b;
import p625ei.C18311f;
import p649g1.C18623c;
import p757m1.AbstractC20507a;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: U.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6512O {

    /* JADX INFO: renamed from: a */
    public static final C6540z f21907a = new C6540z(null, 0, false, 0.0f, new a(), 0.0f, false, C4054H.m6142a(C18311f.f58862a), C18623c.m24747b(), C4288b.m6460b(0, 0, 15), C10085x.f36819a, 0, 0, 0, EnumC4150D0.Vertical, 0, 0);

    /* JADX INFO: renamed from: a */
    public static final C6509L m8762a(final int i10, InterfaceC25604n interfaceC25604n, int i11) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        Object[] objArr = new Object[0];
        C3428u c3428u = C6509L.f21872x;
        boolean zMo31815e = interfaceC25604n.mo31815e(i10) | interfaceC25604n.mo31815e(0);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new InterfaceC21222a() { // from class: U.N
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return new C6509L(i10, 0);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (C6509L) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
    }

    /* JADX INFO: renamed from: U.O$a */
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
