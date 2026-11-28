package com.apple.android.music.player2;

import I.C1231c;
import I.C1235e;
import Nj.C1699g;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 {
    /* JADX WARN: Code duplicated, block: B:31:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x0117  */
    /* JADX WARN: Code duplicated, block: B:65:0x0158  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void a(final O0.i iVar, final boolean z10, final p308oi.a onClick, final H.a aVar, boolean z11, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        boolean z12;
        int i12;
        boolean z13;
        Object objA;
        InterfaceC6988n.a.C0912a c0912a;
        final Nj.G g10;
        Object objA2;
        final C1231c c1231c;
        boolean zC;
        Object objA3;
        final boolean z14;
        p308oi.a aVar2;
        boolean zC2;
        Object objA4;
        long j10;
        boolean z15;
        boolean zO;
        Object objA5;
        C6994q c6994q;
        final boolean z16;
        S0 s0A0;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(183227289);
        int i13 = (c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.C(onClick) ? 256 : 128) | (c6994qI.O(aVar) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        int i14 = i11 & 16;
        if (i14 == 0) {
            if ((i10 & 24576) == 0) {
                z12 = z11;
                i13 |= c6994qI.c(z12) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 = i13 | 196608;
            if ((74899 & i12) == 74898 || !c6994qI.j()) {
                if (i14 != 0) {
                    z13 = true;
                } else {
                    z13 = z12;
                }
                objA = c6994qI.A();
                c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    p506z0.S s10 = p506z0.V.f85954a;
                    objA = I.B0.f(c6994qI.p(), c6994qI);
                }
                g10 = (Nj.G) objA;
                c6994qI.P(297793664);
                objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = C1235e.a(0.0f);
                    c6994qI.t(objA2);
                }
                c1231c = (C1231c) objA2;
                c6994qI.Y(false);
                c6994qI.P(297795648);
                zC = c6994qI.C(g10) | c6994qI.C(c1231c);
                objA3 = c6994qI.A();
                if (!zC || objA3 == c0912a) {
                    z14 = z10;
                    objA3 = new p308oi.a() { // from class: com.apple.android.music.player2.x0
                        @Override // p308oi.a
                        public final Object invoke() {
                            return C1699g.c(g10, null, null, new C0(c1231c, null, z14), 3);
                        }
                    };
                    c6994qI.t(objA3);
                } else {
                    z14 = z10;
                }
                aVar2 = (p308oi.a) objA3;
                c6994qI.Y(false);
                c6994qI.P(297804832);
                zC2 = c6994qI.C(null) | c6994qI.O(aVar2);
                objA4 = c6994qI.A();
                if (zC2 || objA4 == c0912a) {
                    objA4 = new z0(aVar2, null);
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                p506z0.V.g(null, (p308oi.p) objA4, c6994qI);
                if (z13) {
                    j10 = aVar.f47265c;
                } else {
                    j10 = aVar.f47266d;
                }
                c6994qI.P(297814596);
                if ((i12 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zO = z15 | c6994qI.O(aVar2);
                objA5 = c6994qI.A();
                if (zO || objA5 == c0912a) {
                    objA5 = new Rb.F(onClick, 2, aVar2);
                    c6994qI.t(objA5);
                }
                c6994qI.Y(false);
                c6994q = c6994qI;
                boolean z17 = z13;
                G.b(iVar, aVar, (p308oi.a) objA5, z17, H0.i.c(-1834824, true, new B0(z14, c1231c, aVar, j10), c6994qI), c6994q, (i12 & 14) | 24576 | ((i12 >> 6) & 112) | ((i12 >> 3) & 7168));
                z16 = z17;
            } else {
                c6994qI.I();
                c6994q = c6994qI;
                z16 = z12;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.player2.y0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H.a aVar3 = aVar;
                        boolean z18 = z16;
                        D0.a(iVar, z10, onClick, aVar3, z18, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 24576;
        z12 = z11;
        i12 = i13 | 196608;
        if ((74899 & i12) == 74898) {
            if (i14 != 0) {
                z13 = true;
            } else {
                z13 = z12;
            }
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s11 = p506z0.V.f85954a;
                objA = I.B0.f(c6994qI.p(), c6994qI);
            }
            g10 = (Nj.G) objA;
            c6994qI.P(297793664);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C1235e.a(0.0f);
                c6994qI.t(objA2);
            }
            c1231c = (C1231c) objA2;
            c6994qI.Y(false);
            c6994qI.P(297795648);
            zC = c6994qI.C(g10) | c6994qI.C(c1231c);
            objA3 = c6994qI.A();
            if (zC) {
                z14 = z10;
                objA3 = new p308oi.a() { // from class: com.apple.android.music.player2.x0
                    @Override // p308oi.a
                    public final Object invoke() {
                        return C1699g.c(g10, null, null, new C0(c1231c, null, z14), 3);
                    }
                };
                c6994qI.t(objA3);
            } else {
                z14 = z10;
                objA3 = new p308oi.a() { // from class: com.apple.android.music.player2.x0
                    @Override // p308oi.a
                    public final Object invoke() {
                        return C1699g.c(g10, null, null, new C0(c1231c, null, z14), 3);
                    }
                };
                c6994qI.t(objA3);
            }
            aVar2 = (p308oi.a) objA3;
            c6994qI.Y(false);
            c6994qI.P(297804832);
            zC2 = c6994qI.C(null) | c6994qI.O(aVar2);
            objA4 = c6994qI.A();
            if (zC2) {
                objA4 = new z0(aVar2, null);
                c6994qI.t(objA4);
            } else {
                objA4 = new z0(aVar2, null);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            p506z0.V.g(null, (p308oi.p) objA4, c6994qI);
            if (z13) {
                j10 = aVar.f47265c;
            } else {
                j10 = aVar.f47266d;
            }
            c6994qI.P(297814596);
            if ((i12 & 896) == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            zO = z15 | c6994qI.O(aVar2);
            objA5 = c6994qI.A();
            if (zO) {
                objA5 = new Rb.F(onClick, 2, aVar2);
                c6994qI.t(objA5);
            } else {
                objA5 = new Rb.F(onClick, 2, aVar2);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            boolean z18 = z13;
            G.b(iVar, aVar, (p308oi.a) objA5, z18, H0.i.c(-1834824, true, new B0(z14, c1231c, aVar, j10), c6994qI), c6994q, (i12 & 14) | 24576 | ((i12 >> 6) & 112) | ((i12 >> 3) & 7168));
            z16 = z18;
        } else {
            if (i14 != 0) {
                z13 = true;
            } else {
                z13 = z12;
            }
            objA = c6994qI.A();
            c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                p506z0.S s12 = p506z0.V.f85954a;
                objA = I.B0.f(c6994qI.p(), c6994qI);
            }
            g10 = (Nj.G) objA;
            c6994qI.P(297793664);
            objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C1235e.a(0.0f);
                c6994qI.t(objA2);
            }
            c1231c = (C1231c) objA2;
            c6994qI.Y(false);
            c6994qI.P(297795648);
            zC = c6994qI.C(g10) | c6994qI.C(c1231c);
            objA3 = c6994qI.A();
            if (zC) {
                z14 = z10;
                objA3 = new p308oi.a() { // from class: com.apple.android.music.player2.x0
                    @Override // p308oi.a
                    public final Object invoke() {
                        return C1699g.c(g10, null, null, new C0(c1231c, null, z14), 3);
                    }
                };
                c6994qI.t(objA3);
            } else {
                z14 = z10;
                objA3 = new p308oi.a() { // from class: com.apple.android.music.player2.x0
                    @Override // p308oi.a
                    public final Object invoke() {
                        return C1699g.c(g10, null, null, new C0(c1231c, null, z14), 3);
                    }
                };
                c6994qI.t(objA3);
            }
            aVar2 = (p308oi.a) objA3;
            c6994qI.Y(false);
            c6994qI.P(297804832);
            zC2 = c6994qI.C(null) | c6994qI.O(aVar2);
            objA4 = c6994qI.A();
            if (zC2) {
                objA4 = new z0(aVar2, null);
                c6994qI.t(objA4);
            } else {
                objA4 = new z0(aVar2, null);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            p506z0.V.g(null, (p308oi.p) objA4, c6994qI);
            if (z13) {
                j10 = aVar.f47265c;
            } else {
                j10 = aVar.f47266d;
            }
            c6994qI.P(297814596);
            if ((i12 & 896) == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            zO = z15 | c6994qI.O(aVar2);
            objA5 = c6994qI.A();
            if (zO) {
                objA5 = new Rb.F(onClick, 2, aVar2);
                c6994qI.t(objA5);
            } else {
                objA5 = new Rb.F(onClick, 2, aVar2);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            boolean z19 = z13;
            G.b(iVar, aVar, (p308oi.a) objA5, z19, H0.i.c(-1834824, true, new B0(z14, c1231c, aVar, j10), c6994qI), c6994q, (i12 & 14) | 24576 | ((i12 >> 6) & 112) | ((i12 >> 3) & 7168));
            z16 = z19;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.android.music.player2.y0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H.a aVar3 = aVar;
                    boolean z110 = z16;
                    D0.a(iVar, z10, onClick, aVar3, z110, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
