package p651g3;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p151H0.C1852h;
import p292Nj.C4060K;
import p480X2.C7599b;
import p480X2.InterfaceC7616s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: g3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18646f {
    /* JADX INFO: renamed from: a */
    public static final void m24781a(InterfaceC7616s interfaceC7616s, C18641a c18641a, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(227045628);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c25613qMo31819i.mo31809O(interfaceC7616s) ? 4 : 2) | i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i13 = i12 | 48;
        } else {
            i13 = i12 | (c25613qMo31819i.mo31809O(c18641a) ? 32 : 16);
        }
        if ((i13 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i14 != 0) {
                interfaceC7616s = InterfaceC7616s.a.f25880a;
            }
            if (i15 != 0) {
                c18641a = C18641a.f60101c;
            }
            c25613qMo31819i.mo31836z(1849434622);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C18645e.f60117a;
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
            C25528H1.m31692c(interfaceC7616s, new C18642b(0), c25613qMo31819i);
            C25528H1.m31692c(c18641a, new C18643c(0), c25613qMo31819i);
            c1852h.invoke(c25613qMo31819i, 6);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
        }
        final InterfaceC7616s interfaceC7616s2 = interfaceC7616s;
        final C18641a c18641a2 = c18641a;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c18641a2, c1852h, i10, i11) { // from class: g3.d

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C18641a f60114b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C1852h f60115c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f60116d;

                {
                    this.f60116d = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(385);
                    C1852h c1852h2 = this.f60115c;
                    int i16 = this.f60116d;
                    C18646f.m24781a(this.f60113a, this.f60114b, c1852h2, (InterfaceC25604n) obj, iM16738m, i16);
                    return Unit.f64582a;
                }
            };
        }
    }
}
