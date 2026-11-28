package p221k8;

import I.W;
import K.i1;
import N5.Y;
import O0.c;
import O0.h;
import O0.i;
import O1.q;
import Rb.n;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.T0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p025b1.d;
import p036bc.g;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p411u1.f;
import p446w0.B;
import p446w0.C;
import p446w0.L;
import p446w0.R1;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: k8.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5221r0 {
    /* JADX WARN: Code duplicated, block: B:27:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0162  */
    /* JADX WARN: Code duplicated, block: B:37:0x016d  */
    /* JADX WARN: Code duplicated, block: B:40:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:42:0x0210  */
    /* JADX WARN: Code duplicated, block: B:43:0x0212  */
    /* JADX WARN: Code duplicated, block: B:46:0x0219  */
    /* JADX WARN: Code duplicated, block: B:48:0x021d  */
    /* JADX WARN: Code duplicated, block: B:53:0x024e  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public static final void a(final i iVar, a<Unit> aVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        a<Unit> aVar2;
        a<Unit> aVar3;
        E.a aVar4;
        i.a aVar5;
        E1 e10;
        int i13;
        final a<Unit> aVar6;
        String strC;
        C6994q c6994q;
        boolean z10;
        Object objA;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(-109075641);
        if ((i10 & 6) == 0) {
            i12 = i10 | (c6994qI.O(iVar) ? 4 : 2);
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                aVar2 = aVar;
                i12 |= c6994qI.C(aVar2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !c6994qI.j()) {
                if (i14 != 0) {
                    aVar3 = null;
                } else {
                    aVar3 = aVar2;
                }
                i iVarB = ExtensionsKt.b(i1.c(O0.h(C2062f1.e(iVar, 1.0f), C5224s0.f62516c, 0.0f, 2), i1.b(c6994qI), true, true), "concert_hub_empty_state", c6994qI);
                C2103z c2103zA = C2099x.a(C2057e.f18735e, c.a.f14351n, c6994qI, 54);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                i iVarC = h.c(iVarB, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar4 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar4);
                } else {
                    c6994qI.r();
                }
                H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                aVar5 = i.a.f14365a;
                i iVarB2 = ExtensionsKt.b(aVar5, "concert_hub_empty_state_icon", c6994qI);
                d dVarB = f.b(R.drawable.ic_concerts_empty_ticket, c6994qI, 54);
                e10 = n.f17009d;
                R1.c(dVarB, null, iVarB2, ((p036bc.a) c6994qI.y(e10)).f35614A, c6994qI, 48, 0);
                i iVarB3 = ExtensionsKt.b(O0.j(aVar5, 0.0f, C5224s0.f62514a, 0.0f, 0.0f, 13), "concert_hub_empty_state_title", c6994qI);
                String strS = q.s(c6994qI, R.string.no_concerts);
                long j10 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                E1 e11 = n.f17010e;
                i13 = i12;
                aVar6 = aVar3;
                S5.b(strS, iVarB3, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e11)).f35706i.d(c6994qI), c6994qI, 0, 0, 131064);
                if (aVar6 == null) {
                    strC = W.c(c6994qI, -496139050, R.string.empty_try_different_location, c6994qI, false);
                } else {
                    strC = W.c(c6994qI, -496043849, R.string.empty_try_different_filters, c6994qI, false);
                }
                S5.b(strC, ExtensionsKt.b(aVar5, "concert_hub_empty_state_description", c6994qI), ((p036bc.a) c6994qI.y(e10)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e11)).f35716t.d(c6994qI), c6994qI, 0, 0, 130040);
                c6994q = c6994qI;
                c6994q.P(1646581307);
                if (aVar6 != null) {
                    i iVarB4 = ExtensionsKt.b(O0.j(aVar5, 0.0f, C5224s0.f62515b, 0.0f, 0.0f, 13), "concert_hub_remove_filters_button", c6994q);
                    T0 t9 = C.f78010a;
                    B bA = C.a(((p036bc.a) c6994q.y(e10)).f35665x, 0L, 0L, 0L, c6994q, 14);
                    c6994q.P(1646589842);
                    if ((i13 & 112) == 32) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objA = c6994q.A();
                    if (z10 || objA == InterfaceC6988n.a.f86081a) {
                        objA = new Y(aVar6, 7);
                        c6994q.t(objA);
                    }
                    c6994q.Y(false);
                    L.a((a) objA, iVarB4, false, null, bA, null, null, null, null, C5203l.f62417a, c6994q, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 492);
                    c6994q = c6994q;
                }
                c6994q.Y(false);
                c6994q.Y(true);
            } else {
                c6994qI.I();
                aVar6 = aVar2;
                c6994q = c6994qI;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: k8.q0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        a aVar7 = aVar6;
                        int i15 = i11;
                        C5221r0.a(iVar, aVar7, (InterfaceC6988n) obj, iM, i15);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        aVar2 = aVar;
        if ((i12 & 19) == 18) {
            if (i14 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            i iVarB5 = ExtensionsKt.b(i1.c(O0.h(C2062f1.e(iVar, 1.0f), C5224s0.f62516c, 0.0f, 2), i1.b(c6994qI), true, true), "concert_hub_empty_state", c6994qI);
            C2103z c2103zA2 = C2099x.a(C2057e.f18735e, c.a.f14351n, c6994qI, 54);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarB5, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA2, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            aVar5 = i.a.f14365a;
            i iVarB6 = ExtensionsKt.b(aVar5, "concert_hub_empty_state_icon", c6994qI);
            d dVarB2 = f.b(R.drawable.ic_concerts_empty_ticket, c6994qI, 54);
            e10 = n.f17009d;
            R1.c(dVarB2, null, iVarB6, ((p036bc.a) c6994qI.y(e10)).f35614A, c6994qI, 48, 0);
            i iVarB7 = ExtensionsKt.b(O0.j(aVar5, 0.0f, C5224s0.f62514a, 0.0f, 0.0f, 13), "concert_hub_empty_state_title", c6994qI);
            String strS2 = q.s(c6994qI, R.string.no_concerts);
            long j11 = ((p036bc.a) c6994qI.y(e10)).f35667z;
            E1 e12 = n.f17010e;
            i13 = i12;
            aVar6 = aVar3;
            S5.b(strS2, iVarB7, j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e12)).f35706i.d(c6994qI), c6994qI, 0, 0, 131064);
            if (aVar6 == null) {
                strC = W.c(c6994qI, -496139050, R.string.empty_try_different_location, c6994qI, false);
            } else {
                strC = W.c(c6994qI, -496043849, R.string.empty_try_different_filters, c6994qI, false);
            }
            S5.b(strC, ExtensionsKt.b(aVar5, "concert_hub_empty_state_description", c6994qI), ((p036bc.a) c6994qI.y(e10)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e12)).f35716t.d(c6994qI), c6994qI, 0, 0, 130040);
            c6994q = c6994qI;
            c6994q.P(1646581307);
            if (aVar6 != null) {
                i iVarB8 = ExtensionsKt.b(O0.j(aVar5, 0.0f, C5224s0.f62515b, 0.0f, 0.0f, 13), "concert_hub_remove_filters_button", c6994q);
                T0 t10 = C.f78010a;
                B bA2 = C.a(((p036bc.a) c6994q.y(e10)).f35665x, 0L, 0L, 0L, c6994q, 14);
                c6994q.P(1646589842);
                if ((i13 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objA = c6994q.A();
                if (z10) {
                    objA = new Y(aVar6, 7);
                    c6994q.t(objA);
                } else {
                    objA = new Y(aVar6, 7);
                    c6994q.t(objA);
                }
                c6994q.Y(false);
                L.a((a) objA, iVarB8, false, null, bA2, null, null, null, null, C5203l.f62417a, c6994q, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 492);
                c6994q = c6994q;
            }
            c6994q.Y(false);
            c6994q.Y(true);
        } else {
            if (i14 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            i iVarB9 = ExtensionsKt.b(i1.c(O0.h(C2062f1.e(iVar, 1.0f), C5224s0.f62516c, 0.0f, 2), i1.b(c6994qI), true, true), "concert_hub_empty_state", c6994qI);
            C2103z c2103zA3 = C2099x.a(C2057e.f18735e, c.a.f14351n, c6994qI, 54);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            i iVarC3 = h.c(iVarB9, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar4 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar4);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA3, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994qI);
            aVar5 = i.a.f14365a;
            i iVarB10 = ExtensionsKt.b(aVar5, "concert_hub_empty_state_icon", c6994qI);
            d dVarB3 = f.b(R.drawable.ic_concerts_empty_ticket, c6994qI, 54);
            e10 = n.f17009d;
            R1.c(dVarB3, null, iVarB10, ((p036bc.a) c6994qI.y(e10)).f35614A, c6994qI, 48, 0);
            i iVarB11 = ExtensionsKt.b(O0.j(aVar5, 0.0f, C5224s0.f62514a, 0.0f, 0.0f, 13), "concert_hub_empty_state_title", c6994qI);
            String strS3 = q.s(c6994qI, R.string.no_concerts);
            long j12 = ((p036bc.a) c6994qI.y(e10)).f35667z;
            E1 e13 = n.f17010e;
            i13 = i12;
            aVar6 = aVar3;
            S5.b(strS3, iVarB11, j12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e13)).f35706i.d(c6994qI), c6994qI, 0, 0, 131064);
            if (aVar6 == null) {
                strC = W.c(c6994qI, -496139050, R.string.empty_try_different_location, c6994qI, false);
            } else {
                strC = W.c(c6994qI, -496043849, R.string.empty_try_different_filters, c6994qI, false);
            }
            S5.b(strC, ExtensionsKt.b(aVar5, "concert_hub_empty_state_description", c6994qI), ((p036bc.a) c6994qI.y(e10)).f35614A, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((g) c6994qI.y(e13)).f35716t.d(c6994qI), c6994qI, 0, 0, 130040);
            c6994q = c6994qI;
            c6994q.P(1646581307);
            if (aVar6 != null) {
                i iVarB12 = ExtensionsKt.b(O0.j(aVar5, 0.0f, C5224s0.f62515b, 0.0f, 0.0f, 13), "concert_hub_remove_filters_button", c6994q);
                T0 t11 = C.f78010a;
                B bA3 = C.a(((p036bc.a) c6994q.y(e10)).f35665x, 0L, 0L, 0L, c6994q, 14);
                c6994q.P(1646589842);
                if ((i13 & 112) == 32) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objA = c6994q.A();
                if (z10) {
                    objA = new Y(aVar6, 7);
                    c6994q.t(objA);
                } else {
                    objA = new Y(aVar6, 7);
                    c6994q.t(objA);
                }
                c6994q.Y(false);
                L.a((a) objA, iVarB12, false, null, bA3, null, null, null, null, C5203l.f62417a, c6994q, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 492);
                c6994q = c6994q;
            }
            c6994q.Y(false);
            c6994q.Y(true);
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.q0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    a aVar7 = aVar6;
                    int i15 = i11;
                    C5221r0.a(iVar, aVar7, (InterfaceC6988n) obj, iM, i15);
                    return Unit.f62964a;
                }
            };
        }
    }
}
