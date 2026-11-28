package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C2980U;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23955N;
import p920w0.C23995S5;
import p920w0.C23996T;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19856y1 {
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x017e  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x019d  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:75:0x0270  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m26331a(final String sectionHeader, InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, final C1852h c1852h, final C8364g c8364g, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC21222a interfaceC21222a2;
        int i13;
        InterfaceC4280i interfaceC4280i2;
        int i14;
        InterfaceC21222a interfaceC21222a3;
        InterfaceC4280i.a aVar;
        C20956E.a aVar2;
        C5620q c5620q;
        C25519E1 c25519e1;
        C25519E1 c25519e2;
        InterfaceC21222a interfaceC21222a4;
        C25613q c25613q;
        boolean zMo31809O;
        Object objMo31795A;
        boolean z10;
        C25519E1 c25519e3;
        C25613q c25613q2;
        final InterfaceC21222a interfaceC21222a5;
        final InterfaceC4280i interfaceC4280i3;
        C25550S0 c25550s0M31919a0;
        int i15;
        int i16;
        C19981l.m26525g(sectionHeader, "sectionHeader");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(296744814);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(sectionHeader) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC21222a2 = interfaceC21222a;
                i12 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    interfaceC4280i2 = interfaceC4280i;
                    if (c25613qMo31819i.mo31809O(interfaceC4280i2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i10 & 3072) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                if ((i10 & 24576) != 0) {
                    if (c25613qMo31819i.mo31809O(c8364g)) {
                        i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i15;
                }
                if ((i12 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                    if (i17 != 0) {
                        interfaceC21222a3 = null;
                    } else {
                        interfaceC21222a3 = interfaceC21222a2;
                    }
                    aVar = InterfaceC4280i.a.f14547a;
                    if (i13 != 0) {
                        interfaceC4280i2 = aVar;
                    }
                    InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5550O0.m8152j(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C19859z1.f64192a, 0.0f, 2), 0.0f, C19859z1.f64193b, 0.0f, C19859z1.f64194c, 5), C19859z1.f64195d, 0.0f, 2);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                    int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar2 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c5620q = C5620q.f19077a;
                    InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14523d);
                    c25519e1 = C5068n.f17225d;
                    long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
                    c25519e2 = C5068n.f17226e;
                    interfaceC21222a4 = interfaceC21222a3;
                    InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                    int i18 = i12;
                    C23995S5.m30325b(sectionHeader, interfaceC4280iMo8226a, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36260n.m24823d(c25613qMo31819i), c25613qMo31819i, i12 & 14, 24576, 114680);
                    c25613q = c25613qMo31819i;
                    c25613q.mo31810P(2121296481);
                    if (interfaceC21222a4 == null) {
                        c25519e3 = c25519e1;
                        z10 = false;
                    } else {
                        InterfaceC4280i interfaceC4280iMo8226a2 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14525f);
                        c25613q.mo31810P(-538419796);
                        zMo31809O = c25613q.mo31809O(interfaceC21222a4);
                        objMo31795A = c25613q.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C19847v1(0, interfaceC21222a4);
                            c25613q.mo31830t(objMo31795A);
                        }
                        z10 = false;
                        c25613q.m31917Y(false);
                        InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iMo8226a2, false, null, null, (InterfaceC21222a) objMo31795A, 15);
                        c25519e3 = c25519e1;
                        C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.clear), interfaceC4280iM4801c, ((C9916a) c25613q.mo31835y(c25519e3)).f36198h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(c25519e2)).f36266t.m24823d(c25613q), c25613q, 0, 0, 131064);
                        c25613q = c25613q;
                    }
                    c25613q.m31917Y(z10);
                    c25613q.m31917Y(true);
                    C23996T.m30327a(ExtensionsKt.m19296b(C5589f1.m8194e(C5589f1.m8199j(), 1.0f).mo6436d1(interfaceC4280i4), "concert_hub_location_section", c25613q), c8364g, new C23955N(((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y), null, null, C1853i.m3073c(-1014065440, true, new C19853x1(c1852h), c25613q), c25613q, ((i18 >> 9) & 112) | 196608, 24);
                    c25613q2 = c25613q;
                    interfaceC21222a5 = interfaceC21222a4;
                    interfaceC4280i3 = interfaceC4280i4;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21222a5 = interfaceC21222a2;
                    interfaceC4280i3 = interfaceC4280i2;
                    c25613q2 = c25613qMo31819i;
                }
                c25550s0M31919a0 = c25613q2.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.w1
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h2 = c1852h;
                            C8364g c8364g2 = c8364g;
                            C19856y1.m26331a(sectionHeader, interfaceC21222a5, interfaceC4280i3, c1852h2, c8364g2, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= C13449BR.showDescription;
            interfaceC4280i2 = interfaceC4280i;
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            if ((i10 & 24576) != 0) {
                if (c25613qMo31819i.mo31809O(c8364g)) {
                    i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i15;
            }
            if ((i12 & 9363) == 9362) {
                if (i17 != 0) {
                    interfaceC21222a3 = null;
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                aVar = InterfaceC4280i.a.f14547a;
                if (i13 != 0) {
                    interfaceC4280i2 = aVar;
                }
                InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(C5550O0.m8152j(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C19859z1.f64192a, 0.0f, 2), 0.0f, C19859z1.f64193b, 0.0f, C19859z1.f64194c, 5), C19859z1.f64195d, 0.0f, 2);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h2, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c5620q = C5620q.f19077a;
                InterfaceC4280i interfaceC4280iMo8226a3 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14523d);
                c25519e1 = C5068n.f17225d;
                long j11 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
                c25519e2 = C5068n.f17226e;
                interfaceC21222a4 = interfaceC21222a3;
                InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
                int i19 = i12;
                C23995S5.m30325b(sectionHeader, interfaceC4280iMo8226a3, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36260n.m24823d(c25613qMo31819i), c25613qMo31819i, i12 & 14, 24576, 114680);
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(2121296481);
                if (interfaceC21222a4 == null) {
                    c25519e3 = c25519e1;
                    z10 = false;
                } else {
                    InterfaceC4280i interfaceC4280iMo8226a4 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14525f);
                    c25613q.mo31810P(-538419796);
                    zMo31809O = c25613q.mo31809O(interfaceC21222a4);
                    objMo31795A = c25613q.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C19847v1(0, interfaceC21222a4);
                        c25613q.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C19847v1(0, interfaceC21222a4);
                        c25613q.mo31830t(objMo31795A);
                    }
                    z10 = false;
                    c25613q.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM4801c2 = C2980U.m4801c(interfaceC4280iMo8226a4, false, null, null, (InterfaceC21222a) objMo31795A, 15);
                    c25519e3 = c25519e1;
                    C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.clear), interfaceC4280iM4801c2, ((C9916a) c25613q.mo31835y(c25519e3)).f36198h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(c25519e2)).f36266t.m24823d(c25613q), c25613q, 0, 0, 131064);
                    c25613q = c25613q;
                }
                c25613q.m31917Y(z10);
                c25613q.m31917Y(true);
                C23996T.m30327a(ExtensionsKt.m19296b(C5589f1.m8194e(C5589f1.m8199j(), 1.0f).mo6436d1(interfaceC4280i5), "concert_hub_location_section", c25613q), c8364g, new C23955N(((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y), null, null, C1853i.m3073c(-1014065440, true, new C19853x1(c1852h), c25613q), c25613q, ((i19 >> 9) & 112) | 196608, 24);
                c25613q2 = c25613q;
                interfaceC21222a5 = interfaceC21222a4;
                interfaceC4280i3 = interfaceC4280i5;
            } else {
                if (i17 != 0) {
                    interfaceC21222a3 = null;
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                aVar = InterfaceC4280i.a.f14547a;
                if (i13 != 0) {
                    interfaceC4280i2 = aVar;
                }
                InterfaceC4280i interfaceC4280iM8150h3 = C5550O0.m8150h(C5550O0.m8152j(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C19859z1.f64192a, 0.0f, 2), 0.0f, C19859z1.f64193b, 0.0f, C19859z1.f64194c, 5), C19859z1.f64195d, 0.0f, 2);
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8150h3, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c5620q = C5620q.f19077a;
                InterfaceC4280i interfaceC4280iMo8226a5 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14523d);
                c25519e1 = C5068n.f17225d;
                long j12 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
                c25519e2 = C5068n.f17226e;
                interfaceC21222a4 = interfaceC21222a3;
                InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
                int i110 = i12;
                C23995S5.m30325b(sectionHeader, interfaceC4280iMo8226a5, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36260n.m24823d(c25613qMo31819i), c25613qMo31819i, i12 & 14, 24576, 114680);
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(2121296481);
                if (interfaceC21222a4 == null) {
                    c25519e3 = c25519e1;
                    z10 = false;
                } else {
                    InterfaceC4280i interfaceC4280iMo8226a6 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14525f);
                    c25613q.mo31810P(-538419796);
                    zMo31809O = c25613q.mo31809O(interfaceC21222a4);
                    objMo31795A = c25613q.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C19847v1(0, interfaceC21222a4);
                        c25613q.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C19847v1(0, interfaceC21222a4);
                        c25613q.mo31830t(objMo31795A);
                    }
                    z10 = false;
                    c25613q.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM4801c3 = C2980U.m4801c(interfaceC4280iMo8226a6, false, null, null, (InterfaceC21222a) objMo31795A, 15);
                    c25519e3 = c25519e1;
                    C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.clear), interfaceC4280iM4801c3, ((C9916a) c25613q.mo31835y(c25519e3)).f36198h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(c25519e2)).f36266t.m24823d(c25613q), c25613q, 0, 0, 131064);
                    c25613q = c25613q;
                }
                c25613q.m31917Y(z10);
                c25613q.m31917Y(true);
                C23996T.m30327a(ExtensionsKt.m19296b(C5589f1.m8194e(C5589f1.m8199j(), 1.0f).mo6436d1(interfaceC4280i6), "concert_hub_location_section", c25613q), c8364g, new C23955N(((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y), null, null, C1853i.m3073c(-1014065440, true, new C19853x1(c1852h), c25613q), c25613q, ((i110 >> 9) & 112) | 196608, 24);
                c25613q2 = c25613q;
                interfaceC21222a5 = interfaceC21222a4;
                interfaceC4280i3 = interfaceC4280i6;
            }
            c25550s0M31919a0 = c25613q2.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.w1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        C8364g c8364g2 = c8364g;
                        C19856y1.m26331a(sectionHeader, interfaceC21222a5, interfaceC4280i3, c1852h2, c8364g2, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC21222a2 = interfaceC21222a;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                if (c25613qMo31819i.mo31809O(interfaceC4280i2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            if ((i10 & 24576) != 0) {
                if (c25613qMo31819i.mo31809O(c8364g)) {
                    i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i15;
            }
            if ((i12 & 9363) == 9362) {
                if (i17 != 0) {
                    interfaceC21222a3 = null;
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                aVar = InterfaceC4280i.a.f14547a;
                if (i13 != 0) {
                    interfaceC4280i2 = aVar;
                }
                InterfaceC4280i interfaceC4280iM8150h4 = C5550O0.m8150h(C5550O0.m8152j(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C19859z1.f64192a, 0.0f, 2), 0.0f, C19859z1.f64193b, 0.0f, C19859z1.f64194c, 5), C19859z1.f64195d, 0.0f, 2);
                InterfaceC20508a0 interfaceC20508a0M8225d4 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8150h4, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d4, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T4, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode4), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c4, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c5620q = C5620q.f19077a;
                InterfaceC4280i interfaceC4280iMo8226a7 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14523d);
                c25519e1 = C5068n.f17225d;
                long j13 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
                c25519e2 = C5068n.f17226e;
                interfaceC21222a4 = interfaceC21222a3;
                InterfaceC4280i interfaceC4280i7 = interfaceC4280i2;
                int i111 = i12;
                C23995S5.m30325b(sectionHeader, interfaceC4280iMo8226a7, j13, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36260n.m24823d(c25613qMo31819i), c25613qMo31819i, i12 & 14, 24576, 114680);
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(2121296481);
                if (interfaceC21222a4 == null) {
                    c25519e3 = c25519e1;
                    z10 = false;
                } else {
                    InterfaceC4280i interfaceC4280iMo8226a8 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14525f);
                    c25613q.mo31810P(-538419796);
                    zMo31809O = c25613q.mo31809O(interfaceC21222a4);
                    objMo31795A = c25613q.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C19847v1(0, interfaceC21222a4);
                        c25613q.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C19847v1(0, interfaceC21222a4);
                        c25613q.mo31830t(objMo31795A);
                    }
                    z10 = false;
                    c25613q.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM4801c4 = C2980U.m4801c(interfaceC4280iMo8226a8, false, null, null, (InterfaceC21222a) objMo31795A, 15);
                    c25519e3 = c25519e1;
                    C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.clear), interfaceC4280iM4801c4, ((C9916a) c25613q.mo31835y(c25519e3)).f36198h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(c25519e2)).f36266t.m24823d(c25613q), c25613q, 0, 0, 131064);
                    c25613q = c25613q;
                }
                c25613q.m31917Y(z10);
                c25613q.m31917Y(true);
                C23996T.m30327a(ExtensionsKt.m19296b(C5589f1.m8194e(C5589f1.m8199j(), 1.0f).mo6436d1(interfaceC4280i7), "concert_hub_location_section", c25613q), c8364g, new C23955N(((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y), null, null, C1853i.m3073c(-1014065440, true, new C19853x1(c1852h), c25613q), c25613q, ((i111 >> 9) & 112) | 196608, 24);
                c25613q2 = c25613q;
                interfaceC21222a5 = interfaceC21222a4;
                interfaceC4280i3 = interfaceC4280i7;
            } else {
                if (i17 != 0) {
                    interfaceC21222a3 = null;
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                aVar = InterfaceC4280i.a.f14547a;
                if (i13 != 0) {
                    interfaceC4280i2 = aVar;
                }
                InterfaceC4280i interfaceC4280iM8150h5 = C5550O0.m8150h(C5550O0.m8152j(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C19859z1.f64192a, 0.0f, 2), 0.0f, C19859z1.f64193b, 0.0f, C19859z1.f64194c, 5), C19859z1.f64195d, 0.0f, 2);
                InterfaceC20508a0 interfaceC20508a0M8225d5 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM8150h5, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d5, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T5, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode5), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c5, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c5620q = C5620q.f19077a;
                InterfaceC4280i interfaceC4280iMo8226a9 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14523d);
                c25519e1 = C5068n.f17225d;
                long j14 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
                c25519e2 = C5068n.f17226e;
                interfaceC21222a4 = interfaceC21222a3;
                InterfaceC4280i interfaceC4280i8 = interfaceC4280i2;
                int i112 = i12;
                C23995S5.m30325b(sectionHeader, interfaceC4280iMo8226a9, j14, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36260n.m24823d(c25613qMo31819i), c25613qMo31819i, i12 & 14, 24576, 114680);
                c25613q = c25613qMo31819i;
                c25613q.mo31810P(2121296481);
                if (interfaceC21222a4 == null) {
                    c25519e3 = c25519e1;
                    z10 = false;
                } else {
                    InterfaceC4280i interfaceC4280iMo8226a10 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14525f);
                    c25613q.mo31810P(-538419796);
                    zMo31809O = c25613q.mo31809O(interfaceC21222a4);
                    objMo31795A = c25613q.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C19847v1(0, interfaceC21222a4);
                        c25613q.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C19847v1(0, interfaceC21222a4);
                        c25613q.mo31830t(objMo31795A);
                    }
                    z10 = false;
                    c25613q.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM4801c5 = C2980U.m4801c(interfaceC4280iMo8226a10, false, null, null, (InterfaceC21222a) objMo31795A, 15);
                    c25519e3 = c25519e1;
                    C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.clear), interfaceC4280iM4801c5, ((C9916a) c25613q.mo31835y(c25519e3)).f36198h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(c25519e2)).f36266t.m24823d(c25613q), c25613q, 0, 0, 131064);
                    c25613q = c25613q;
                }
                c25613q.m31917Y(z10);
                c25613q.m31917Y(true);
                C23996T.m30327a(ExtensionsKt.m19296b(C5589f1.m8194e(C5589f1.m8199j(), 1.0f).mo6436d1(interfaceC4280i8), "concert_hub_location_section", c25613q), c8364g, new C23955N(((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y), null, null, C1853i.m3073c(-1014065440, true, new C19853x1(c1852h), c25613q), c25613q, ((i112 >> 9) & 112) | 196608, 24);
                c25613q2 = c25613q;
                interfaceC21222a5 = interfaceC21222a4;
                interfaceC4280i3 = interfaceC4280i8;
            }
            c25550s0M31919a0 = c25613q2.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.w1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        C8364g c8364g2 = c8364g;
                        C19856y1.m26331a(sectionHeader, interfaceC21222a5, interfaceC4280i3, c1852h2, c8364g2, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h)) {
                i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i16 = 1024;
            }
            i12 |= i16;
        }
        if ((i10 & 24576) != 0) {
            if (c25613qMo31819i.mo31809O(c8364g)) {
                i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i15;
        }
        if ((i12 & 9363) == 9362) {
            if (i17 != 0) {
                interfaceC21222a3 = null;
            } else {
                interfaceC21222a3 = interfaceC21222a2;
            }
            aVar = InterfaceC4280i.a.f14547a;
            if (i13 != 0) {
                interfaceC4280i2 = aVar;
            }
            InterfaceC4280i interfaceC4280iM8150h6 = C5550O0.m8150h(C5550O0.m8152j(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C19859z1.f64192a, 0.0f, 2), 0.0f, C19859z1.f64193b, 0.0f, C19859z1.f64194c, 5), C19859z1.f64195d, 0.0f, 2);
            InterfaceC20508a0 interfaceC20508a0M8225d6 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM8150h6, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d6, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T6, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode6), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c6, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            InterfaceC4280i interfaceC4280iMo8226a11 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14523d);
            c25519e1 = C5068n.f17225d;
            long j15 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
            c25519e2 = C5068n.f17226e;
            interfaceC21222a4 = interfaceC21222a3;
            InterfaceC4280i interfaceC4280i9 = interfaceC4280i2;
            int i113 = i12;
            C23995S5.m30325b(sectionHeader, interfaceC4280iMo8226a11, j15, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36260n.m24823d(c25613qMo31819i), c25613qMo31819i, i12 & 14, 24576, 114680);
            c25613q = c25613qMo31819i;
            c25613q.mo31810P(2121296481);
            if (interfaceC21222a4 == null) {
                c25519e3 = c25519e1;
                z10 = false;
            } else {
                InterfaceC4280i interfaceC4280iMo8226a12 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14525f);
                c25613q.mo31810P(-538419796);
                zMo31809O = c25613q.mo31809O(interfaceC21222a4);
                objMo31795A = c25613q.mo31795A();
                if (zMo31809O) {
                    objMo31795A = new C19847v1(0, interfaceC21222a4);
                    c25613q.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C19847v1(0, interfaceC21222a4);
                    c25613q.mo31830t(objMo31795A);
                }
                z10 = false;
                c25613q.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4801c6 = C2980U.m4801c(interfaceC4280iMo8226a12, false, null, null, (InterfaceC21222a) objMo31795A, 15);
                c25519e3 = c25519e1;
                C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.clear), interfaceC4280iM4801c6, ((C9916a) c25613q.mo31835y(c25519e3)).f36198h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(c25519e2)).f36266t.m24823d(c25613q), c25613q, 0, 0, 131064);
                c25613q = c25613q;
            }
            c25613q.m31917Y(z10);
            c25613q.m31917Y(true);
            C23996T.m30327a(ExtensionsKt.m19296b(C5589f1.m8194e(C5589f1.m8199j(), 1.0f).mo6436d1(interfaceC4280i9), "concert_hub_location_section", c25613q), c8364g, new C23955N(((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y), null, null, C1853i.m3073c(-1014065440, true, new C19853x1(c1852h), c25613q), c25613q, ((i113 >> 9) & 112) | 196608, 24);
            c25613q2 = c25613q;
            interfaceC21222a5 = interfaceC21222a4;
            interfaceC4280i3 = interfaceC4280i9;
        } else {
            if (i17 != 0) {
                interfaceC21222a3 = null;
            } else {
                interfaceC21222a3 = interfaceC21222a2;
            }
            aVar = InterfaceC4280i.a.f14547a;
            if (i13 != 0) {
                interfaceC4280i2 = aVar;
            }
            InterfaceC4280i interfaceC4280iM8150h7 = C5550O0.m8150h(C5550O0.m8152j(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C19859z1.f64192a, 0.0f, 2), 0.0f, C19859z1.f64193b, 0.0f, C19859z1.f64194c, 5), C19859z1.f64195d, 0.0f, 2);
            InterfaceC20508a0 interfaceC20508a0M8225d7 = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280iM8150h7, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d7, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T7, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode7), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c7, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c5620q = C5620q.f19077a;
            InterfaceC4280i interfaceC4280iMo8226a13 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14523d);
            c25519e1 = C5068n.f17225d;
            long j16 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
            c25519e2 = C5068n.f17226e;
            interfaceC21222a4 = interfaceC21222a3;
            InterfaceC4280i interfaceC4280i10 = interfaceC4280i2;
            int i114 = i12;
            C23995S5.m30325b(sectionHeader, interfaceC4280iMo8226a13, j16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36260n.m24823d(c25613qMo31819i), c25613qMo31819i, i12 & 14, 24576, 114680);
            c25613q = c25613qMo31819i;
            c25613q.mo31810P(2121296481);
            if (interfaceC21222a4 == null) {
                c25519e3 = c25519e1;
                z10 = false;
            } else {
                InterfaceC4280i interfaceC4280iMo8226a14 = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14525f);
                c25613q.mo31810P(-538419796);
                zMo31809O = c25613q.mo31809O(interfaceC21222a4);
                objMo31795A = c25613q.mo31795A();
                if (zMo31809O) {
                    objMo31795A = new C19847v1(0, interfaceC21222a4);
                    c25613q.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C19847v1(0, interfaceC21222a4);
                    c25613q.mo31830t(objMo31795A);
                }
                z10 = false;
                c25613q.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4801c7 = C2980U.m4801c(interfaceC4280iMo8226a14, false, null, null, (InterfaceC21222a) objMo31795A, 15);
                c25519e3 = c25519e1;
                C23995S5.m30325b(C4303q.m6520s(c25613q, R.string.clear), interfaceC4280iM4801c7, ((C9916a) c25613q.mo31835y(c25519e3)).f36198h, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q.mo31835y(c25519e2)).f36266t.m24823d(c25613q), c25613q, 0, 0, 131064);
                c25613q = c25613q;
            }
            c25613q.m31917Y(z10);
            c25613q.m31917Y(true);
            C23996T.m30327a(ExtensionsKt.m19296b(C5589f1.m8194e(C5589f1.m8199j(), 1.0f).mo6436d1(interfaceC4280i10), "concert_hub_location_section", c25613q), c8364g, new C23955N(((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y, ((C9916a) c25613q.mo31835y(c25519e3)).f36215y), null, null, C1853i.m3073c(-1014065440, true, new C19853x1(c1852h), c25613q), c25613q, ((i114 >> 9) & 112) | 196608, 24);
            c25613q2 = c25613q;
            interfaceC21222a5 = interfaceC21222a4;
            interfaceC4280i3 = interfaceC4280i10;
        }
        c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.w1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C8364g c8364g2 = c8364g;
                    C19856y1.m26331a(sectionHeader, interfaceC21222a5, interfaceC4280i3, c1852h2, c8364g2, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
