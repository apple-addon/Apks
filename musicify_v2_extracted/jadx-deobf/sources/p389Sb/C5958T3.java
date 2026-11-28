package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p089E1.C0953M;
import p195J3.C2533x;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23880C1;
import p920w0.C23995S5;
import p920w0.C24132k6;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.T3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5958T3 {
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x018f  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m8364a(final InterfaceC4280i interfaceC4280i, final String title, final boolean z10, boolean z11, C20704w c20704w, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        boolean z12;
        int i12;
        C20704w c20704w2;
        int i13;
        int i14;
        boolean z13;
        C20704w c20704w3;
        C20956E.a aVar;
        InterfaceC4280i interfaceC4280iM8194e;
        C25519E1 c25519e1;
        C20704w c20704w4;
        final C20704w c20704w5;
        final boolean z14;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(title, "title");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(177276463);
        int i15 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(title) ? 32 : 16);
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                z12 = z11;
                i15 |= c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i12 = i11 & 16;
            if (i12 != 0) {
                i14 = i15 | 24576;
                c20704w2 = c20704w;
            } else {
                c20704w2 = c20704w;
                if (c25613qMo31819i.mo31809O(c20704w2)) {
                    i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i14 = i15 | i13;
            }
            if ((i14 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                if (i16 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                if (i12 != 0) {
                    c20704w3 = null;
                } else {
                    c20704w3 = c20704w2;
                }
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
                InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
                InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(440027497);
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                c25613qMo31819i.mo31810P(1034273980);
                float fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.top_level_page_title_top_margin);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(-1091912866);
                float fM1665f2 = C0953M.m1665f(c25613qMo31819i, R.dimen.top_level_page_title_bottom_margin);
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8152j(aVar2, 0.0f, fM1665f, 0.0f, fM1665f2, 5), 1.0f);
                if (C5054I.m7345a(c25613qMo31819i)) {
                    interfaceC4280iM8194e = C5589f1.m8195f(interfaceC4280iM8194e, C24132k6.f81136a);
                }
                c25613qMo31819i.m31917Y(false);
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18978g, InterfaceC4274c.a.f14530k, c25613qMo31819i, 54);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar2, "new_header", c25613qMo31819i);
                C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
                c25519e1 = C5068n.f17225d;
                c20704w4 = c20704w3;
                C23995S5.m30325b(title, interfaceC4280iM19296b, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, (i14 >> 3) & 14, 0, 131064);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.mo31810P(520506285);
                if (z13) {
                    C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w4), C6067i0.f20460a, c25613qMo31819i, 56);
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.mo31810P(440056281);
                if (z10) {
                    C23880C1.m30274a(null, C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36169I, c25613qMo31819i, 0, 1);
                }
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(true);
                c20704w5 = c20704w4;
                z14 = z13;
            } else {
                c25613qMo31819i.mo31803I();
                z14 = z12;
                c20704w5 = c20704w2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.S3
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C20704w c20704w6 = c20704w5;
                        C5958T3.m8364a(interfaceC4280i, title, z10, z14, c20704w6, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 |= 3072;
        z12 = z11;
        i12 = i11 & 16;
        if (i12 != 0) {
            i14 = i15 | 24576;
            c20704w2 = c20704w;
        } else {
            c20704w2 = c20704w;
            if (c25613qMo31819i.mo31809O(c20704w2)) {
                i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i14 = i15 | i13;
        }
        if ((i14 & 9363) == 9362) {
            if (i16 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            if (i12 != 0) {
                c20704w3 = null;
            } else {
                c20704w3 = c20704w2;
            }
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a2, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar2);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(440027497);
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(1034273980);
            float fM1665f3 = C0953M.m1665f(c25613qMo31819i, R.dimen.top_level_page_title_top_margin);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1091912866);
            float fM1665f4 = C0953M.m1665f(c25613qMo31819i, R.dimen.top_level_page_title_bottom_margin);
            c25613qMo31819i.m31917Y(false);
            interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8152j(aVar3, 0.0f, fM1665f3, 0.0f, fM1665f4, 5), 1.0f);
            if (C5054I.m7345a(c25613qMo31819i)) {
                interfaceC4280iM8194e = C5589f1.m8195f(interfaceC4280iM8194e, C24132k6.f81136a);
            }
            c25613qMo31819i.m31917Y(false);
            C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(C5584e.f18978g, InterfaceC4274c.a.f14530k, c25613qMo31819i, 54);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a2, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar2, c25613qMo31819i);
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar2, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM19296b2 = ExtensionsKt.m19296b(aVar3, "new_header", c25613qMo31819i);
            C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
            c25519e1 = C5068n.f17225d;
            c20704w4 = c20704w3;
            C23995S5.m30325b(title, interfaceC4280iM19296b2, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, c25613qMo31819i, (i14 >> 3) & 14, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(520506285);
            if (z13) {
                C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w4), C6067i0.f20460a, c25613qMo31819i, 56);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(440056281);
            if (z10) {
                C23880C1.m30274a(null, C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36169I, c25613qMo31819i, 0, 1);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            c20704w5 = c20704w4;
            z14 = z13;
        } else {
            if (i16 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            if (i12 != 0) {
                c20704w3 = null;
            } else {
                c20704w3 = c20704w2;
            }
            C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar3 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a3, cVar3, c25613qMo31819i);
            InterfaceC21000g.a.e eVar3 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T5, eVar3, c25613qMo31819i);
            Integer numValueOf3 = Integer.valueOf(iHashCode5);
            InterfaceC21000g.a.b bVar3 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf3, bVar3);
            InterfaceC21000g.a.C26255a c26255a3 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a3);
            InterfaceC21000g.a.d dVar3 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c5, dVar3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(440027497);
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(1034273980);
            float fM1665f5 = C0953M.m1665f(c25613qMo31819i, R.dimen.top_level_page_title_top_margin);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1091912866);
            float fM1665f6 = C0953M.m1665f(c25613qMo31819i, R.dimen.top_level_page_title_bottom_margin);
            c25613qMo31819i.m31917Y(false);
            interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8152j(aVar4, 0.0f, fM1665f5, 0.0f, fM1665f6, 5), 1.0f);
            if (C5054I.m7345a(c25613qMo31819i)) {
                interfaceC4280iM8194e = C5589f1.m8195f(interfaceC4280iM8194e, C24132k6.f81136a);
            }
            c25613qMo31819i.m31917Y(false);
            C5574a1 c5574a1M8172a3 = C5569Y0.m8172a(C5584e.f18978g, InterfaceC4274c.a.f14530k, c25613qMo31819i, 54);
            int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a3, cVar3, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T6, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode6, c25613qMo31819i, bVar3, c25613qMo31819i, c26255a3);
            C25528H1.m31692c(interfaceC4280iM6435c6, dVar3, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM19296b3 = ExtensionsKt.m19296b(aVar4, "new_header", c25613qMo31819i);
            C25665X c25665xM24823d3 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
            c25519e1 = C5068n.f17225d;
            c20704w4 = c20704w3;
            C23995S5.m30325b(title, interfaceC4280iM19296b3, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d3, c25613qMo31819i, (i14 >> 3) & 14, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(520506285);
            if (z13) {
                C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w4), C6067i0.f20460a, c25613qMo31819i, 56);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(440056281);
            if (z10) {
                C23880C1.m30274a(null, C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36169I, c25613qMo31819i, 0, 1);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            c20704w5 = c20704w4;
            z14 = z13;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.S3
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C20704w c20704w6 = c20704w5;
                    C5958T3.m8364a(interfaceC4280i, title, z10, z14, c20704w6, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
