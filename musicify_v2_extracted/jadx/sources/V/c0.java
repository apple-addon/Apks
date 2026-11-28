package V;

import O.D0;
import Sb.A2;
import java.util.Map;
import p252m1.AbstractC5433a;
import p252m1.InterfaceC5436b0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f23116a;

    static {
        a aVar = new a();
        p042bi.x xVar = p042bi.x.f36258a;
        D0 d10 = D0.Vertical;
        f23116a = new H(null, 0, false, 0.0f, aVar, 0.0f, false, Nj.H.a(p108ei.f.f57341a), p133g1.c.b(), 0, new Ck.J(4), new A2(1), xVar, 0, 0, 0, d10, 0, 0);
    }

    public static final Z a(InterfaceC6988n interfaceC6988n) {
        Object[] objArr = new Object[0];
        L0.u uVar = Z.w;
        boolean zE = interfaceC6988n.e(0) | interfaceC6988n.e(0);
        Object objA = interfaceC6988n.A();
        if (zE || objA == InterfaceC6988n.a.f86081a) {
            objA = new b0(0);
            interfaceC6988n.t(objA);
        }
        return (Z) L0.d.b(objArr, uVar, (p308oi.a) objA, interfaceC6988n, 0);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5436b0 {
        @Override // p252m1.InterfaceC5436b0
        public final int e() {
            return 0;
        }

        @Override // p252m1.InterfaceC5436b0
        public final int g() {
            return 0;
        }

        @Override // p252m1.InterfaceC5436b0
        public final Map<AbstractC5433a, Integer> j() {
            return p042bi.y.f36259a;
        }

        @Override // p252m1.InterfaceC5436b0
        public final void n() {
        }
    }
}
