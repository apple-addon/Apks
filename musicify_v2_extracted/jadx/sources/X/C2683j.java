package X;

import F7.C1124c;
import I.A0;
import I.B0;
import K.X0;
import K.r1;
import Nj.C1699g;
import O.C1779v;
import O.D0;
import O.InterfaceC1775t;
import O.v1;
import S.T0;
import W.C2653m;
import W.o0;
import W.p0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p447w1.C6546a;
import p447w1.C6561p;
import p506z0.C6955a1;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: renamed from: X.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2683j {
    /* JADX WARN: Code duplicated, block: B:243:0x0378 A[PHI: r11
      0x0378: PHI (r11v66 int) = (r11v64 int), (r11v67 int) binds: [B:242:0x0376, B:238:0x036f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:250:0x0396  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:254:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:266:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:269:0x03df  */
    /* JADX WARN: Code duplicated, block: B:270:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:273:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:274:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:280:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:283:0x0410  */
    /* JADX WARN: Code duplicated, block: B:284:0x0413  */
    /* JADX WARN: Code duplicated, block: B:288:0x0422  */
    /* JADX WARN: Code duplicated, block: B:291:0x0431  */
    /* JADX WARN: Code duplicated, block: B:310:0x0475  */
    /* JADX WARN: Code duplicated, block: B:312:0x048a  */
    /* JADX WARN: Code duplicated, block: B:315:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:316:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:318:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:319:0x04c0  */
    public static final void a(final O0.i iVar, C2677d c2677d, final T0 t9, final D0 d10, final v1 v1Var, final boolean z10, final X0 x10, int i10, final float f10, final InterfaceC2687n interfaceC2687n, C2674a c2674a, final p308oi.l lVar, final O0.e.b bVar, final P.o.a aVar, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        int i14;
        P.o.a aVar2;
        C2674a c2674a2;
        C6994q c6994q;
        int i15;
        boolean z11;
        boolean zO;
        Object i16;
        final Nj.G g10;
        int i17;
        D0 d11;
        D0 d12;
        boolean z12;
        boolean zC;
        Object objA;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objA2;
        InterfaceC1775t interfaceC1775t;
        boolean z16;
        boolean zO2;
        Object objA3;
        O0.i.a aVar3;
        O0.i iVarA;
        O0.i iVarA2;
        final boolean z17;
        O0.i iVarD1;
        boolean z18;
        Object objA4;
        final C2677d c2677d2 = c2677d;
        O0.e.a aVar4 = O0.c.a.f14351n;
        C6994q c6994qI = interfaceC6988n.i(-572816025);
        if ((i11 & 6) == 0) {
            i13 = i11 | (c6994qI.O(iVar) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(c2677d2) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.O(t9) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c6994qI.c(false) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i18 = i11 & 24576;
        int i19 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        if (i18 == 0) {
            i13 |= c6994qI.e(d10.ordinal()) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : 8192;
        }
        int i20 = i11 & 196608;
        int i21 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i20 == 0) {
            i13 |= c6994qI.O(v1Var) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c6994qI.c(z10) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= c6994qI.O(x10) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= c6994qI.e(i10) ? 67108864 : 33554432;
        }
        if ((i11 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c6994qI.d(f10) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (c6994qI.O(interfaceC2687n) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c6994qI.C(c2674a) ? 32 : 16;
        }
        if ((i12 & BR.showDescription) == 0) {
            i14 |= c6994qI.C(lVar) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= c6994qI.O(aVar4) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 24576) == 0) {
            if (c6994qI.O(bVar)) {
                i19 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            i14 |= i19;
        }
        if ((i12 & 196608) == 0) {
            aVar2 = aVar;
            if (c6994qI.O(aVar2)) {
                i21 = 131072;
            }
            i14 |= i21;
        } else {
            aVar2 = aVar;
        }
        if ((i12 & 1572864) == 0) {
            i14 |= c6994qI.C(hVar) ? 1048576 : 524288;
        }
        int i22 = i14;
        if (c6994qI.s(i13 & 1, ((i13 & 306783379) == 306783378 && (599187 & i22) == 599186) ? false : true)) {
            if (i10 < 0) {
                R.d.a("beyondViewportPageCount should be greater than or equal to 0, you selected " + i10);
            }
            int i23 = i13 & 112;
            boolean z19 = i23 == 32;
            Object objA5 = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z19 || objA5 == c0912a) {
                objA5 = new C1124c(c2677d2, 3);
                c6994qI.t(objA5);
            }
            p308oi.a aVar5 = (p308oi.a) objA5;
            int i24 = i13 >> 3;
            int i25 = i24 & 14;
            int i26 = i22 >> 15;
            int i27 = i25 | (i26 & 112) | (i22 & 896);
            InterfaceC7000t0 interfaceC7000t0J = C4.f.j(hVar, c6994qI);
            InterfaceC7000t0 interfaceC7000t0J2 = C4.f.j(lVar, c6994qI);
            boolean zO3 = ((((i27 & 14) ^ 6) > 4 && c6994qI.O(c2677d2)) || (i27 & 6) == 4) | c6994qI.O(interfaceC7000t0J) | c6994qI.O(interfaceC7000t0J2) | c6994qI.O(aVar5);
            Object objA6 = c6994qI.A();
            if (zO3 || objA6 == c0912a) {
                C6955a1 c6955a1 = C6955a1.f85997a;
                objA6 = new C2682i(C4.f.g(new C2680g(C4.f.g(new C2679f(interfaceC7000t0J, interfaceC7000t0J2, aVar5, 0), c6955a1), 0, c2677d2), c6955a1), D1.class, "value", "getValue()Ljava/lang/Object;", 0);
                c6994qI.t(objA6);
            }
            p445vi.m mVar = (p445vi.m) objA6;
            Object objA7 = c6994qI.A();
            if (objA7 == c0912a) {
                p506z0.S s10 = p506z0.V.f85954a;
                objA7 = B0.f(c6994qI.p(), c6994qI);
            }
            Nj.G g11 = (Nj.G) objA7;
            boolean z20 = i23 == 32;
            Object objA8 = c6994qI.A();
            if (z20 || objA8 == c0912a) {
                objA8 = new A0(c2677d2, 2);
                c6994qI.t(objA8);
            }
            p308oi.a aVar6 = (p308oi.a) objA8;
            int i28 = i13 >> 9;
            int i29 = (i13 & 65520) | (i28 & 458752) | (i28 & 3670016) | ((i22 << 21) & 29360128);
            int i30 = i22 << 15;
            int i31 = i29 | (i30 & 234881024) | (i30 & 1879048192);
            boolean zO4 = ((((i31 & 896) ^ BR.showDescription) > 256 && c6994qI.O(t9)) || (i31 & BR.showDescription) == 256) | ((((i31 & 112) ^ 48) > 32 && c6994qI.O(c2677d2)) || (i31 & 48) == 32) | ((((i31 & 7168) ^ 3072) > 2048 && c6994qI.c(false)) || (i31 & 3072) == 2048) | ((((57344 & i31) ^ 24576) > 16384 && c6994qI.e(d10.ordinal())) || (i31 & 24576) == 16384) | ((((i31 & 234881024) ^ 100663296) > 67108864 && c6994qI.O(aVar4)) || (i31 & 100663296) == 67108864) | ((((i31 & 1879048192) ^ com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) > 536870912 && c6994qI.O(bVar)) || (i31 & com.google.android.exoplayer2.C.ENCODING_PCM_32BIT) == 536870912) | ((((i31 & 3670016) ^ 1572864) > 1048576 && c6994qI.d(f10)) || (i31 & 1572864) == 1048576) | ((((i31 & 29360128) ^ 12582912) > 8388608 && c6994qI.O(interfaceC2687n)) || (i31 & 12582912) == 8388608) | ((((i26 & 14) ^ 6) > 4 && c6994qI.O(aVar2)) || (i26 & 6) == 4) | c6994qI.O(aVar6);
            if (((i31 & 458752) ^ 196608) > 131072) {
                i15 = i10;
                if (c6994qI.e(i15)) {
                    z11 = true;
                }
                zO = z11 | zO4 | c6994qI.O(g11);
                Object objA9 = c6994qI.A();
                if (!zO || objA9 == c0912a) {
                    g10 = g11;
                    i17 = 4;
                    c2677d2 = c2677d;
                    c6994q = c6994qI;
                    d11 = d10;
                    i16 = new I(c2677d2, d11, t9, f10, interfaceC2687n, mVar, aVar6, bVar, i15, aVar2, g10);
                    c6994q.t(i16);
                } else {
                    g10 = g11;
                    i17 = 4;
                    i16 = objA9;
                    c6994q = c6994qI;
                    c2677d2 = c2677d;
                    d11 = d10;
                }
                W.V v9 = (W.V) i16;
                d12 = D0.Vertical;
                if (d11 == d12) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zC = (((i25 ^ 6) <= i17 && c6994q.O(c2677d2)) || (i24 & 6) == i17) | c6994q.c(z12);
                objA = c6994q.A();
                if (zC || objA == c0912a) {
                    objA = new C2684k(c2677d2, z12);
                    c6994q.t(objA);
                }
                o0 o0Var = (o0) objA;
                if (i23 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if ((i13 & 458752) == 131072) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z13 | z14;
                objA2 = c6994q.A();
                if (z15 || objA2 == c0912a) {
                    objA2 = new Z(v1Var, c2677d2);
                    c6994q.t(objA2);
                }
                Z z21 = (Z) objA2;
                interfaceC1775t = (InterfaceC1775t) c6994q.y(C1779v.f14272a);
                if (i23 == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zO2 = z16 | c6994q.O(interfaceC1775t);
                objA3 = c6994q.A();
                if (zO2 || objA3 == c0912a) {
                    objA3 = new C2689p(c2677d2, interfaceC1775t);
                    c6994q.t(objA3);
                }
                C2689p c2689p = (C2689p) objA3;
                aVar3 = O0.i.a.f14365a;
                if (z10) {
                    c6994q.P(-853822717);
                    int i32 = i25 | ((i13 >> 21) & 112);
                    z18 = ((((i32 & 14) ^ 6) <= i17 && c6994q.O(c2677d2)) || (i32 & 6) == i17) | ((((i32 & 112) ^ 48) <= 32 && c6994q.e(i15)) || (i32 & 48) == 32);
                    objA4 = c6994q.A();
                    if (z18 || objA4 == c0912a) {
                        objA4 = new C2688o(c2677d2, i15);
                        c6994q.t(objA4);
                    }
                    iVarA = C2653m.a((C2688o) objA4, c2677d2.f25253x, d11);
                    c6994q.Y(false);
                } else {
                    c6994q.P(-853392933);
                    c6994q.Y(false);
                    iVarA = aVar3;
                }
                iVarA2 = p0.a(iVar.d1(c2677d2.f25223A).d1(c2677d2.f25254y), mVar, o0Var, d11, z10);
                if (d11 == d12) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (z10) {
                    iVarD1 = iVarA2.d1(p447w1.v.b(aVar3, false, new p308oi.l() { // from class: X.u
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L l = (p447w1.L) obj;
                            boolean z22 = z17;
                            final C2677d c2677d3 = c2677d2;
                            final Nj.G g12 = g10;
                            if (z22) {
                                C2694v c2694v = new C2694v(c2677d3, 0, g12);
                                p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                                l.d(C6561p.f80175y, new C6546a(null, c2694v));
                                l.d(C6561p.f80150A, new C6546a(null, new C2695w(c2677d3, 0, g12)));
                            } else {
                                Sb.K k10 = new Sb.K(c2677d3, 1, g12);
                                p445vi.l<Object>[] lVarArr2 = p447w1.H.f80111a;
                                l.d(C6561p.f80176z, new C6546a(null, k10));
                                l.d(C6561p.f80151B, new C6546a(null, new p308oi.a() { // from class: X.x
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        boolean z23;
                                        C2677d c2677d4 = c2677d3;
                                        if (c2677d4.d()) {
                                            C1699g.c(g12, null, null, new C2698z(c2677d4, null), 3);
                                            z23 = true;
                                        } else {
                                            z23 = false;
                                        }
                                        return Boolean.valueOf(z23);
                                    }
                                }));
                            }
                            return Unit.f62964a;
                        }
                    }));
                } else {
                    iVarD1 = iVarA2.d1(aVar3);
                }
                c2674a2 = c2674a;
                W.U.a(mVar, p154h1.f.a(r1.a(iVarD1.d1(iVarA), c2677d2, d11, x10, z10, z21, c2677d2.f25248r, c2689p).d1(p173i1.M.b(aVar3, c2677d2, new C2681h(c2677d2))), c2674a2, null), c2677d2.f25252v, v9, c6994q, 0);
            } else {
                i15 = i10;
            }
            if ((i31 & 196608) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            zO = z11 | zO4 | c6994qI.O(g11);
            Object objA10 = c6994qI.A();
            if (zO) {
                g10 = g11;
                i17 = 4;
                c2677d2 = c2677d;
                c6994q = c6994qI;
                d11 = d10;
                i16 = new I(c2677d2, d11, t9, f10, interfaceC2687n, mVar, aVar6, bVar, i15, aVar2, g10);
                c6994q.t(i16);
            } else {
                g10 = g11;
                i17 = 4;
                c2677d2 = c2677d;
                c6994q = c6994qI;
                d11 = d10;
                i16 = new I(c2677d2, d11, t9, f10, interfaceC2687n, mVar, aVar6, bVar, i15, aVar2, g10);
                c6994q.t(i16);
            }
            W.V v10 = (W.V) i16;
            d12 = D0.Vertical;
            if (d11 == d12) {
                z12 = true;
            } else {
                z12 = false;
            }
            zC = (((i25 ^ 6) <= i17 && c6994q.O(c2677d2)) || (i24 & 6) == i17) | c6994q.c(z12);
            objA = c6994q.A();
            if (zC) {
                objA = new C2684k(c2677d2, z12);
                c6994q.t(objA);
            } else {
                objA = new C2684k(c2677d2, z12);
                c6994q.t(objA);
            }
            o0 o0Var2 = (o0) objA;
            if (i23 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((i13 & 458752) == 131072) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z13 | z14;
            objA2 = c6994q.A();
            if (z15) {
                objA2 = new Z(v1Var, c2677d2);
                c6994q.t(objA2);
            } else {
                objA2 = new Z(v1Var, c2677d2);
                c6994q.t(objA2);
            }
            Z z22 = (Z) objA2;
            interfaceC1775t = (InterfaceC1775t) c6994q.y(C1779v.f14272a);
            if (i23 == 32) {
                z16 = true;
            } else {
                z16 = false;
            }
            zO2 = z16 | c6994q.O(interfaceC1775t);
            objA3 = c6994q.A();
            if (zO2) {
                objA3 = new C2689p(c2677d2, interfaceC1775t);
                c6994q.t(objA3);
            } else {
                objA3 = new C2689p(c2677d2, interfaceC1775t);
                c6994q.t(objA3);
            }
            C2689p c2689p2 = (C2689p) objA3;
            aVar3 = O0.i.a.f14365a;
            if (z10) {
                c6994q.P(-853822717);
                int i33 = i25 | ((i13 >> 21) & 112);
                z18 = ((((i33 & 14) ^ 6) <= i17 && c6994q.O(c2677d2)) || (i33 & 6) == i17) | ((((i33 & 112) ^ 48) <= 32 && c6994q.e(i15)) || (i33 & 48) == 32);
                objA4 = c6994q.A();
                if (z18) {
                    objA4 = new C2688o(c2677d2, i15);
                    c6994q.t(objA4);
                } else {
                    objA4 = new C2688o(c2677d2, i15);
                    c6994q.t(objA4);
                }
                iVarA = C2653m.a((C2688o) objA4, c2677d2.f25253x, d11);
                c6994q.Y(false);
            } else {
                c6994q.P(-853392933);
                c6994q.Y(false);
                iVarA = aVar3;
            }
            iVarA2 = p0.a(iVar.d1(c2677d2.f25223A).d1(c2677d2.f25254y), mVar, o0Var2, d11, z10);
            if (d11 == d12) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (z10) {
                iVarD1 = iVarA2.d1(p447w1.v.b(aVar3, false, new p308oi.l() { // from class: X.u
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p447w1.L l = (p447w1.L) obj;
                        boolean z23 = z17;
                        final C2677d c2677d3 = c2677d2;
                        final Nj.G g12 = g10;
                        if (z23) {
                            C2694v c2694v = new C2694v(c2677d3, 0, g12);
                            p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                            l.d(C6561p.f80175y, new C6546a(null, c2694v));
                            l.d(C6561p.f80150A, new C6546a(null, new C2695w(c2677d3, 0, g12)));
                        } else {
                            Sb.K k10 = new Sb.K(c2677d3, 1, g12);
                            p445vi.l<Object>[] lVarArr2 = p447w1.H.f80111a;
                            l.d(C6561p.f80176z, new C6546a(null, k10));
                            l.d(C6561p.f80151B, new C6546a(null, new p308oi.a() { // from class: X.x
                                @Override // p308oi.a
                                public final Object invoke() {
                                    boolean z24;
                                    C2677d c2677d4 = c2677d3;
                                    if (c2677d4.d()) {
                                        C1699g.c(g12, null, null, new C2698z(c2677d4, null), 3);
                                        z24 = true;
                                    } else {
                                        z24 = false;
                                    }
                                    return Boolean.valueOf(z24);
                                }
                            }));
                        }
                        return Unit.f62964a;
                    }
                }));
            } else {
                iVarD1 = iVarA2.d1(aVar3);
            }
            c2674a2 = c2674a;
            W.U.a(mVar, p154h1.f.a(r1.a(iVarD1.d1(iVarA), c2677d2, d11, x10, z10, z22, c2677d2.f25248r, c2689p2).d1(p173i1.M.b(aVar3, c2677d2, new C2681h(c2677d2))), c2674a2, null), c2677d2.f25252v, v10, c6994q, 0);
        } else {
            c2674a2 = c2674a;
            c6994q = c6994qI;
            i15 = i10;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final int i34 = i15;
            final C2674a c2674a3 = c2674a2;
            final C2677d c2677d3 = c2677d2;
            s0A0.f85921d = new p308oi.p() { // from class: X.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                    T0 t10 = t9;
                    H0.h hVar2 = hVar;
                    C2683j.a(iVar, c2677d3, t10, d10, v1Var, z10, x10, i34, f10, interfaceC2687n, c2674a3, lVar, bVar, aVar, hVar2, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }
}
