package p449Vb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p048C4.C0558f;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2942A0;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p389Sb.C5866G1;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9920e;
import p568bc.C9921f;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Vb.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7130e0 {
    /* JADX WARN: Code duplicated, block: B:101:0x0224  */
    /* JADX WARN: Code duplicated, block: B:105:0x0234  */
    /* JADX WARN: Code duplicated, block: B:109:0x0277  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:0x010a  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0110  */
    /* JADX WARN: Code duplicated, block: B:85:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x014b  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
    /* JADX WARN: Code duplicated, block: B:92:0x017f  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fb  */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x00fd, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m9631a(final InterfaceC4280i interfaceC4280i, final String str, final String str2, String str3, Integer num, final String str4, final C7017y c7017y, boolean z10, int i10, boolean z11, boolean z12, final EnumC19326a enumC19326a, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i11, final int i12, final int i13) {
        int i14;
        final Integer num2;
        int i15;
        int i16;
        int i17;
        String str5;
        boolean z13;
        boolean z14;
        C20956E.a aVar;
        C5620q c5620q;
        Object objMo31795A;
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC25623t0 interfaceC25623t0;
        Object objMo31795A2;
        boolean z15;
        C25613q c25613q;
        final int i18;
        final boolean z16;
        final boolean z17;
        final boolean z18;
        final String str6;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(547832536);
        int i19 = i11 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128);
        int i20 = i13 & 8;
        if (i20 != 0) {
            i14 = i19 | 3072;
        } else {
            i14 = i19 | (c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i21 = i13 & 16;
        if (i21 != 0) {
            i15 = i14 | 24576;
            num2 = num;
        } else {
            num2 = num;
            i15 = i14 | (c25613qMo31819i.mo31809O(num2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        }
        int i22 = i15 | (c25613qMo31819i.mo31809O(str4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(c7017y) ? 1048576 : 524288);
        int i23 = i13 & 512;
        if (i23 != 0) {
            i22 |= C16311C.ENCODING_PCM_32BIT;
        } else if ((i11 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i22 |= c25613qMo31819i.mo31813c(z11) ? 536870912 : 268435456;
        }
        int i24 = 1024 & i13;
        if (i24 == 0) {
            if ((i12 & 6) == 0) {
                i16 = i12 | (c25613qMo31819i.mo31813c(z12) ? 4 : 2);
            } else {
                i16 = i12;
            }
            if (c25613qMo31819i.mo31809O(enumC19326a)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            int i25 = i16 | i17;
            if ((i22 & 306783379) != 306783378 && (i25 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.mo31803I();
                str6 = str3;
                z16 = z10;
                i18 = i10;
                z17 = z11;
                z18 = z12;
                c25613q = c25613qMo31819i;
            } else {
                if (i20 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                Integer num3 = i21 == 0 ? num2 : null;
                if (i23 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                if (i24 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                C25519E1 c25519e1 = C5068n.f17227f;
                InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280i, ((C9921f) c25613qMo31819i.mo31835y(c25519e1)).f36232h);
                Integer num4 = num3;
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM5179f, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                String str7 = str5;
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c5620q = C5620q.f19077a;
                c25613qMo31819i.mo31810P(-2067586829);
                objMo31795A = c25613qMo31819i.mo31795A();
                c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1093h(Boolean.FALSE);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                String strM25649a = enumC19326a.m25649a();
                float f10 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36379k;
                C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(c25519e1)).f36232h;
                c25613qMo31819i.mo31810P(-2067575246);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    z15 = false;
                    objMo31795A2 = new C7124b0(interfaceC25623t0, 0);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    z15 = false;
                }
                c25613qMo31819i.m31917Y(z15);
                C5866G1.m8330a(null, str4, null, f10, c8364g, false, strM25649a, c7017y, null, null, 0, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, ((i22 >> 12) & 112) | ((i22 << 3) & 29360128), 48, 1829);
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(-2067572645);
                if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                    i18 = i10;
                    C2942A0.m4779a(C23398c.m29691a(i18, c25613q, 6), null, c5620q.mo8226a(C5589f1.m8203n(InterfaceC4280i.a.f14547a, C7132f0.f24222c), InterfaceC4274c.a.f14524e), null, null, 0.0f, null, c25613q, 56, 120);
                } else {
                    i18 = i10;
                }
                c25613q.m31917Y(false);
                c25613q.mo31810P(-2067562123);
                if (c1852h != null) {
                    c1852h.invoke(c5620q.m8229b(), c25613q, 48);
                    Unit unit = Unit.f64582a;
                }
                c25613q.m31917Y(false);
                boolean z19 = z13;
                boolean z20 = z14;
                z16 = z10;
                C9920e.m14195b(z16, C1853i.m3073c(235192256, true, new C7128d0(num4, z19, str, str2, z20, str7), c25613q), c25613q, 54, 0);
                c25613q.m31917Y(true);
                num2 = num4;
                z17 = z19;
                z18 = z20;
                str6 = str7;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.c0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        int iM16738m2 = C13017o.m16738m(i12);
                        C1852h c1852h2 = c1852h;
                        int i26 = i13;
                        C7130e0.m9631a(interfaceC4280i, str, str2, str6, num2, str4, c7017y, z16, i18, z17, z18, enumC19326a, c1852h2, (InterfaceC25604n) obj, iM16738m, iM16738m2, i26);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i16 = C13449BR.showMoreOptionsButton;
        if (c25613qMo31819i.mo31809O(enumC19326a)) {
            i17 = 32;
        } else {
            i17 = 16;
        }
        int i26 = i16 | i17;
        if ((i22 & 306783379) != 306783378) {
            if (i20 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i21 == 0) {
            }
            if (i23 != 0) {
                z13 = false;
            } else {
                z13 = z11;
            }
            if (i24 != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            C25519E1 c25519e2 = C5068n.f17227f;
            InterfaceC4280i interfaceC4280iM5179f2 = C3300f.m5179f(interfaceC4280i, ((C9921f) c25613qMo31819i.mo31835y(c25519e2)).f36232h);
            Integer num5 = num3;
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM5179f2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            String str8 = str5;
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(-2067586829);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            String strM25649a2 = enumC19326a.m25649a();
            float f11 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36379k;
            C8364g c8364g2 = ((C9921f) c25613qMo31819i.mo31835y(c25519e2)).f36232h;
            c25613qMo31819i.mo31810P(-2067575246);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                z15 = false;
                objMo31795A2 = new C7124b0(interfaceC25623t0, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                z15 = false;
            }
            c25613qMo31819i.m31917Y(z15);
            C5866G1.m8330a(null, str4, null, f11, c8364g2, false, strM25649a2, c7017y, null, null, 0, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, ((i22 >> 12) & 112) | ((i22 << 3) & 29360128), 48, 1829);
            c25613q = c25613qMo31819i;
            c25613q.mo31810P(-2067572645);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                i18 = i10;
                C2942A0.m4779a(C23398c.m29691a(i18, c25613q, 6), null, c5620q.mo8226a(C5589f1.m8203n(InterfaceC4280i.a.f14547a, C7132f0.f24222c), InterfaceC4274c.a.f14524e), null, null, 0.0f, null, c25613q, 56, 120);
            } else {
                i18 = i10;
            }
            c25613q.m31917Y(false);
            c25613q.mo31810P(-2067562123);
            if (c1852h != null) {
                c1852h.invoke(c5620q.m8229b(), c25613q, 48);
                Unit unit2 = Unit.f64582a;
            }
            c25613q.m31917Y(false);
            boolean z110 = z13;
            boolean z21 = z14;
            z16 = z10;
            C9920e.m14195b(z16, C1853i.m3073c(235192256, true, new C7128d0(num5, z110, str, str2, z21, str8), c25613q), c25613q, 54, 0);
            c25613q.m31917Y(true);
            num2 = num5;
            z17 = z110;
            z18 = z21;
            str6 = str8;
        } else {
            if (i20 != 0) {
                str5 = null;
            } else {
                str5 = str3;
            }
            if (i21 == 0) {
            }
            if (i23 != 0) {
                z13 = false;
            } else {
                z13 = z11;
            }
            if (i24 != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            C25519E1 c25519e3 = C5068n.f17227f;
            InterfaceC4280i interfaceC4280iM5179f3 = C3300f.m5179f(interfaceC4280i, ((C9921f) c25613qMo31819i.mo31835y(c25519e3)).f36232h);
            Integer num6 = num3;
            InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM5179f3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            String str9 = str5;
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(-2067586829);
            objMo31795A = c25613qMo31819i.mo31795A();
            c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            String strM25649a3 = enumC19326a.m25649a();
            float f12 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36379k;
            C8364g c8364g3 = ((C9921f) c25613qMo31819i.mo31835y(c25519e3)).f36232h;
            c25613qMo31819i.mo31810P(-2067575246);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                z15 = false;
                objMo31795A2 = new C7124b0(interfaceC25623t0, 0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                z15 = false;
            }
            c25613qMo31819i.m31917Y(z15);
            C5866G1.m8330a(null, str4, null, f12, c8364g3, false, strM25649a3, c7017y, null, null, 0, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, ((i22 >> 12) & 112) | ((i22 << 3) & 29360128), 48, 1829);
            c25613q = c25613qMo31819i;
            c25613q.mo31810P(-2067572645);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                i18 = i10;
                C2942A0.m4779a(C23398c.m29691a(i18, c25613q, 6), null, c5620q.mo8226a(C5589f1.m8203n(InterfaceC4280i.a.f14547a, C7132f0.f24222c), InterfaceC4274c.a.f14524e), null, null, 0.0f, null, c25613q, 56, 120);
            } else {
                i18 = i10;
            }
            c25613q.m31917Y(false);
            c25613q.mo31810P(-2067562123);
            if (c1852h != null) {
                c1852h.invoke(c5620q.m8229b(), c25613q, 48);
                Unit unit3 = Unit.f64582a;
            }
            c25613q.m31917Y(false);
            boolean z111 = z13;
            boolean z22 = z14;
            z16 = z10;
            C9920e.m14195b(z16, C1853i.m3073c(235192256, true, new C7128d0(num6, z111, str, str2, z22, str9), c25613q), c25613q, 54, 0);
            c25613q.m31917Y(true);
            num2 = num6;
            z17 = z111;
            z18 = z22;
            str6 = str9;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.c0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int iM16738m2 = C13017o.m16738m(i12);
                    C1852h c1852h2 = c1852h;
                    int i27 = i13;
                    C7130e0.m9631a(interfaceC4280i, str, str2, str6, num2, str4, c7017y, z16, i18, z17, z18, enumC19326a, c1852h2, (InterfaceC25604n) obj, iM16738m, iM16738m2, i27);
                    return Unit.f64582a;
                }
            };
        }
    }
}
