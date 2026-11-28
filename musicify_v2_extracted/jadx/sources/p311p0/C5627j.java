package p311p0;

import Ck.G;
import E1.M;
import F3.m;
import H.C1151a;
import H0.h;
import K1.g;
import Nj.K;
import O0.a;
import O0.c;
import O0.d;
import O0.i;
import O1.n;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.Y0;
import S0.f;
import S1.C2116k;
import S1.T;
import S1.U;
import V0.C2536b;
import V0.C2541g;
import V0.C2558y;
import V0.InterfaceC2557x;
import V0.O;
import V0.r;
import X0.e;
import android.graphics.Bitmap;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p024b0.F0;
import p242la.C5335f0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p312p1.G0;
import p312p1.p1;
import p447w1.L;
import p447w1.v;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.P0;
import p506z0.S0;

/* JADX INFO: renamed from: p0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5627j {
    public static final void a(final r rVar, final c cVar, h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final h hVar2;
        C6994q c6994qI = interfaceC6988n.i(-1090171650);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(rVar) : c6994qI.C(rVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(cVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        boolean z10 = true;
        if (c6994qI.s(i11 & 1, (i11 & BR.forceLyricsButtonEnabled) != 146)) {
            boolean z11 = (i11 & 112) == 32;
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !c6994qI.O(rVar))) {
                z10 = false;
            }
            boolean z12 = z11 | z10;
            Object objA = c6994qI.A();
            if (z12 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C5633p(cVar, rVar);
                c6994qI.t(objA);
            }
            hVar2 = hVar;
            C2116k.a((C5633p) objA, null, new T(false, U.Inherit, false), hVar2, c6994qI, ((i11 << 3) & 7168) | BR.showDescription, 2);
        } else {
            hVar2 = hVar;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: p0.h
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    c cVar2 = cVar;
                    h hVar3 = hVar2;
                    C5627j.a(rVar, cVar2, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f4  */
    public static final void b(final r rVar, final boolean z10, final g gVar, final boolean z11, long j10, final float f10, final i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        long j11;
        final boolean z12;
        C6994q c6994qI = interfaceC6988n.i(-466280168);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c6994qI.O(rVar) : c6994qI.C(rVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.e(gVar.ordinal()) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c6994qI.c(z11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            j11 = j10;
            i12 |= ((i11 & 16) == 0 && c6994qI.f(j11)) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        } else {
            j11 = j10;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c6994qI.O(iVar) ? 1048576 : 524288;
        }
        if (c6994qI.s(i12 & 1, (533651 & i12) != 533650)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                }
            } else if ((i11 & 16) != 0) {
                i12 &= -57345;
                j11 = 9205357640488583168L;
            }
            c6994qI.Z();
            if (z10) {
                float f11 = S.f67554a;
                if ((gVar != g.Ltr || z11) && !(gVar == g.Rtl && z11)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            } else {
                float f12 = S.f67554a;
                if ((gVar == g.Ltr && !z11) || (gVar == g.Rtl && z11)) {
                    z12 = false;
                } else {
                    z12 = true;
                }
            }
            d dVar = z12 ? a.f14335b : a.f14334a;
            int i13 = i12 & 14;
            boolean zC = ((i12 & 112) == 32) | (i13 == 4 || ((i12 & 8) != 0 && c6994qI.C(rVar))) | c6994qI.c(z12);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new l() { // from class: p0.e
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        L l = (L) obj;
                        long jA = rVar.a();
                        l.d(S.f67556c, new Q(z10 ? F0.SelectionStart : F0.SelectionEnd, jA, z12 ? P.Left : P.Right, (9223372034707292159L & jA) != 9205357640488583168L));
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            final i iVarB = v.b(iVar, false, (l) objA);
            final p1 p1Var = (p1) c6994qI.y(C5675o0.f67976s);
            final boolean z13 = z12;
            final long j12 = j11;
            a(rVar, dVar, H0.i.c(1365123137, true, new p() { // from class: p0.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        P0 p0B = C5675o0.f67976s.b(p1Var);
                        final i iVar2 = iVarB;
                        final r rVar2 = rVar;
                        final long j13 = j12;
                        final boolean z14 = z13;
                        F.a(p0B, H0.i.c(1260045569, true, new p() { // from class: p0.i
                            @Override // p308oi.p
                            public final Object invoke(Object obj3, Object obj4) {
                                InterfaceC6988n interfaceC6988n3 = (InterfaceC6988n) obj3;
                                int iIntValue2 = ((Integer) obj4).intValue();
                                if (interfaceC6988n3.s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    long j14 = j13;
                                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                                    boolean z15 = z14;
                                    i iVar3 = iVar2;
                                    r rVar3 = rVar2;
                                    if (j14 != 9205357640488583168L) {
                                        interfaceC6988n3.P(3458246);
                                        C2057e.InterfaceC0196e interfaceC0196e = z15 ? C2057e.a.f18739b : C2057e.a.f18738a;
                                        i iVarM = C2062f1.m(iVar3, O1.h.c(j14), O1.h.b(j14), 0.0f, 0.0f, 12);
                                        C2047a1 c2047a1A = Y0.a(interfaceC0196e, c.a.f14348j, interfaceC6988n3, 0);
                                        int iHashCode = Long.hashCode(interfaceC6988n3.m());
                                        J0 j0Q = interfaceC6988n3.q();
                                        i iVarC = O0.h.c(iVarM, interfaceC6988n3);
                                        InterfaceC5563g.f66765I.getClass();
                                        E.a aVar = InterfaceC5563g.a.f66767b;
                                        if (interfaceC6988n3.k() == null) {
                                            K.g();
                                            throw null;
                                        }
                                        interfaceC6988n3.G();
                                        if (interfaceC6988n3.g()) {
                                            interfaceC6988n3.H(aVar);
                                        } else {
                                            interfaceC6988n3.r();
                                        }
                                        H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n3);
                                        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n3);
                                        H1.a(interfaceC6988n3, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                                        H1.b(interfaceC6988n3, InterfaceC5563g.a.f66773h);
                                        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n3);
                                        i.a aVar2 = i.a.f14365a;
                                        boolean zC2 = interfaceC6988n3.C(rVar3);
                                        Object objA2 = interfaceC6988n3.A();
                                        if (zC2 || objA2 == c0912a) {
                                            objA2 = new Ck.F(rVar3, 7);
                                            interfaceC6988n3.t(objA2);
                                        }
                                        C5627j.c(aVar2, (p308oi.a) objA2, z15, interfaceC6988n3, 6);
                                        interfaceC6988n3.u();
                                        interfaceC6988n3.J();
                                    } else {
                                        interfaceC6988n3.P(4389176);
                                        boolean zC3 = interfaceC6988n3.C(rVar3);
                                        Object objA3 = interfaceC6988n3.A();
                                        if (zC3 || objA3 == c0912a) {
                                            objA3 = new G(rVar3, 9);
                                            interfaceC6988n3.t(objA3);
                                        }
                                        C5627j.c(iVar3, (p308oi.a) objA3, z15, interfaceC6988n3, 0);
                                        interfaceC6988n3.J();
                                    }
                                } else {
                                    interfaceC6988n3.I();
                                }
                                return Unit.f62964a;
                            }
                        }, interfaceC6988n2), interfaceC6988n2, 56);
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, i13 | BR.showDescription);
            j11 = j12;
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final long j13 = j11;
            s0A0.f85921d = new p() { // from class: p0.g
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    i iVar2 = iVar;
                    C5627j.b(rVar, z10, gVar, z11, j13, f10, iVar2, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final i iVar, final p308oi.a<Boolean> aVar, final boolean z10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(2111672474);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | (c6994qI.C(aVar) ? 32 : 16) | (c6994qI.c(z10) ? 256 : 128);
        if (c6994qI.s(i12 & 1, (i12 & BR.forceLyricsButtonEnabled) != 146)) {
            M.c(O0.h.a(C2062f1.p(iVar, S.f67554a, S.f67555b), G0.f67799a, new q() { // from class: p0.a
                @Override // p308oi.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    i iVar2 = (i) obj;
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj2;
                    ((Integer) obj3).getClass();
                    interfaceC6988n2.P(-196777734);
                    final long j10 = ((A0) interfaceC6988n2.y(B0.f67495a)).f67489a;
                    boolean zF = interfaceC6988n2.f(j10);
                    final p308oi.a aVar2 = aVar;
                    boolean zO = zF | interfaceC6988n2.O(aVar2);
                    final boolean z11 = z10;
                    boolean zC = zO | interfaceC6988n2.c(z11);
                    Object objA = interfaceC6988n2.A();
                    if (zC || objA == InterfaceC6988n.a.f86081a) {
                        objA = new l() { // from class: p0.c
                            @Override // p308oi.l
                            public final Object invoke(Object obj4) {
                                f fVar = (f) obj4;
                                final O oD = C5627j.d(fVar, Float.intBitsToFloat((int) (fVar.f18920a.c() >> 32)) / 2.0f);
                                final r rVar = new r(j10, 5);
                                final p308oi.a aVar3 = aVar2;
                                final boolean z12 = z11;
                                return fVar.d(new l() { // from class: p0.d
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj5) {
                                        X0.c cVar = (X0.c) obj5;
                                        cVar.Z1();
                                        if (!((Boolean) aVar3.invoke()).booleanValue()) {
                                            return Unit.f62964a;
                                        }
                                        O o10 = oD;
                                        r rVar2 = rVar;
                                        if (z12) {
                                            long jT = cVar.t();
                                            X0.a.b bVarE1 = cVar.E1();
                                            long jD = bVarE1.d();
                                            bVarE1.a().save();
                                            try {
                                                bVarE1.f25374a.b(-1.0f, 1.0f, jT);
                                                e.U0(cVar, o10, 0L, 0.0f, rVar2, 0, 46);
                                            } finally {
                                                C1151a.i(bVarE1, jD);
                                            }
                                        } else {
                                            e.U0(cVar, o10, 0L, 0.0f, rVar2, 0, 46);
                                        }
                                        return Unit.f62964a;
                                    }
                                });
                            }
                        };
                        interfaceC6988n2.t(objA);
                    }
                    i iVarB = S0.l.b(iVar2, (l) objA);
                    interfaceC6988n2.J();
                    return iVarB;
                }
            }), c6994qI);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: p0.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    p308oi.a aVar2 = aVar;
                    boolean z11 = z10;
                    C5627j.c(iVar, aVar2, z11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static final O d(f fVar, float f10) {
        int iCeil = ((int) Math.ceil(f10)) * 2;
        C2541g c2541gB = Fd.d.f4394b;
        C2536b c2536bB = Fd.d.f4395c;
        X0.a aVar = Fd.d.f4396d;
        if (c2541gB == null || c2536bB == null) {
            c2541gB = o.b(iCeil, iCeil, 1);
            Fd.d.f4394b = c2541gB;
            c2536bB = C5335f0.b(c2541gB);
            Fd.d.f4395c = c2536bB;
        } else {
            Bitmap bitmap = c2541gB.f23254a;
            if (iCeil > bitmap.getWidth() || iCeil > bitmap.getHeight()) {
                c2541gB = o.b(iCeil, iCeil, 1);
                Fd.d.f4394b = c2541gB;
                c2536bB = C5335f0.b(c2541gB);
                Fd.d.f4395c = c2536bB;
            }
        }
        C2541g c2541g = c2541gB;
        C2536b c2536b = c2536bB;
        if (aVar == null) {
            aVar = new X0.a();
            Fd.d.f4396d = aVar;
        }
        X0.a aVar2 = aVar;
        n layoutDirection = fVar.f18920a.getLayoutDirection();
        Bitmap bitmap2 = c2541g.f23254a;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(bitmap2.getWidth())) << 32) | (((long) Float.floatToRawIntBits(bitmap2.getHeight())) & 4294967295L);
        X0.a.C0267a c0267a = aVar2.f25366a;
        O1.c cVar = c0267a.f25370a;
        n nVar = c0267a.f25371b;
        InterfaceC2557x interfaceC2557x = c0267a.f25372c;
        long j10 = c0267a.f25373d;
        c0267a.f25370a = fVar;
        c0267a.f25371b = layoutDirection;
        c0267a.f25372c = c2536b;
        c0267a.f25373d = jFloatToRawIntBits;
        c2536b.save();
        e.u1(aVar2, C2558y.f23304b, 0L, aVar2.c(), 0.0f, 0, 58);
        e.u1(aVar2, m.e(4278190080L), 0L, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), 0.0f, 0, 120);
        e.k1(aVar2, m.e(4278190080L), f10, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), null, null, 0, 120);
        c2536b.g();
        c0267a.f25370a = cVar;
        c0267a.f25371b = nVar;
        c0267a.f25372c = interfaceC2557x;
        c0267a.f25373d = j10;
        return c2541g;
    }
}
