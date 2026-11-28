package H;

import I.C1230b0;
import S.C2076l;
import com.apple.android.music.playback.BR;
import java.util.ListIterator;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: H.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1174l0 {
    public static final void a(I.C0 c10, O0.i iVar, I.E e10, p308oi.l lVar, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10) {
        p308oi.l lVar2;
        C6994q c6994qI = interfaceC6988n.i(-1877370462);
        int i11 = (i10 & 6) == 0 ? (c6994qI.O(c10) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(e10) ? 256 : 128;
        }
        int i12 = i11 | 3072;
        if ((i10 & 24576) == 0) {
            i12 |= c6994qI.C(hVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        if (c6994qI.s(i12 & 1, (i12 & 9363) != 9362)) {
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            Object objA = c6994qI.A();
            if (objA == c0912a) {
                objA = C1158d0.f5783a;
                c6994qI.t(objA);
            }
            p308oi.l lVar3 = (p308oi.l) objA;
            Object objA2 = c6994qI.A();
            C1230b0 c1230b0 = c10.f6558a;
            Object obj = objA2;
            if (objA2 == c0912a) {
                M0.q qVar = new M0.q();
                qVar.add(c1230b0.f6712b.getValue());
                c6994qI.t(qVar);
                obj = qVar;
            }
            M0.q qVar2 = (M0.q) obj;
            Object objA3 = c6994qI.A();
            if (objA3 == c0912a) {
                objA3 = F.W.b();
                c6994qI.t(objA3);
            }
            F.K k10 = (F.K) objA3;
            T value = c1230b0.f6712b.getValue();
            p506z0.C0 c11 = c10.f6561d;
            if (kotlin.jvm.internal.l.c(value, c11.getValue())) {
                c6994qI.P(321145192);
                if (qVar2.size() == 1 && kotlin.jvm.internal.l.c(qVar2.get(0), c11.getValue())) {
                    c6994qI.P(316295552);
                } else {
                    c6994qI.P(321279546);
                    boolean z10 = (i12 & 14) == 4;
                    Object objA4 = c6994qI.A();
                    if (z10 || objA4 == c0912a) {
                        objA4 = new C1160e0(c10, 0);
                        c6994qI.t(objA4);
                    }
                    p042bi.s.K(qVar2, (p308oi.l) objA4);
                    k10.g();
                }
                c6994qI.Y(false);
            } else {
                c6994qI.P(316295552);
            }
            c6994qI.Y(false);
            if (k10.a(c11.getValue())) {
                c6994qI.P(316295552);
            } else {
                c6994qI.P(321536443);
                ListIterator listIterator = qVar2.listIterator();
                int i13 = 0;
                while (true) {
                    M0.u uVar = (M0.u) listIterator;
                    if (!uVar.hasNext()) {
                        i13 = -1;
                        break;
                    } else if (kotlin.jvm.internal.l.c(lVar3.invoke(uVar.next()), lVar3.invoke(c11.getValue()))) {
                        break;
                    } else {
                        i13++;
                    }
                }
                if (i13 == -1) {
                    qVar2.add(c11.getValue());
                } else {
                    qVar2.set(i13, c11.getValue());
                }
                k10.g();
                int size = qVar2.size();
                for (int i14 = 0; i14 < size; i14++) {
                    Object obj2 = qVar2.get(i14);
                    k10.m(obj2, H0.i.c(-934471669, true, new C1170j0(c10, e10, obj2, hVar), c6994qI));
                }
            }
            c6994qI.Y(false);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-1312707512);
            int size2 = qVar2.size();
            for (int i15 = 0; i15 < size2; i15++) {
                Object obj3 = qVar2.get(i15);
                c6994qI.F(1171574969, lVar3.invoke(obj3));
                p308oi.p pVar = (p308oi.p) k10.d(obj3);
                if (pVar == null) {
                    c6994qI.P(1959122128);
                } else {
                    c6994qI.P(1171576145);
                    pVar.invoke(c6994qI, 0);
                }
                c6994qI.Y(false);
                c6994qI.Y(false);
            }
            c6994qI.Y(false);
            c6994qI.Y(true);
            lVar2 = lVar3;
        } else {
            c6994qI.I();
            lVar2 = lVar;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C1172k0(c10, iVar, e10, lVar2, hVar, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0077  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void b(Object obj, O0.i iVar, I.E e10, String str, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        String str2;
        boolean z10;
        O0.i iVar2;
        String str3;
        p506z0.S0 s0A0;
        String str4;
        int i13;
        C6994q c6994qI = interfaceC6988n.i(-513216493);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c6994qI.O(obj) : c6994qI.C(obj) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(e10) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 == 0) {
            if ((i10 & 3072) == 0) {
                str2 = str;
                i12 |= c6994qI.O(str2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i10 & 24576) == 0) {
                if (c6994qI.C(hVar)) {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i13;
            }
            if ((i12 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i12 & 1, z10)) {
                if (i14 != 0) {
                    iVar = O0.i.a.f14365a;
                }
                O0.i iVar3 = iVar;
                if (i15 != 0) {
                    str4 = "Crossfade";
                } else {
                    str4 = str2;
                }
                a(I.P0.e(obj, str4, c6994qI, (i12 & 14) | ((i12 >> 6) & 112), 0), iVar3, e10, null, hVar, c6994qI, i12 & 58352);
                str3 = str4;
                iVar2 = iVar3;
            } else {
                c6994qI.I();
                iVar2 = iVar;
                str3 = str2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new C1156c0(obj, iVar2, e10, str3, hVar, i10, i11);
            }
        }
        i12 |= 3072;
        str2 = str;
        if ((i10 & 24576) == 0) {
            if (c6994qI.C(hVar)) {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i13;
        }
        if ((i12 & 9363) != 9362) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i12 & 1, z10)) {
            if (i14 != 0) {
                iVar = O0.i.a.f14365a;
            }
            O0.i iVar4 = iVar;
            if (i15 != 0) {
                str4 = "Crossfade";
            } else {
                str4 = str2;
            }
            a(I.P0.e(obj, str4, c6994qI, (i12 & 14) | ((i12 >> 6) & 112), 0), iVar4, e10, null, hVar, c6994qI, i12 & 58352);
            str3 = str4;
            iVar2 = iVar4;
        } else {
            c6994qI.I();
            iVar2 = iVar;
            str3 = str2;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C1156c0(obj, iVar2, e10, str3, hVar, i10, i11);
        }
    }
}
