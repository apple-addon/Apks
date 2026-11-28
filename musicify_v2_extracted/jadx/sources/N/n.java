package N;

import J3.C1366x;
import K.C1565w;
import K.i1;
import S.B;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2087q0;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.EnumC2088r0;
import S.O0;
import S.Y0;
import S0.w;
import S1.C2116k;
import S1.U;
import V0.C2558y;
import V0.a0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p024b0.S;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.T;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12642a;

    static {
        U u9 = U.Inherit;
        T t9 = C2116k.f19054a;
        U u10 = U.Inherit;
        U u11 = U.Inherit;
        long j10 = C2558y.f23307e;
        long j11 = C2558y.f23304b;
        f12642a = new d(j10, j11, j11, C2558y.b(j11, 0.38f), C2558y.b(j11, 0.38f));
    }

    public static final void a(final d dVar, final O0.i iVar, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-527864079);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(dVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        int i12 = i11;
        if (c6994qI.s(i12 & 1, (i12 & BR.forceLyricsButtonEnabled) != 146)) {
            O0.i iVarC = i1.c(O0.h(C2087q0.b(C1565w.b(w.a(iVar, h.f12611d, p003a0.h.a(h.f12612e), false, 0L, 28), dVar.f12595a, a0.f23213a), EnumC2088r0.Max), 0.0f, h.f12616i, 1), i1.b(c6994qI), true, true);
            int i13 = (i12 << 3) & 7168;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994qI);
            hVar.invoke(B.f18549a, c6994qI, Integer.valueOf(((i13 >> 6) & 112) | 6));
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: N.k
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    n.a(dVar, iVar, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(O0.i iVar, final d dVar, final p308oi.l<? super g, Unit> lVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        int i13;
        C6994q c6994qI = interfaceC6988n.i(-625529233);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i13 = i12 | 48;
        } else {
            i13 = i12 | (c6994qI.O(dVar) ? 32 : 16);
        }
        int i16 = i13 | (c6994qI.C(lVar) ? 256 : 128);
        if (c6994qI.s(i16 & 1, (i16 & BR.forceLyricsButtonEnabled) != 146)) {
            if (i14 != 0) {
                iVar = O0.i.a.f14365a;
            }
            if (i15 != 0) {
                dVar = f12642a;
            }
            a(dVar, iVar, H0.i.c(-250345048, true, new q() { // from class: N.i
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 17) != 16)) {
                        Object objA = interfaceC6988n2.A();
                        if (objA == InterfaceC6988n.a.f86081a) {
                            objA = new g();
                            interfaceC6988n2.t(objA);
                        }
                        g gVar = (g) objA;
                        gVar.f12607a.clear();
                        lVar.invoke(gVar);
                        gVar.a(dVar, interfaceC6988n2, 0);
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, ((i16 << 3) & 112) | ((i16 >> 3) & 14) | BR.showDescription);
        } else {
            c6994qI.I();
        }
        final O0.i iVar2 = iVar;
        final d dVar2 = dVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(dVar2, lVar, i10, i11) { // from class: N.j

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ d f12626b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f12627c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f12628d;

                {
                    this.f12628d = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    p308oi.l lVar2 = this.f12627c;
                    int i17 = this.f12628d;
                    n.b(this.f12625a, this.f12626b, lVar2, (InterfaceC6988n) obj, iM, i17);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final String str, final boolean z10, final d dVar, final O0.i iVar, final q qVar, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-2001167027);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(dVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(iVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(qVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(aVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i12 = i11;
        if (c6994qI.s(i12 & 1, (74899 & i12) != 74898)) {
            O0.e.b bVar = h.f12613f;
            C2057e.k kVar = C2057e.f18731a;
            float f10 = h.f12615h;
            C2057e.j jVarG = C2057e.g(f10);
            boolean z11 = ((i12 & 112) == 32) | ((458752 & i12) == 131072);
            Object objA = c6994qI.A();
            if (z11 || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: N.l
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (z10) {
                            aVar.invoke();
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            O0.i iVarE = C2062f1.e(K.U.c(iVar, z10, str, null, (p308oi.a) objA, 12), 1.0f);
            float f11 = h.f12608a;
            float f12 = h.f12609b;
            float f13 = h.f12610c;
            O0.i iVarH = O0.h(C2062f1.q(iVarE, f11, f13, f12, f13), f10, 0.0f, 2);
            C2047a1 c2047a1A = Y0.a(jVarG, bVar, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar2 = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar2, c6994qI);
            if (qVar == null) {
                c6994qI.P(-1597947094);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-1597947093);
                O0.i.a aVar3 = O0.i.a.f14365a;
                float f14 = h.f12617j;
                O0.i iVarM = C2062f1.m(aVar3, f14, 0.0f, f14, f14, 2);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarM, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, cVar, c6994qI);
                H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar2, c6994qI, c0784a);
                H1.c(iVarC2, dVar2, c6994qI);
                qVar.invoke(new C2558y(z10 ? dVar.f12597c : dVar.f12599e), c6994qI, 0);
                c6994qI.Y(true);
                c6994qI.Y(false);
            }
            X x10 = new X(z10 ? dVar.f12596b : dVar.f12598d, h.f12619m, h.f12620n, null, null, null, h.f12622p, h.f12614g, 0, h.f12621o, 16613240);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            S.b(str, new C2100x0(1.0f, true), x10, null, 0, false, 1, 0, null, c6994qI, (i12 & 14) | 1572864, 952);
            c6994q = c6994qI;
            c6994q.Y(true);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: N.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    O0.i iVar2 = iVar;
                    p308oi.a aVar4 = aVar;
                    n.c(str, z10, dVar, iVar2, qVar, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
