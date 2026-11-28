package H0;

import p020ai.InterfaceC2826f;
import p506z0.InterfaceC6988n;
import p506z0.Q0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f5945a = new Object();

    public static final int a(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    public static final h b(InterfaceC6988n interfaceC6988n, int i10, kotlin.jvm.internal.n nVar) {
        h hVar;
        interfaceC6988n.F(Integer.rotateLeft(i10, 1), f5945a);
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            hVar = new h(i10, nVar, true);
            interfaceC6988n.t(hVar);
        } else {
            kotlin.jvm.internal.l.e(objA, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            hVar = (h) objA;
            hVar.h(nVar);
        }
        interfaceC6988n.M();
        return hVar;
    }

    public static final h c(int i10, boolean z10, InterfaceC2826f interfaceC2826f, InterfaceC6988n interfaceC6988n) {
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = new h(i10, interfaceC2826f, z10);
            interfaceC6988n.t(objA);
        }
        h hVar = (h) objA;
        hVar.h(interfaceC2826f);
        return hVar;
    }

    public static final boolean d(Q0 q2, Q0 q10) {
        if (q2 == null) {
            return true;
        }
        if (!(q2 instanceof S0) || !(q10 instanceof S0)) {
            return false;
        }
        S0 s10 = (S0) q2;
        return !s10.b() || q2.equals(q10) || kotlin.jvm.internal.l.c(s10.f85920c, ((S0) q10).f85920c);
    }
}
