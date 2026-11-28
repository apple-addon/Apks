package Sb;

import H.C1182p0;
import I.C1251m;
import I.InterfaceC1274y;
import J3.C1366x;
import O.C1768p;
import O.C1787z;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2100x0;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import p242la.C5335f0;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B4 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final int i10, final boolean z10, final float f10, final List list, final List list2, final int i11, final p308oi.l onDraggedOut, C2248n4 c2248n4, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i12) {
        int i13;
        int i14;
        C2248n4 c2248n5;
        C6994q c6994q;
        final C2248n4 c2248n6;
        kotlin.jvm.internal.l.g(onDraggedOut, "onDraggedOut");
        C6994q c6994qI = interfaceC6988n.i(-2106158290);
        if ((i12 & 6) == 0) {
            i13 = (c6994qI.e(i10) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i13 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i13 |= c6994qI.C(list) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            i13 |= c6994qI.C(list2) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i12) == 0) {
            i13 |= c6994qI.e(i11) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i12) == 0) {
            i13 |= c6994qI.C(onDraggedOut) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i13 |= 4194304;
        }
        if ((100663296 & i12) == 0) {
            i13 |= c6994qI.C(hVar) ? 67108864 : 33554432;
        }
        if ((38347923 & i13) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            c2248n6 = c2248n4;
            c6994q = c6994qI;
        } else {
            c6994qI.z0();
            if ((i12 & 1) == 0 || c6994qI.g0()) {
                i14 = i13 & (-29360129);
                c2248n5 = new C2248n4(0);
            } else {
                c6994qI.I();
                i14 = i13 & (-29360129);
                c2248n5 = c2248n4;
            }
            c6994qI.Z();
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            InterfaceC1274y<Float> interfaceC1274yA = H.e1.a(c6994qI);
            c6994qI.P(1559145386);
            boolean zO = c6994qI.O(c2248n5);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                float fA1 = cVar.A1(f10);
                C4 c10 = C4.Neutral;
                B1.b bVar = new B1.b();
                bVar.e(C4.Start, list.size() * fA1);
                bVar.e(c10, 0.0f);
                bVar.e(C4.End, -(fA1 * list2.size()));
                Unit unit = Unit.f62964a;
                ArrayList arrayList = (ArrayList) bVar.f776a;
                float[] fArr = (float[]) bVar.f777b;
                int size = arrayList.size();
                kotlin.jvm.internal.l.g(fArr, "<this>");
                C5335f0.o(size, fArr.length);
                float[] fArrCopyOfRange = Arrays.copyOfRange(fArr, 0, size);
                kotlin.jvm.internal.l.f(fArrCopyOfRange, "copyOfRange(...)");
                C1787z c1787z = new C1787z(arrayList, fArrCopyOfRange);
                C2223k0 c2223k0 = new C2223k0(c2248n5, 1);
                C2255o4 c2255o4 = new C2255o4(cVar, f10, c2248n5);
                I.R0 r0F = C1251m.f(0, 0, null, 7);
                C1768p c1768p = new C1768p(c10, c1787z, new E7.b(1));
                c1768p.f14161b = c2223k0;
                c1768p.f14162c = c2255o4;
                c1768p.f14163d = r0F;
                c1768p.f14164e = interfaceC1274yA;
                c6994qI.t(c1768p);
                objA = c1768p;
            }
            C1768p c1768p2 = (C1768p) objA;
            Object objD = J3.C.d(1559169378, c6994qI, false);
            if (objD == c0912a) {
                objD = C4.f.h(Boolean.FALSE);
                c6994qI.t(objD);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objD;
            Object objD2 = J3.C.d(1559176930, c6994qI, false);
            if (objD2 == c0912a) {
                objD2 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objD2);
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objD2;
            c6994qI.Y(false);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA2 = I.B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g10 = (Nj.G) objA2;
            if (!((Boolean) interfaceC7000t1.getValue()).booleanValue() && i11 != -1 && i11 != i10 && c1768p2.f14167h.getValue() != C4.Neutral && ((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                interfaceC7000t0.setValue(Boolean.FALSE);
                interfaceC7000t1.setValue(Boolean.TRUE);
            } else if (!((Boolean) interfaceC7000t1.getValue()).booleanValue() && c1768p2.f14167h.getValue() != C4.Neutral && i11 != i10 && !((Boolean) interfaceC7000t0.getValue()).booleanValue()) {
                interfaceC7000t0.setValue(Boolean.TRUE);
                onDraggedOut.invoke(Integer.valueOf(i10));
            }
            Boolean bool = (Boolean) interfaceC7000t0.getValue();
            bool.getClass();
            c6994qI.P(1559201453);
            boolean zO2 = c6994qI.O(c1768p2);
            Object objA3 = c6994qI.A();
            if (zO2 || objA3 == c0912a) {
                objA3 = new C2269q4(c1768p2, interfaceC7000t0, interfaceC7000t1, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            p506z0.V.g(bool, (p308oi.p) objA3, c6994qI);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            if (!z10) {
                iVarD = p173i1.M.b(iVarD, Unit.f62964a, new A4(c1768p2, g10, c2248n5));
            }
            O0.e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarD, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar2 = InterfaceC5563g.a.f66771f;
            p506z0.H1.c(interfaceC5434a0D, cVar2, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            p506z0.H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            p506z0.H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            p506z0.H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            p506z0.H1.c(iVarC, dVar, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            c6994qI.P(-1996939703);
            boolean zO3 = c6994qI.O(c1768p2);
            Object objA4 = c6994qI.A();
            if (zO3 || objA4 == c0912a) {
                objA4 = new R4.i(c1768p2, 2);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            O0.i iVarA = S.D0.a(aVar, (p308oi.l) objA4);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(interfaceC5434a0D2, cVar2, c6994qI);
            p506z0.H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar2, c6994qI, c0784a);
            p506z0.H1.c(iVarC2, dVar, c6994qI);
            hVar.invoke(c6994qI, Integer.valueOf((i14 >> 24) & 14));
            c6994qI.Y(true);
            O0.i iVarB = c2086q.b();
            C2047a1 c2047a1A = S.Y0.a(C2057e.f18737g, O0.c.a.f14349k, c6994qI, 54);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarB, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2047a1A, cVar2, c6994qI);
            p506z0.H1.c(j0T3, eVar2, c6994qI);
            C1366x.f(iHashCode3, c6994qI, bVar2, c6994qI, c0784a);
            p506z0.H1.c(iVarC3, dVar, c6994qI);
            c6994qI.P(-928212038);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C2241m4 c2241m4 = (C2241m4) it.next();
                boolean z11 = c1768p2.f14166g.getValue() == C4.Start;
                I.R0 r0F2 = C1251m.f(0, 0, null, 7);
                c6994qI.P(-1721784464);
                Object objA5 = c6994qI.A();
                if (objA5 == c0912a) {
                    objA5 = new I.c1(2);
                    c6994qI.t(objA5);
                }
                c6994qI.Y(false);
                I.T0 t9 = C1182p0.f5846a;
                H.N0 n10 = new H.N0(new H.f1((H.Q0) null, new H.c1(new H.F0((p308oi.l) objA5), r0F2), (H.X) null, (H.V0) null, (LinkedHashMap) null, 125));
                I.R0 r0F3 = C1251m.f(0, 0, null, 7);
                c6994qI.P(-1721781456);
                Object objA6 = c6994qI.A();
                if (objA6 == c0912a) {
                    objA6 = new E1.K(3);
                    c6994qI.t(objA6);
                }
                c6994qI.Y(false);
                H.S.c(z11, null, n10, new H.P0(new H.f1((H.Q0) null, new H.c1(new H.I0((p308oi.l) objA6), r0F3), (H.X) null, (H.V0) null, (LinkedHashMap) null, 125)), null, H0.i.c(-627892589, true, new C2296u4(c2241m4, g10, c1768p2), c6994qI), c6994qI, 1600518);
                c2248n5 = c2248n5;
            }
            c6994q = c6994qI;
            C2248n4 c2248n7 = c2248n5;
            c6994q.Y(false);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            E1.M.c(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), c6994q);
            c6994q.P(-928178154);
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C2241m4 c2241m5 = (C2241m4) it2.next();
                boolean z12 = c1768p2.f14166g.getValue() == C4.End;
                I.R0 r0F4 = C1251m.f(0, 0, null, 7);
                c6994q.P(-1721750641);
                Object objA7 = c6994q.A();
                if (objA7 == c0912a) {
                    objA7 = new I.d1(3);
                    c6994q.t(objA7);
                }
                c6994q.Y(false);
                I.T0 t10 = C1182p0.f5846a;
                H.N0 n11 = new H.N0(new H.f1((H.Q0) null, new H.c1(new H.F0((p308oi.l) objA7), r0F4), (H.X) null, (H.V0) null, (LinkedHashMap) null, 125));
                I.R0 r0F5 = C1251m.f(0, 0, null, 7);
                c6994q.P(-1721747665);
                Object objA8 = c6994q.A();
                if (objA8 == c0912a) {
                    objA8 = new I.d1(3);
                    c6994q.t(objA8);
                }
                c6994q.Y(false);
                H.S.c(z12, null, n11, new H.P0(new H.f1((H.Q0) null, new H.c1(new H.I0((p308oi.l) objA8), r0F5), (H.X) null, (H.V0) null, (LinkedHashMap) null, 125)), null, H0.i.c(-411670980, true, new C2324y4(c2241m5, g10, c1768p2), c6994q), c6994q, 1600518);
            }
            F9.k.g(c6994q, false, true, true);
            c2248n6 = c2248n7;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.p4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i12 | 1);
                    List list3 = list;
                    List list4 = list2;
                    H0.h hVar2 = hVar;
                    B4.a(i10, z10, f10, list3, list4, i11, onDraggedOut, c2248n6, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
