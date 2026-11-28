package X;

import O.D0;
import java.util.Map;
import p252m1.AbstractC5433a;
import p252m1.InterfaceC5436b0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f25267a = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f25268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J f25269c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements O1.c {
        @Override // O1.c
        public final float getDensity() {
            return 1.0f;
        }

        @Override // O1.c
        public final float y1() {
            return 1.0f;
        }
    }

    static {
        b bVar = new b();
        f25268b = bVar;
        f25269c = new J(0, 0, 0, D0.Horizontal, 0, 0, 0, P.o.a.f15244a, new a(), Nj.H.a(p108ei.f.f57341a), bVar, O1.b.b(0, 0, 15));
    }

    public static final long a(B b10, int i10) {
        long jH = (((((long) i10) * ((long) (b10.h() + b10.k()))) + ((long) b10.d())) + ((long) b10.f())) - ((long) b10.k());
        int iC = (int) (b10.a() == D0.Horizontal ? b10.c() >> 32 : b10.c() & 4294967295L);
        b10.l().getClass();
        long jH2 = jH - ((long) (iC - p425ui.j.h(0, 0, iC)));
        if (jH2 < 0) {
            return 0L;
        }
        return jH2;
    }

    public static final C2677d b(final p308oi.a aVar, final int i10, InterfaceC6988n interfaceC6988n, int i11) {
        Object[] objArr = new Object[0];
        L0.u uVar = C2677d.f25279K;
        boolean z10 = true;
        if ((((i11 & 14) ^ 6) <= 4 || !interfaceC6988n.e(i10)) && (i11 & 6) != 4) {
            z10 = false;
        }
        boolean zD = interfaceC6988n.d(0.0f) | z10 | interfaceC6988n.O(aVar);
        Object objA = interfaceC6988n.A();
        if (zD || objA == InterfaceC6988n.a.f86081a) {
            objA = new p308oi.a() { // from class: X.W
                @Override // p308oi.a
                public final Object invoke() {
                    return new C2677d(i10, 0.0f, aVar);
                }
            };
            interfaceC6988n.t(objA);
        }
        C2677d c2677d = (C2677d) L0.d.b(objArr, uVar, (p308oi.a) objA, interfaceC6988n, 0);
        c2677d.f25280J.setValue(aVar);
        return c2677d;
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
