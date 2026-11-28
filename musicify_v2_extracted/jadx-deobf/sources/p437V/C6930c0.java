package p437V;

import bi.C10085x;
import bi.C10086y;
import java.util.Map;
import p064Ck.C0662J;
import p234L0.C3411d;
import p234L0.C3428u;
import p292Nj.C4054H;
import p293O.EnumC4150D0;
import p389Sb.C5825A2;
import p625ei.C18311f;
import p649g1.C18623c;
import p757m1.AbstractC20507a;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: V.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6930c0 {

    /* JADX INFO: renamed from: a */
    public static final C6907H f23413a;

    static {
        a aVar = new a();
        C10085x c10085x = C10085x.f36819a;
        EnumC4150D0 enumC4150D0 = EnumC4150D0.Vertical;
        f23413a = new C6907H(null, 0, false, 0.0f, aVar, 0.0f, false, C4054H.m6142a(C18311f.f58862a), C18623c.m24747b(), 0, new C0662J(4), new C5825A2(1), c10085x, 0, 0, 0, enumC4150D0, 0, 0);
    }

    /* JADX INFO: renamed from: a */
    public static final C6924Z m9323a(InterfaceC25604n interfaceC25604n) {
        Object[] objArr = new Object[0];
        C3428u c3428u = C6924Z.f23375w;
        boolean zMo31815e = interfaceC25604n.mo31815e(0) | interfaceC25604n.mo31815e(0);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C6928b0(0);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (C6924Z) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A, interfaceC25604n, 0);
    }

    /* JADX INFO: renamed from: V.c0$a */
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
