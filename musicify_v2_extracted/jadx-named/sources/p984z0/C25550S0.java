package p984z0;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p108F.C1180G;
import p108F.C1184K;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25550S0 implements InterfaceC25547Q0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC25552T0 f87824a;

    /* JADX INFO: renamed from: b */
    public int f87825b;

    /* JADX INFO: renamed from: c */
    public C25565a f87826c;

    /* JADX INFO: renamed from: d */
    public InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> f87827d;

    /* JADX INFO: renamed from: e */
    public int f87828e;

    /* JADX INFO: renamed from: f */
    public C1180G<Object> f87829f;

    /* JADX INFO: renamed from: g */
    public C1184K<InterfaceC25540N<?>, Object> f87830g;

    /* JADX INFO: renamed from: z0.S0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m31710a(C25609o1 c25609o1, List list, InterfaceC25552T0 interfaceC25552T0) {
            List list2 = list;
            if (list2.isEmpty()) {
                return;
            }
            int size = list2.size();
            for (int i10 = 0; i10 < size; i10++) {
                int iM31873c = c25609o1.m31873c((C25565a) list.get(i10));
                int iM31862P = c25609o1.m31862P(c25609o1.m31887r(iM31873c), c25609o1.f87999b);
                Object obj = iM31862P < c25609o1.m31877g(c25609o1.m31887r(iM31873c + 1), c25609o1.f87999b) ? c25609o1.f88000c[c25609o1.m31878h(iM31862P)] : InterfaceC25604n.a.f87992a;
                C25550S0 c25550s0 = obj instanceof C25550S0 ? (C25550S0) obj : null;
                if (c25550s0 != null) {
                    c25550s0.f87824a = interfaceC25552T0;
                }
            }
        }
    }

    public C25550S0(InterfaceC25552T0 interfaceC25552T0) {
        this.f87824a = interfaceC25552T0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m31705a(InterfaceC25540N interfaceC25540N, C1184K c1184k) {
        C19981l.m26523e(interfaceC25540N, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        InterfaceC25624t1 interfaceC25624t1Mo31698b = interfaceC25540N.mo31698b();
        if (interfaceC25624t1Mo31698b == null) {
            interfaceC25624t1Mo31698b = C25525G1.f87792a;
        }
        return !interfaceC25624t1Mo31698b.mo26594a(interfaceC25540N.mo31700t().f87809f, c1184k.m2072d(interfaceC25540N));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31706b() {
        if (this.f87824a != null) {
            C25565a c25565a = this.f87826c;
            if (c25565a != null ? c25565a.m31761a() : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC25572c0 m31707c(Object obj) {
        EnumC25572c0 enumC25572c0Mo31659i;
        InterfaceC25552T0 interfaceC25552T0 = this.f87824a;
        return (interfaceC25552T0 == null || (enumC25572c0Mo31659i = interfaceC25552T0.mo31659i(this, obj)) == null) ? EnumC25572c0.IGNORED : enumC25572c0Mo31659i;
    }

    /* JADX INFO: renamed from: d */
    public final void m31708d() {
        InterfaceC25552T0 interfaceC25552T0 = this.f87824a;
        if (interfaceC25552T0 != null) {
            interfaceC25552T0.mo31654d();
        }
        this.f87824a = null;
        this.f87829f = null;
        this.f87830g = null;
        this.f87827d = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m31709e(boolean z10) {
        int i10 = this.f87825b;
        this.f87825b = z10 ? i10 | 32 : i10 & (-33);
    }

    @Override // p984z0.InterfaceC25547Q0
    public final void invalidate() {
        InterfaceC25552T0 interfaceC25552T0 = this.f87824a;
        if (interfaceC25552T0 != null) {
            interfaceC25552T0.mo31659i(this, null);
        }
    }
}
