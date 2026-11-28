package p273N;

import kotlin.Unit;
import p149Gj.C1708A;
import p151H0.C1852h;
import p253M0.C3584q;
import p356R.C4907d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: N.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3777g {

    /* JADX INFO: renamed from: a */
    public final C3584q<InterfaceC21238q<C3774d, InterfaceC25604n, Integer, Unit>> f12760a = new C3584q<>();

    /* JADX INFO: renamed from: b */
    public static void m5764b(final C3777g c3777g, final InterfaceC21237p interfaceC21237p, final C1852h c1852h, final InterfaceC21222a interfaceC21222a, int i10) {
        if ((i10 & 8) != 0) {
            c1852h = null;
        }
        c3777g.getClass();
        c3777g.f12760a.add(new C1852h(-1789283891, new InterfaceC21238q() { // from class: N.f
            @Override // p803oi.InterfaceC21238q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C3774d c3774d = (C3774d) obj;
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC25604n.mo31809O(c3774d) ? 4 : 2;
                }
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
                    String str = (String) interfaceC21237p.invoke(interfaceC25604n, 0);
                    if (C1708A.m2860Q(str)) {
                        C4907d.m7141c("Label must not be blank");
                    }
                    c3777g.getClass();
                    C3773c.f12746a.mo3069j(str, Boolean.TRUE, c3774d, c1852h, interfaceC21222a, interfaceC25604n, Integer.valueOf((iIntValue << 9) & 7168));
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            }
        }, true));
    }

    /* JADX INFO: renamed from: a */
    public final void m5765a(C3774d c3774d, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-798501095);
        int i11 = (c25613qMo31819i.mo31809O(c3774d) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(this) ? 32 : 16);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            C3584q<InterfaceC21238q<C3774d, InterfaceC25604n, Integer, Unit>> c3584q = this.f12760a;
            int size = c3584q.size();
            for (int i12 = 0; i12 < size; i12++) {
                c3584q.get(i12).invoke(c3774d, c25613qMo31819i, Integer.valueOf(i11 & 14));
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C3775e(i10, 0, this, c3774d);
        }
    }
}
