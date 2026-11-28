package p150H;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import p048C4.C0558f;
import p151H0.C1852h;
import p170I.C2046C0;
import p170I.C2052F0;
import p170I.C2056H0;
import p170I.C2072P0;
import p170I.C2096b0;
import p195J3.C2446B;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p757m1.C20486O;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: H.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1771S {
    /* JADX WARN: Code duplicated, block: B:100:0x016e  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:115:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:116:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:129:0x022d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0236  */
    /* JADX WARN: Code duplicated, block: B:132:0x0238  */
    /* JADX WARN: Code duplicated, block: B:135:0x023f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x0241  */
    /* JADX WARN: Code duplicated, block: B:139:0x0278  */
    /* JADX WARN: Code duplicated, block: B:142:0x029e  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m2996a(C2046C0 c2046c0, InterfaceC21233l interfaceC21233l, InterfaceC4280i interfaceC4280i, AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0, InterfaceC21237p interfaceC21237p, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        AbstractC1765O0 abstractC1765O1;
        int i12;
        boolean z10;
        Object objMo31795A;
        C2046C0 c2046c1;
        boolean zMo31809O;
        Object objMo31795A2;
        InterfaceC25623t0 interfaceC25623t0M1095j;
        boolean zMo31809O2;
        Object objMo31795A3;
        T value;
        EnumC1818m0 enumC1818m0;
        boolean z11;
        Object objMo31795A4;
        C1777V c1777v;
        Object objMo31795A5;
        C20956E.a aVar;
        boolean z12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1912839215);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c2046c0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(abstractC1761M0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            abstractC1765O1 = abstractC1765O0;
            i11 |= c25613qMo31819i.mo31809O(abstractC1765O1) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            abstractC1765O1 = abstractC1765O0;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i13 = i11 | 1572864;
        if ((12582912 & i10) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h) ? 8388608 : 4194304;
        }
        if (c25613qMo31819i.mo31829s(i13 & 1, (4793491 & i13) != 4793490)) {
            boolean zBooleanValue = ((Boolean) interfaceC21233l.invoke(c2046c0.f6625d.getValue())).booleanValue();
            C2096b0 c2096b0 = c2046c0.f6622a;
            if (zBooleanValue || ((Boolean) interfaceC21233l.invoke(c2096b0.f6777b.getValue())).booleanValue() || c2046c0.m3399f() || c2046c0.m3396c()) {
                c25613qMo31819i.mo31810P(-232413539);
                int i14 = i13 & 14;
                int i15 = i14 | 48;
                int i16 = i15 & 14;
                boolean z13 = ((i16 ^ 6) > 4 && c25613qMo31819i.mo31809O(c2046c0)) || (i15 & 6) == 4;
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (z13 || objMo31795A6 == c26305a) {
                    objMo31795A6 = c2096b0.f6777b.getValue();
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                if (c2046c0.m3399f()) {
                    objMo31795A6 = c2096b0.f6777b.getValue();
                }
                c25613qMo31819i.mo31810P(1844425648);
                EnumC1818m0 enumC1818m0M3003h = m3003h(c2046c0, interfaceC21233l, objMo31795A6, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                T value2 = c2046c0.f6625d.getValue();
                c25613qMo31819i.mo31810P(1844425648);
                EnumC1818m0 enumC1818m0M3003h2 = m3003h(c2046c0, interfaceC21233l, value2, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                int i17 = i16 | 3072;
                C2056H0 c2056h0 = C2072P0.f6728a;
                int i18 = (i17 & 14) ^ 6;
                if (i18 <= 4 || !c25613qMo31819i.mo31809O(c2046c0)) {
                    i12 = i17;
                    if ((i12 & 6) != 4) {
                        z10 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z10 || objMo31795A == c26305a) {
                        objMo31795A = new C2046C0(new C2096b0(enumC1818m0M3003h), c2046c0, C2446B.m3847a(new StringBuilder(), c2046c0.f6624c, " > EnterExitTransition"));
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c2046c1 = (C2046C0) objMo31795A;
                    zMo31809O = ((i18 <= 4 && c25613qMo31819i.mo31809O(c2046c0)) || (i12 & 6) == 4) | c25613qMo31819i.mo31809O(c2046c1);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31809O || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C2052F0(c2046c0, 0, c2046c1);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    C25555V.m31750c(c2046c1, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
                    if (c2046c0.m3399f()) {
                        c2046c1.m3402i(enumC1818m0M3003h, enumC1818m0M3003h2);
                    } else {
                        c2046c1.m3403j(enumC1818m0M3003h2);
                        c2046c1.f6632k.setValue(Boolean.FALSE);
                    }
                    interfaceC25623t0M1095j = C0558f.m1095j(interfaceC21237p, c25613qMo31819i);
                    T value3 = c2046c1.f6622a.f6777b.getValue();
                    C25512C0 c25512c0 = c2046c1.f6625d;
                    Object objInvoke = interfaceC21237p.invoke(value3, c25512c0.getValue());
                    zMo31809O2 = c25613qMo31819i.mo31809O(c2046c1) | c25613qMo31819i.mo31809O(interfaceC25623t0M1095j);
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31809O2 || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C1740C(c2046c1, interfaceC25623t0M1095j, null);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    InterfaceC25623t0 interfaceC25623t0M1094i = C0558f.m1094i(objInvoke, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
                    value = c2046c1.f6622a.f6777b.getValue();
                    enumC1818m0 = EnumC1818m0.PostExit;
                    if (value != enumC1818m0 && c25512c0.getValue() == enumC1818m0 && ((Boolean) interfaceC25623t0M1094i.getValue()).booleanValue()) {
                        c25613qMo31819i.mo31810P(-272333293);
                        c25613qMo31819i.m31917Y(false);
                        z12 = false;
                    } else {
                        c25613qMo31819i.mo31810P(-231383533);
                        if (i14 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        objMo31795A4 = c25613qMo31819i.mo31795A();
                        if (z11 || objMo31795A4 == c26305a) {
                            objMo31795A4 = new C1777V(c2046c1);
                            c25613qMo31819i.mo31830t(objMo31795A4);
                        }
                        c1777v = (C1777V) objMo31795A4;
                        int i19 = i13 >> 6;
                        InterfaceC4280i interfaceC4280iM3038a = C1824p0.m3038a(c2046c1, abstractC1761M0, abstractC1765O1, "Built-in", c25613qMo31819i, (i19 & 112) | 24576 | (i19 & 896));
                        c25613qMo31819i.mo31810P(-7432681);
                        c25613qMo31819i.m31917Y(false);
                        InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280i.mo6436d1(interfaceC4280iM3038a.mo6436d1(InterfaceC4280i.a.f14547a));
                        objMo31795A5 = c25613qMo31819i.mo31795A();
                        if (objMo31795A5 == c26305a) {
                            objMo31795A5 = new C1736A(c1777v);
                            c25613qMo31819i.mo31830t(objMo31795A5);
                        }
                        C1736A c1736a = (C1736A) objMo31795A5;
                        int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c1736a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        c1852h.invoke(c1777v, c25613qMo31819i, Integer.valueOf((i13 >> 18) & 112));
                        c25613qMo31819i.m31917Y(true);
                        z12 = false;
                        c25613qMo31819i.m31917Y(false);
                    }
                    c25613qMo31819i.m31917Y(z12);
                } else {
                    i12 = i17;
                }
                z10 = true;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z10) {
                    objMo31795A = new C2046C0(new C2096b0(enumC1818m0M3003h), c2046c0, C2446B.m3847a(new StringBuilder(), c2046c0.f6624c, " > EnterExitTransition"));
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C2046C0(new C2096b0(enumC1818m0M3003h), c2046c0, C2446B.m3847a(new StringBuilder(), c2046c0.f6624c, " > EnterExitTransition"));
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c2046c1 = (C2046C0) objMo31795A;
                zMo31809O = ((i18 <= 4 && c25613qMo31819i.mo31809O(c2046c0)) || (i12 & 6) == 4) | c25613qMo31819i.mo31809O(c2046c1);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    objMo31795A2 = new C2052F0(c2046c0, 0, c2046c1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C2052F0(c2046c0, 0, c2046c1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                C25555V.m31750c(c2046c1, (InterfaceC21233l) objMo31795A2, c25613qMo31819i);
                if (c2046c0.m3399f()) {
                    c2046c1.m3402i(enumC1818m0M3003h, enumC1818m0M3003h2);
                } else {
                    c2046c1.m3403j(enumC1818m0M3003h2);
                    c2046c1.f6632k.setValue(Boolean.FALSE);
                }
                interfaceC25623t0M1095j = C0558f.m1095j(interfaceC21237p, c25613qMo31819i);
                T value4 = c2046c1.f6622a.f6777b.getValue();
                C25512C0 c25512c1 = c2046c1.f6625d;
                Object objInvoke2 = interfaceC21237p.invoke(value4, c25512c1.getValue());
                zMo31809O2 = c25613qMo31819i.mo31809O(c2046c1) | c25613qMo31819i.mo31809O(interfaceC25623t0M1095j);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O2) {
                    objMo31795A3 = new C1740C(c2046c1, interfaceC25623t0M1095j, null);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    objMo31795A3 = new C1740C(c2046c1, interfaceC25623t0M1095j, null);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC25623t0 interfaceC25623t0M1094i2 = C0558f.m1094i(objInvoke2, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
                value = c2046c1.f6622a.f6777b.getValue();
                enumC1818m0 = EnumC1818m0.PostExit;
                if (value != enumC1818m0) {
                    c25613qMo31819i.mo31810P(-231383533);
                    if (i14 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (z11) {
                        objMo31795A4 = new C1777V(c2046c1);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    } else {
                        objMo31795A4 = new C1777V(c2046c1);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    }
                    c1777v = (C1777V) objMo31795A4;
                    int i110 = i13 >> 6;
                    InterfaceC4280i interfaceC4280iM3038a2 = C1824p0.m3038a(c2046c1, abstractC1761M0, abstractC1765O1, "Built-in", c25613qMo31819i, (i110 & 112) | 24576 | (i110 & 896));
                    c25613qMo31819i.mo31810P(-7432681);
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iMo6436d2 = interfaceC4280i.mo6436d1(interfaceC4280iM3038a2.mo6436d1(InterfaceC4280i.a.f14547a));
                    objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (objMo31795A5 == c26305a) {
                        objMo31795A5 = new C1736A(c1777v);
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    C1736A c1736a2 = (C1736A) objMo31795A5;
                    int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d2, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c1736a2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c1852h.invoke(c1777v, c25613qMo31819i, Integer.valueOf((i13 >> 18) & 112));
                    c25613qMo31819i.m31917Y(true);
                    z12 = false;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-231383533);
                    if (i14 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objMo31795A4 = c25613qMo31819i.mo31795A();
                    if (z11) {
                        objMo31795A4 = new C1777V(c2046c1);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    } else {
                        objMo31795A4 = new C1777V(c2046c1);
                        c25613qMo31819i.mo31830t(objMo31795A4);
                    }
                    c1777v = (C1777V) objMo31795A4;
                    int i111 = i13 >> 6;
                    InterfaceC4280i interfaceC4280iM3038a3 = C1824p0.m3038a(c2046c1, abstractC1761M0, abstractC1765O1, "Built-in", c25613qMo31819i, (i111 & 112) | 24576 | (i111 & 896));
                    c25613qMo31819i.mo31810P(-7432681);
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iMo6436d3 = interfaceC4280i.mo6436d1(interfaceC4280iM3038a3.mo6436d1(InterfaceC4280i.a.f14547a));
                    objMo31795A5 = c25613qMo31819i.mo31795A();
                    if (objMo31795A5 == c26305a) {
                        objMo31795A5 = new C1736A(c1777v);
                        c25613qMo31819i.mo31830t(objMo31795A5);
                    }
                    C1736A c1736a3 = (C1736A) objMo31795A5;
                    int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iMo6436d3, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c1736a3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c1852h.invoke(c1777v, c25613qMo31819i, Integer.valueOf((i13 >> 18) & 112));
                    c25613qMo31819i.m31917Y(true);
                    z12 = false;
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(z12);
            } else {
                c25613qMo31819i.mo31810P(-272333293);
                c25613qMo31819i.m31917Y(false);
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1738B(c2046c0, interfaceC21233l, interfaceC4280i, abstractC1761M0, abstractC1765O0, interfaceC21237p, c1852h, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2997b(C2096b0 c2096b0, InterfaceC4280i.a aVar, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        InterfaceC4280i.a aVar2;
        String str2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(657024243);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(c2096b0) : c25613qMo31819i.mo31797C(c2096b0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | 48;
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c1763n0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c1767p0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i13 = i12 | 24576;
        if ((196608 & i10) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c25613qMo31819i.mo31829s(i13 & 1, (74899 & i13) != 74898)) {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            C2046C0 c2046c0M3421d = C2072P0.m3421d(c2096b0, "AnimatedVisibility", c25613qMo31819i, (i13 & 14) | ((i13 >> 9) & 112));
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C1758L.f5684a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            int i14 = i13 << 3;
            m3002g(c2046c0M3421d, interfaceC21233l, aVar3, c1763n0, c1767p0, c1852h, c25613qMo31819i, (i14 & 57344) | (i14 & 896) | 48 | (i14 & 7168) | (i13 & 458752));
            str2 = "AnimatedVisibility";
            aVar2 = aVar3;
        } else {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            str2 = str;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1760M(c2096b0, aVar2, c1763n0, c1767p0, str2, c1852h, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m2998c(boolean z10, InterfaceC4280i.a aVar, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC4280i.a aVar2;
        String str2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(234057107);
        int i11 = i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | 196992;
        if (c25613qMo31819i.mo31829s(i11 & 1, (599185 & i11) != 599184)) {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            C2046C0 c2046c0M3422e = C2072P0.m3422e(Boolean.valueOf(z10), "AnimatedVisibility", c25613qMo31819i, ((i11 >> 3) & 14) | 48, 0);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C1750H.f5664a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            m3002g(c2046c0M3422e, (InterfaceC21233l) objMo31795A, aVar3, c1763n0, c1767p0, c1852h, c25613qMo31819i, 224688);
            str2 = "AnimatedVisibility";
            aVar2 = aVar3;
        } else {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            str2 = str;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1752I(z10, aVar2, c1763n0, c1767p0, str2, c1852h, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static final void m2999d(boolean z10, InterfaceC4280i interfaceC4280i, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        boolean z11;
        String str2;
        InterfaceC4280i interfaceC4280i3;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i4;
        Object objMo31795A;
        int i14;
        int i15;
        int i16;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1448730565);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31809O(c1763n0)) {
                    i16 = 256;
                } else {
                    i16 = 128;
                }
                i12 |= i16;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31809O(c1767p0)) {
                    i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i15 = 1024;
                }
                i12 |= i15;
            }
            i13 = i12 | 24576;
            if ((196608 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i14 = 131072;
                } else {
                    i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i14;
            }
            if ((74899 & i13) != 74898) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i13 & 1, z11)) {
                if (i17 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                C2046C0 c2046c0M3422e = C2072P0.m3422e(Boolean.valueOf(z10), "AnimatedVisibility", c25613qMo31819i, (i13 & 14) | ((i13 >> 9) & 112), 0);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = C1742D.f5644a;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                int i18 = i13 << 3;
                m3002g(c2046c0M3422e, interfaceC21233l, interfaceC4280i4, c1763n0, c1767p0, c1852h, c25613qMo31819i, (i18 & 57344) | (i18 & 896) | 48 | (i18 & 7168) | (i13 & 458752));
                str2 = "AnimatedVisibility";
                interfaceC4280i3 = interfaceC4280i4;
            } else {
                c25613qMo31819i.mo31803I();
                str2 = str;
                interfaceC4280i3 = interfaceC4280i2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C1748G(z10, interfaceC4280i3, c1763n0, c1767p0, str2, c1852h, i10, i11);
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31809O(c1763n0)) {
                i16 = 256;
            } else {
                i16 = 128;
            }
            i12 |= i16;
        }
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31809O(c1767p0)) {
                i15 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i15 = 1024;
            }
            i12 |= i15;
        }
        i13 = i12 | 24576;
        if ((196608 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h)) {
                i14 = 131072;
            } else {
                i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i13 |= i14;
        }
        if ((74899 & i13) != 74898) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c25613qMo31819i.mo31829s(i13 & 1, z11)) {
            if (i17 != 0) {
                interfaceC4280i4 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i4 = interfaceC4280i2;
            }
            C2046C0 c2046c0M3422e2 = C2072P0.m3422e(Boolean.valueOf(z10), "AnimatedVisibility", c25613qMo31819i, (i13 & 14) | ((i13 >> 9) & 112), 0);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C1742D.f5644a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A;
            int i19 = i13 << 3;
            m3002g(c2046c0M3422e2, interfaceC21233l2, interfaceC4280i4, c1763n0, c1767p0, c1852h, c25613qMo31819i, (i19 & 57344) | (i19 & 896) | 48 | (i19 & 7168) | (i13 & 458752));
            str2 = "AnimatedVisibility";
            interfaceC4280i3 = interfaceC4280i4;
        } else {
            c25613qMo31819i.mo31803I();
            str2 = str;
            interfaceC4280i3 = interfaceC4280i2;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1748G(z10, interfaceC4280i3, c1763n0, c1767p0, str2, c1852h, i10, i11);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m3000e(C2096b0 c2096b0, InterfaceC4280i.a aVar, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC4280i.a aVar2;
        String str2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1238803325);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c2096b0) ? 32 : 16) | C13449BR.showDescription | (c25613qMo31819i.mo31809O(c1763n0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(c1767p0) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | 196608;
        if (c25613qMo31819i.mo31829s(i11 & 1, (599185 & i11) != 599184)) {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            C2046C0 c2046c0M3421d = C2072P0.m3421d(c2096b0, "AnimatedVisibility", c25613qMo31819i, ((i11 >> 3) & 14) | 48);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C1744E.f5646a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            m3002g(c2046c0M3421d, (InterfaceC21233l) objMo31795A, aVar3, c1763n0, c1767p0, c1852h, c25613qMo31819i, (i11 & 57344) | (i11 & 7168) | C13449BR.textColorOverride | 196608);
            aVar2 = aVar3;
            str2 = "AnimatedVisibility";
        } else {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            str2 = str;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1746F(c2096b0, aVar2, c1763n0, c1767p0, str2, c1852h, i10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m3001f(boolean z10, InterfaceC4280i interfaceC4280i, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        String str2;
        InterfaceC4280i interfaceC4280i3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1799879339);
        int i13 = (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | i10;
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 = i13 | C13449BR.showDescription;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i13 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128);
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c1763n0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c1767p0) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i15 = i12 | 196608;
        if (c25613qMo31819i.mo31829s(i15 & 1, (599185 & i15) != 599184)) {
            InterfaceC4280i interfaceC4280i4 = i14 != 0 ? InterfaceC4280i.a.f14547a : interfaceC4280i2;
            str2 = "AnimatedVisibility";
            C2046C0 c2046c0M3422e = C2072P0.m3422e(Boolean.valueOf(z10), "AnimatedVisibility", c25613qMo31819i, ((i15 >> 3) & 14) | 48, 0);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C1754J.f5673a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            m3002g(c2046c0M3422e, (InterfaceC21233l) objMo31795A, interfaceC4280i4, c1763n0, c1767p0, c1852h, c25613qMo31819i, (i15 & 57344) | (i15 & 896) | 48 | (i15 & 7168) | 196608);
            interfaceC4280i3 = interfaceC4280i4;
        } else {
            c25613qMo31819i.mo31803I();
            str2 = str;
            interfaceC4280i3 = interfaceC4280i2;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1756K(z10, interfaceC4280i3, c1763n0, c1767p0, str2, c1852h, i10, i11);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m3002g(C2046C0 c2046c0, InterfaceC21233l interfaceC21233l, InterfaceC4280i interfaceC4280i, C1763N0 c1763n0, C1767P0 c1767p0, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C1763N0 c1763n1;
        C1767P0 c1767p1;
        C1852h c1852h2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1706321816);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c2046c0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            c1763n1 = c1763n0;
            i11 |= c25613qMo31819i.mo31809O(c1763n1) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            c1763n1 = c1763n0;
        }
        if ((i10 & 24576) == 0) {
            c1767p1 = c1767p0;
            i11 |= c25613qMo31819i.mo31809O(c1767p1) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            c1767p1 = c1767p0;
        }
        if ((i10 & 196608) == 0) {
            c1852h2 = c1852h;
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            c1852h2 = c1852h;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (74899 & i11) != 74898)) {
            int i12 = i11 & 112;
            int i13 = i11 & 14;
            boolean z10 = (i12 == 32) | (i13 == 4);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new C1764O(interfaceC21233l, c2046c0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC4280i interfaceC4280iM27037a = C20486O.m27037a(interfaceC4280i, (InterfaceC21238q) objMo31795A);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = C1766P.f5727a;
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            m2996a(c2046c0, interfaceC21233l, interfaceC4280iM27037a, c1763n1, c1767p1, (InterfaceC21237p) objMo31795A2, c1852h2, c25613qMo31819i, 196608 | i13 | i12 | (i11 & 7168) | (57344 & i11) | ((i11 << 6) & 29360128));
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1768Q(c2046c0, interfaceC21233l, interfaceC4280i, c1763n0, c1767p0, c1852h, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final EnumC1818m0 m3003h(C2046C0 c2046c0, InterfaceC21233l interfaceC21233l, Object obj, InterfaceC25604n interfaceC25604n) {
        EnumC1818m0 enumC1818m0;
        interfaceC25604n.mo31800F(-422486745, c2046c0);
        boolean zM3399f = c2046c0.m3399f();
        C2096b0 c2096b0 = c2046c0.f6622a;
        if (zM3399f) {
            interfaceC25604n.mo31810P(-212166497);
            interfaceC25604n.mo31804J();
            if (((Boolean) interfaceC21233l.invoke(obj)).booleanValue()) {
                enumC1818m0 = EnumC1818m0.Visible;
            } else {
                enumC1818m0 = ((Boolean) interfaceC21233l.invoke(c2096b0.f6777b.getValue())).booleanValue() ? EnumC1818m0.PostExit : EnumC1818m0.PreEnter;
            }
        } else {
            interfaceC25604n.mo31810P(-211892364);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            if (((Boolean) interfaceC21233l.invoke(c2096b0.f6777b.getValue())).booleanValue()) {
                interfaceC25623t0.setValue(Boolean.TRUE);
            }
            if (((Boolean) interfaceC21233l.invoke(obj)).booleanValue()) {
                enumC1818m0 = EnumC1818m0.Visible;
            } else {
                enumC1818m0 = ((Boolean) interfaceC25623t0.getValue()).booleanValue() ? EnumC1818m0.PostExit : EnumC1818m0.PreEnter;
            }
            interfaceC25604n.mo31804J();
        }
        interfaceC25604n.mo31807M();
        return enumC1818m0;
    }
}
