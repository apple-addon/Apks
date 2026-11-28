package p449Vb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p089E1.C0953M;
import p151H0.C1853i;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5584e;
import p377S.C5585e0;
import p377S.C5589f1;
import p377S.C5632u;
import p377S.C5641x;
import p377S.C5647z;
import p568bc.C9922g;
import p580c9.C10162c;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7162u0 {
    /* JADX INFO: renamed from: a */
    public static final void m9641a(final InterfaceC4280i interfaceC4280i, final String str, final String str2, C7101I c7101i, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C7101I c7101iM9620a;
        final C7101I c7101i2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1971960123);
        int i12 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128) | 1024;
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c7101i2 = c7101i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i11 = i12 & (-7169);
                c7101iM9620a = C7103J.m9620a(c25613qMo31819i);
            } else {
                c25613qMo31819i.mo31803I();
                i11 = i12 & (-7169);
                c7101iM9620a = c7101i;
            }
            c25613qMo31819i.m31918Z();
            String strM14705b = C10162c.m14705b(str);
            C4276e.a aVar = InterfaceC4274c.a.f14533n;
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            C5632u.m8234a(C5589f1.m8194e(aVar3, 1.0f), null, C1853i.m3073c(-1017990791, true, new C7160t0(strM14705b, 0, str2), c25613qMo31819i), c25613qMo31819i, 3078, 6);
            C0953M.m1662c(C5589f1.m8195f(aVar3, C7164v0.f24379a), c25613qMo31819i);
            C23995S5.m30325b(str, new C5585e0(aVar), c7101iM9620a.f24093a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 3) & 14, 24576, 114680);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
            c7101i2 = c7101iM9620a;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, str2, c7101i2, i10) { // from class: Vb.s0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f24370b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f24371c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C7101I f24372d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str3 = this.f24370b;
                    String str4 = this.f24371c;
                    C7101I c7101i3 = this.f24372d;
                    C7162u0.m9641a(this.f24369a, str3, str4, c7101i3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
