package p651g3;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p064Ck.C0654B;
import p151H0.C1852h;
import p292Nj.C4060K;
import p480X2.C7599b;
import p480X2.InterfaceC7616s;
import p520Z2.C8162v0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: g3.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18650j {
    /* JADX INFO: renamed from: a */
    public static final void m24782a(InterfaceC7616s interfaceC7616s, int i10, int i11, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-474572032);
        int i17 = i13 & 1;
        if (i17 != 0) {
            i14 = i12 | 6;
        } else {
            i14 = (c25613qMo31819i.mo31809O(interfaceC7616s) ? 4 : 2) | i12;
        }
        int i18 = i13 & 2;
        if (i18 != 0) {
            i15 = i14 | 48;
        } else {
            i15 = i14 | (c25613qMo31819i.mo31815e(i10) ? 32 : 16);
        }
        int i19 = i13 & 4;
        if (i19 != 0) {
            i16 = i15 | C13449BR.showDescription;
        } else {
            i16 = i15 | (c25613qMo31819i.mo31815e(i11) ? 256 : 128);
        }
        if ((i16 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i17 != 0) {
                interfaceC7616s = InterfaceC7616s.a.f25880a;
            }
            if (i18 != 0) {
                i10 = 0;
            }
            if (i19 != 0) {
                i11 = 0;
            }
            c25613qMo31819i.mo31836z(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C18649i.f60124a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
            c25613qMo31819i.mo31836z(-683746039);
            c25613qMo31819i.mo31836z(-548224868);
            if (!(c25613qMo31819i.f88055a instanceof C7599b)) {
                C4060K.m6155g();
                throw null;
            }
            c25613qMo31819i.mo31822l();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(interfaceC21222a);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC7616s, new C0654B(1), c25613qMo31819i);
            C25528H1.m31692c(new C18641a.a(i11), new C8162v0(1, (byte) 0), c25613qMo31819i);
            C25528H1.m31692c(new C18641a.b(i10), new C18647g(0), c25613qMo31819i);
            c1852h.invoke(C18652l.f60125a, c25613qMo31819i, 54);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
        }
        final InterfaceC7616s interfaceC7616s2 = interfaceC7616s;
        final int i20 = i10;
        final int i21 = i11;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i20, i21, c1852h, i12, i13) { // from class: g3.h

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f60120b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f60121c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C1852h f60122d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f60123e;

                {
                    this.f60123e = i13;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(3073);
                    C1852h c1852h2 = this.f60122d;
                    int i22 = this.f60123e;
                    C18650j.m24782a(this.f60119a, this.f60120b, this.f60121c, c1852h2, (InterfaceC25604n) obj, iM16738m, i22);
                    return Unit.f64582a;
                }
            };
        }
    }
}
