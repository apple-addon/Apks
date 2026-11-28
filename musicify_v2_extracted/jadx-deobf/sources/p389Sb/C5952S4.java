package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p195J3.C2533x;
import p212K.C2980U;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5625r1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.S4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5952S4 {
    /* JADX INFO: renamed from: a */
    public static final void m8363a(InterfaceC4280i interfaceC4280i, final String title, String str, final boolean z10, boolean z11, boolean z12, boolean z13, final InterfaceC21222a interfaceC21222a, C1852h c1852h, C1852h c1852h2, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        final String str2;
        boolean z14;
        C1852h c1852h3;
        C25613q c25613q;
        C25519E1 c25519e1;
        final C1852h c1852h4;
        final boolean z15;
        final boolean z16;
        final boolean z17;
        final InterfaceC4280i interfaceC4280i3;
        final C1852h c1852h5;
        C19981l.m26525g(title, "title");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1752148485);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2);
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(title) ? 32 : 16;
        }
        int i14 = i12;
        int i15 = 4 & i11;
        if (i15 != 0) {
            i14 |= C13449BR.showDescription;
            str2 = str;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            str2 = str;
            i14 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i10 & 3072) == 0) {
            i14 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i16 = i11 & 32;
        if (i16 != 0) {
            i14 |= 196608;
            z14 = z12;
        } else {
            z14 = z12;
            if ((i10 & 196608) == 0) {
                i14 |= c25613qMo31819i.mo31813c(z14) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
        }
        if ((i10 & 12582912) == 0) {
            i14 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 8388608 : 4194304;
        }
        int i17 = 256 & i11;
        if (i17 != 0) {
            i14 |= 100663296;
            c1852h3 = c1852h;
        } else {
            c1852h3 = c1852h;
            if ((i10 & 100663296) == 0) {
                i14 |= c25613qMo31819i.mo31797C(c1852h3) ? 67108864 : 33554432;
            }
        }
        int i18 = i11 & 512;
        if (i18 != 0) {
            i14 |= C16311C.ENCODING_PCM_32BIT;
        } else if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i14 |= c25613qMo31819i.mo31797C(c1852h2) ? 536870912 : 268435456;
        }
        int i19 = i14;
        if ((i19 & 306250899) == 306250898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            z15 = z11;
            z17 = z13;
            z16 = z14;
            c25613q = c25613qMo31819i;
            c1852h5 = c1852h3;
            interfaceC4280i3 = interfaceC4280i2;
            c1852h4 = c1852h2;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280i4 = i13 != 0 ? aVar : interfaceC4280i2;
            String str3 = i15 != 0 ? null : str2;
            boolean z18 = (i11 & 16) != 0 ? false : z11;
            boolean z19 = i16 != 0 ? false : z14;
            boolean z20 = (i11 & 64) != 0 ? false : z13;
            C1852h c1852h6 = i17 != 0 ? null : c1852h3;
            C1852h c1852h7 = i18 != 0 ? null : c1852h2;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5033b.m7328d(C5589f1.m8197h(C5589f1.m8211v(C5589f1.m8194e(interfaceC4280i4, 1.0f), null, 3), C0953M.m1665f(c25613qMo31819i, R.dimen.preference_view_height), 0.0f, 2), z10 ? 1.0f : 0.38f).mo6436d1(interfaceC21222a == null ? aVar : C2980U.m4801c(aVar, z10, null, null, interfaceC21222a, 14)), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_vertical_padding));
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1397245138);
            if (c1852h6 != null) {
                c1852h6.invoke(c25613qMo31819i, Integer.valueOf((i19 >> 24) & 14));
                C0953M.m1662c(C5589f1.m8208s(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = new C5642x0(1.0f, true).mo6436d1(new C5625r1());
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            C1852h c1852h8 = c1852h7;
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36258l.m24823d(c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar, "basic_preference", c25613qMo31819i);
            C25519E1 c25519e3 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i4;
            C1852h c1852h9 = c1852h6;
            C23995S5.m30325b(title, interfaceC4280iM19296b, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, (i19 >> 3) & 14, 0, 131064);
            c25613q = c25613qMo31819i;
            c25613q.mo31810P(-1131891232);
            if (str3 == null) {
                str2 = str3;
                c25519e1 = c25519e3;
            } else {
                C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(c25613q, R.dimen.smaller_margin_4)), c25613q);
                c25519e1 = c25519e3;
                String str4 = str3;
                C23995S5.m30325b(str4, ExtensionsKt.m19296b(aVar, "preference_summary", c25613q), ((C9916a) c25613q.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(c25519e2)).f36269w.m24823d(c25613q), c25613q, 0, 0, 131064);
                str2 = str4;
                Unit unit = Unit.f64582a;
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
            c25613q.mo31810P(-1397209848);
            if (z19) {
                C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_arrow_outward_28, c25613q, 54), null, null, ((C9916a) c25613q.mo31835y(c25519e1)).f36170J, c25613q, 48, 4);
            }
            c25613q.m31917Y(false);
            c25613q.mo31810P(-1397195534);
            if (c1852h8 != null) {
                c1852h8.invoke(c25613q, Integer.valueOf((i19 >> 27) & 14));
            }
            c25613q.m31917Y(false);
            c25613q.m31917Y(true);
            c1852h4 = c1852h8;
            z15 = z18;
            z16 = z19;
            z17 = z20;
            interfaceC4280i3 = interfaceC4280i5;
            c1852h5 = c1852h9;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.R4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h10 = c1852h4;
                    C5952S4.m8363a(interfaceC4280i3, title, str2, z10, z15, z16, z17, interfaceC21222a, c1852h5, c1852h10, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
