package p506z0;

import F.G;
import F.K;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S0 implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T0 f85918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f85919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C6953a f85920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p<? super InterfaceC6988n, ? super Integer, Unit> f85921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f85922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public G<Object> f85923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K<N<?>, Object> f85924g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(o1 o1Var, List list, T0 t9) {
            List list2 = list;
            if (list2.isEmpty()) {
                return;
            }
            int size = list2.size();
            for (int i10 = 0; i10 < size; i10++) {
                int iC = o1Var.c((C6953a) list.get(i10));
                int iP = o1Var.P(o1Var.r(iC), o1Var.f86088b);
                Object obj = iP < o1Var.g(o1Var.r(iC + 1), o1Var.f86088b) ? o1Var.f86089c[o1Var.h(iP)] : InterfaceC6988n.a.f86081a;
                S0 s10 = obj instanceof S0 ? (S0) obj : null;
                if (s10 != null) {
                    s10.f85918a = t9;
                }
            }
        }
    }

    public S0(T0 t9) {
        this.f85918a = t9;
    }

    public static boolean a(N n10, K k10) {
        l.e(n10, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        t1 t1VarB = n10.b();
        if (t1VarB == null) {
            t1VarB = G1.f85886a;
        }
        return !t1VarB.a(n10.t().f85903f, k10.d(n10));
    }

    public final boolean b() {
        if (this.f85918a != null) {
            C6953a c6953a = this.f85920c;
            if (c6953a != null ? c6953a.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final EnumC6960c0 c(Object obj) {
        EnumC6960c0 enumC6960c0I;
        T0 t9 = this.f85918a;
        return (t9 == null || (enumC6960c0I = t9.i(this, obj)) == null) ? EnumC6960c0.IGNORED : enumC6960c0I;
    }

    public final void d() {
        T0 t9 = this.f85918a;
        if (t9 != null) {
            t9.d();
        }
        this.f85918a = null;
        this.f85923f = null;
        this.f85924g = null;
        this.f85921d = null;
    }

    public final void e(boolean z10) {
        int i10 = this.f85919b;
        this.f85919b = z10 ? i10 | 32 : i10 & (-33);
    }

    @Override // p506z0.Q0
    public final void invalidate() {
        T0 t9 = this.f85918a;
        if (t9 != null) {
            t9.i(this, null);
        }
    }
}
