package U;

import O.D0;
import java.util.Map;
import p252m1.AbstractC5433a;
import p252m1.InterfaceC5436b0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f21635a = new z(null, 0, false, 0.0f, new a(), 0.0f, false, Nj.H.a(p108ei.f.f57341a), p133g1.c.b(), O1.b.b(0, 0, 15), p042bi.x.f36258a, 0, 0, 0, D0.Vertical, 0, 0);

    public static final L a(final int i10, InterfaceC6988n interfaceC6988n, int i11) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        Object[] objArr = new Object[0];
        L0.u uVar = L.f21602x;
        boolean zE = interfaceC6988n.e(i10) | interfaceC6988n.e(0);
        Object objA = interfaceC6988n.A();
        if (zE || objA == InterfaceC6988n.a.f86081a) {
            objA = new p308oi.a() { // from class: U.N
                @Override // p308oi.a
                public final Object invoke() {
                    return new L(i10, 0);
                }
            };
            interfaceC6988n.t(objA);
        }
        return (L) L0.d.b(objArr, uVar, (p308oi.a) objA, interfaceC6988n, 0);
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
