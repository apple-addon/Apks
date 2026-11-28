package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p023B1.C0217b;
import p048C4.C0558f;
import p089E1.C0951K;
import p089E1.C0953M;
import p095E7.C1005b;
import p118F9.C1365k;
import p150H.C1747F0;
import p150H.C1753I0;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1769Q0;
import p150H.C1771S;
import p150H.C1778V0;
import p150H.C1781X;
import p150H.C1795c1;
import p150H.C1801e1;
import p150H.C1804f1;
import p150H.C1824p0;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p170I.C2075R0;
import p170I.C2079T0;
import p170I.C2100c1;
import p170I.C2103d1;
import p170I.C2128m;
import p170I.InterfaceC2164y;
import p195J3.C2448C;
import p195J3.C2533x;
import p292Nj.InterfaceC4052G;
import p293O.C4239p;
import p293O.C4269z;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p361R4.C5012i;
import p377S.C5522D0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5642x0;
import p397T.C6218a;
import p683i1.C19051M;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.B4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5834B4 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m8313a(final int i10, final boolean z10, final float f10, final List list, final List list2, final int i11, final InterfaceC21233l onDraggedOut, C6106n4 c6106n4, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i12) {
        int i13;
        int i14;
        C6106n4 c6106n5;
        C25613q c25613q;
        final C6106n4 c6106n6;
        C19981l.m26525g(onDraggedOut, "onDraggedOut");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2106158290);
        if ((i12 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31797C(list) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31797C(list2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i12) == 0) {
            i13 |= c25613qMo31819i.mo31815e(i11) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            i13 |= c25613qMo31819i.mo31797C(onDraggedOut) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i13 |= 4194304;
        }
        if ((100663296 & i12) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h) ? 67108864 : 33554432;
        }
        if ((38347923 & i13) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c6106n6 = c6106n4;
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i12 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i14 = i13 & (-29360129);
                c6106n5 = new C6106n4(0);
            } else {
                c25613qMo31819i.mo31803I();
                i14 = i13 & (-29360129);
                c6106n5 = c6106n4;
            }
            c25613qMo31819i.m31918Z();
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            InterfaceC2164y<Float> interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
            c25613qMo31819i.mo31810P(1559145386);
            boolean zMo31809O = c25613qMo31819i.mo31809O(c6106n5);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                float fMo6312A1 = interfaceC4289c.mo6312A1(f10);
                EnumC5841C4 enumC5841C4 = EnumC5841C4.Neutral;
                C0217b c0217b = new C0217b();
                c0217b.m428e(EnumC5841C4.Start, list.size() * fMo6312A1);
                c0217b.m428e(enumC5841C4, 0.0f);
                c0217b.m428e(EnumC5841C4.End, -(fMo6312A1 * list2.size()));
                Unit unit = Unit.f64582a;
                ArrayList arrayList = (ArrayList) c0217b.f753a;
                float[] fArr = (float[]) c0217b.f754b;
                int size = arrayList.size();
                C19981l.m26525g(fArr, "<this>");
                C20236f0.m26733o(size, fArr.length);
                float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, 0, size);
                C19981l.m26524f(fArrCopyOfRange, "copyOfRange(...)");
                C4269z c4269z = new C4269z(arrayList, fArrCopyOfRange);
                C6081k0 c6081k0 = new C6081k0(c6106n5, 1);
                C6113o4 c6113o4 = new C6113o4(interfaceC4289c, f10, c6106n5);
                C2075R0 c2075r0M3509f = C2128m.m3509f(0, 0, null, 7);
                C4239p c4239p = new C4239p(enumC5841C4, c4269z, new C1005b(1));
                c4239p.f14340b = c6081k0;
                c4239p.f14341c = c6113o4;
                c4239p.f14342d = c2075r0M3509f;
                c4239p.f14343e = interfaceC2164yM3035a;
                c25613qMo31819i.mo31830t(c4239p);
                objMo31795A = c4239p;
            }
            C4239p c4239p2 = (C4239p) objMo31795A;
            Object objM3855d = C2448C.m3855d(1559169378, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objM3855d);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objM3855d;
            Object objM3855d2 = C2448C.m3855d(1559176930, c25613qMo31819i, false);
            if (objM3855d2 == c26305a) {
                objM3855d2 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objM3855d2);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objM3855d2;
            c25613qMo31819i.m31917Y(false);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                C25549S c25549s = C25555V.f87862a;
                objMo31795A2 = C2044B0.m3392f(c25613qMo31819i.mo31826p(), c25613qMo31819i);
            }
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A2;
            if (!((Boolean) interfaceC25623t1.getValue()).booleanValue() && i11 != -1 && i11 != i10 && c4239p2.f14346h.getValue() != EnumC5841C4.Neutral && ((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                interfaceC25623t0.setValue(Boolean.FALSE);
                interfaceC25623t1.setValue(Boolean.TRUE);
            } else if (!((Boolean) interfaceC25623t1.getValue()).booleanValue() && c4239p2.f14346h.getValue() != EnumC5841C4.Neutral && i11 != i10 && !((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                interfaceC25623t0.setValue(Boolean.TRUE);
                onDraggedOut.invoke(Integer.valueOf(i10));
            }
            Boolean bool = (Boolean) interfaceC25623t0.getValue();
            bool.getClass();
            c25613qMo31819i.mo31810P(1559201453);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(c4239p2);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C6127q4(c4239p2, interfaceC25623t0, interfaceC25623t1, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(bool, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            if (!z10) {
                interfaceC4280iM8193d = C19051M.m25265b(interfaceC4280iM8193d, Unit.f64582a, new C5827A4(c4239p2, interfaceC4052G, c6106n5));
            }
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            c25613qMo31819i.mo31810P(-1996939703);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(c4239p2);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C5012i(c4239p2, 2);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8127a = C5522D0.m8127a(aVar, (InterfaceC21233l) objMo31795A4);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8127a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c1852h.invoke(c25613qMo31819i, Integer.valueOf((i14 >> 24) & 14));
            c25613qMo31819i.m31917Y(true);
            InterfaceC4280i interfaceC4280iM8229b = c5620q.m8229b();
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18978g, InterfaceC4274c.a.f14530k, c25613qMo31819i, 54);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8229b, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-928212038);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C6099m4 c6099m4 = (C6099m4) it.next();
                boolean z11 = c4239p2.f14345g.getValue() == EnumC5841C4.Start;
                C2075R0 c2075r0M3509f2 = C2128m.m3509f(0, 0, null, 7);
                c25613qMo31819i.mo31810P(-1721784464);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                if (objMo31795A5 == c26305a) {
                    objMo31795A5 = new C2100c1(2);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                c25613qMo31819i.m31917Y(false);
                C2079T0 c2079t0 = C1824p0.f5892a;
                C1763N0 c1763n0 = new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1747F0((InterfaceC21233l) objMo31795A5), c2075r0M3509f2), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
                C2075R0 c2075r0M3509f3 = C2128m.m3509f(0, 0, null, 7);
                c25613qMo31819i.mo31810P(-1721781456);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                if (objMo31795A6 == c26305a) {
                    objMo31795A6 = new C0951K(3);
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                c25613qMo31819i.m31917Y(false);
                C1771S.m2998c(z11, null, c1763n0, new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1753I0((InterfaceC21233l) objMo31795A6), c2075r0M3509f3), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125)), null, C1853i.m3073c(-627892589, true, new C6155u4(c6099m4, interfaceC4052G, c4239p2), c25613qMo31819i), c25613qMo31819i, 1600518);
                c6106n5 = c6106n5;
            }
            c25613q = c25613qMo31819i;
            C6106n4 c6106n7 = c6106n5;
            c25613q.m31917Y(false);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), c25613q);
            c25613q.mo31810P(-928178154);
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C6099m4 c6099m5 = (C6099m4) it2.next();
                boolean z12 = c4239p2.f14345g.getValue() == EnumC5841C4.End;
                C2075R0 c2075r0M3509f4 = C2128m.m3509f(0, 0, null, 7);
                c25613q.mo31810P(-1721750641);
                Object objMo31795A7 = c25613q.mo31795A();
                if (objMo31795A7 == c26305a) {
                    objMo31795A7 = new C2103d1(3);
                    c25613q.mo31830t(objMo31795A7);
                }
                c25613q.m31917Y(false);
                C2079T0 c2079t1 = C1824p0.f5892a;
                C1763N0 c1763n1 = new C1763N0(new C1804f1((C1769Q0) null, new C1795c1(new C1747F0((InterfaceC21233l) objMo31795A7), c2075r0M3509f4), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125));
                C2075R0 c2075r0M3509f5 = C2128m.m3509f(0, 0, null, 7);
                c25613q.mo31810P(-1721747665);
                Object objMo31795A8 = c25613q.mo31795A();
                if (objMo31795A8 == c26305a) {
                    objMo31795A8 = new C2103d1(3);
                    c25613q.mo31830t(objMo31795A8);
                }
                c25613q.m31917Y(false);
                C1771S.m2998c(z12, null, c1763n1, new C1767P0(new C1804f1((C1769Q0) null, new C1795c1(new C1753I0((InterfaceC21233l) objMo31795A8), c2075r0M3509f5), (C1781X) null, (C1778V0) null, (LinkedHashMap) null, 125)), null, C1853i.m3073c(-411670980, true, new C6183y4(c6099m5, interfaceC4052G, c4239p2), c25613q), c25613q, 1600518);
            }
            C1365k.m2303g(c25613q, false, true, true);
            c6106n6 = c6106n7;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.p4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    List list3 = list;
                    List list4 = list2;
                    C1852h c1852h2 = c1852h;
                    C5834B4.m8313a(i10, z10, f10, list3, list4, i11, onDraggedOut, c6106n6, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
