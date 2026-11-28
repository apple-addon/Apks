package p651g3;

import com.apple.android.music.library3.C12940N;
import p292Nj.C4060K;
import p343Q7.C4744c;
import p480X2.C7599b;
import p480X2.C7617t;
import p480X2.InterfaceC7616s;
import p803oi.InterfaceC21222a;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: g3.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18639D {
    /* JADX INFO: renamed from: a */
    public static final void m24776a(InterfaceC7616s interfaceC7616s, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1380468206);
        if ((((c25613qMo31819i.mo31809O(interfaceC7616s) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31836z(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C18638C.f60099a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
            c25613qMo31819i.mo31836z(-1115894518);
            c25613qMo31819i.mo31836z(1886828752);
            if (!(c25613qMo31819i.f88055a instanceof C7599b)) {
                C4060K.m6155g();
                throw null;
            }
            c25613qMo31819i.mo31822l();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(new C7617t(interfaceC21222a));
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC7616s, new C4744c(2), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C12940N(i10, 1, interfaceC7616s);
        }
    }
}
