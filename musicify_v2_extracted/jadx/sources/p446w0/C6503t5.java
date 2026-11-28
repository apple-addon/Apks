package p446w0;

import F3.m;
import F9.b;
import I.C1246j0;
import J3.C1344j;
import K.C1565w;
import K.E;
import K.E0;
import O0.c;
import O0.h;
import O0.i;
import Q.k;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import V0.C2558y;
import V0.f0;
import Z.g;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p252m1.C5461o;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p447w1.C6557l;
import p486y0.A;
import p486y0.Q;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: w0.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6503t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f79775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f79776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1246j0<Float> f79777f;

    static {
        float f10 = Q.f84337p;
        f79772a = f10;
        f79773b = Q.f84346z;
        f79774c = Q.w;
        float f11 = Q.f84341t;
        f79775d = f11;
        f79776e = (f11 - f10) / 2;
        f79777f = new C1246j0<>(0);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0197  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void a(final boolean z10, final l lVar, i iVar, boolean z11, C6476p5 c6476p5, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        i iVar2;
        int i13;
        int i14;
        boolean z12;
        int i15;
        C6476p5 c6476p6;
        int i16;
        boolean z13;
        final boolean z14;
        final i iVar3;
        final C6476p5 c6476p7;
        S0 s0A0;
        int i17;
        i iVarA;
        int i18;
        C6476p5 c6476p8;
        i iVar4;
        boolean z15;
        C6464o0 c6464o0;
        C6476p5 c6476p9;
        Object objA;
        k kVar;
        k kVar2;
        int i19;
        int i20;
        C6994q c6994qI = interfaceC6988n.i(-263339167);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(lVar) ? 32 : 16;
        }
        int i21 = i11 & 4;
        if (i21 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            i13 = i12 | 3072;
            i14 = i11 & 16;
            if (i14 != 0) {
                if ((i10 & 24576) == 0) {
                    z12 = z11;
                    if (c6994qI.c(z12)) {
                        i15 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i15 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i13 |= i15;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        c6476p6 = c6476p5;
                        if (c6994qI.O(c6476p6)) {
                            i20 = 131072;
                        }
                        i13 |= i20;
                    } else {
                        c6476p6 = c6476p5;
                    }
                    i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i13 |= i20;
                } else {
                    c6476p6 = c6476p5;
                }
                i16 = i13 | 1572864;
                if ((599187 & i16) != 599186) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (c6994qI.s(i16 & 1, z13)) {
                    c6994qI.z0();
                    i17 = i10 & 1;
                    iVarA = i.a.f14365a;
                    if (i17 != 0 || c6994qI.g0()) {
                        if (i21 != 0) {
                            iVar2 = iVarA;
                        }
                        boolean z16 = i14 == 0 ? z12 : true;
                        if ((i11 & 32) != 0) {
                            c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                            c6476p9 = c6464o0.f79530j0;
                            if (c6476p9 == null) {
                                long jD = C6478q0.d(c6464o0, Q.f84336o);
                                long jD2 = C6478q0.d(c6464o0, Q.f84339r);
                                long j10 = C2558y.f23310h;
                                long jD3 = C6478q0.d(c6464o0, Q.f84338q);
                                long jD4 = C6478q0.d(c6464o0, Q.f84345y);
                                long jD5 = C6478q0.d(c6464o0, Q.f84322B);
                                long jD6 = C6478q0.d(c6464o0, Q.f84344x);
                                long jD7 = C6478q0.d(c6464o0, Q.f84321A);
                                long jB = C2558y.b(C6478q0.d(c6464o0, Q.f84323a), Q.f84324b);
                                long j11 = c6464o0.f79537p;
                                long jA = m.A(jB, j11);
                                long jD8 = C6478q0.d(c6464o0, Q.f84327e);
                                float f10 = Q.f84328f;
                                c6476p9 = new C6476p5(jD, jD2, j10, jD3, jD4, jD5, jD6, jD7, jA, m.A(C2558y.b(jD8, f10), j11), j10, m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84325c), Q.f84326d), j11), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84329g), Q.f84330h), j11), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84333k), f10), j11), m.A(C2558y.b(C6478q0.d(c6464o0, Q.l), f10), j11), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84331i), Q.f84332j), j11));
                                c6464o0.f79530j0 = c6476p9;
                            }
                            i16 &= -458753;
                            c6476p6 = c6476p9;
                        }
                        C6476p5 c6476p10 = c6476p6;
                        i18 = i16;
                        c6476p8 = c6476p10;
                        iVar4 = iVar2;
                        z15 = z16;
                    } else {
                        c6994qI.I();
                        if ((i11 & 32) != 0) {
                            i16 &= -458753;
                        }
                        C6476p5 c6476p11 = c6476p6;
                        i18 = i16;
                        c6476p8 = c6476p11;
                        iVar4 = iVar2;
                        z15 = z12;
                    }
                    c6994qI.Z();
                    c6994qI.P(1768604058);
                    objA = c6994qI.A();
                    if (objA == InterfaceC6988n.a.f86081a) {
                        objA = C1344j.c(c6994qI);
                    }
                    kVar = (k) objA;
                    c6994qI.Y(false);
                    if (lVar != null) {
                        C5461o c5461o = W1.f78708a;
                        kVar2 = kVar;
                        i19 = 2;
                        boolean z17 = z15;
                        iVarA = g.a(C6438k2.f79316a, z10, kVar2, z17, new C6557l(2), lVar);
                        z15 = z17;
                    } else {
                        kVar2 = kVar;
                        i19 = 2;
                    }
                    int i22 = i18 << 3;
                    int i23 = i18 >> 6;
                    b(C2062f1.l(C2062f1.w(iVar4.d1(iVarA), c.a.f14343e, i19), f79774c, f79775d), z10, z15, c6476p8, kVar2, C6391d4.b(Q.f84334m, c6994qI), c6994qI, (i22 & 112) | (i23 & 896) | (i23 & 7168) | (i22 & 57344));
                    iVar3 = iVar4;
                    z14 = z15;
                    c6476p7 = c6476p8;
                } else {
                    c6994qI.I();
                    z14 = z12;
                    iVar3 = iVar2;
                    c6476p7 = c6476p6;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: w0.r5
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            C6476p5 c6476p12 = c6476p7;
                            C6503t5.a(z10, lVar, iVar3, z14, c6476p12, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i13 = i12 | 27648;
            z12 = z11;
            if ((196608 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    c6476p6 = c6476p5;
                    if (c6994qI.O(c6476p6)) {
                        i20 = 131072;
                    }
                    i13 |= i20;
                } else {
                    c6476p6 = c6476p5;
                }
                i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i13 |= i20;
            } else {
                c6476p6 = c6476p5;
            }
            i16 = i13 | 1572864;
            if ((599187 & i16) != 599186) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (c6994qI.s(i16 & 1, z13)) {
                c6994qI.z0();
                i17 = i10 & 1;
                iVarA = i.a.f14365a;
                if (i17 != 0) {
                    if (i21 != 0) {
                        iVar2 = iVarA;
                    }
                    if (i14 == 0) {
                    }
                    if ((i11 & 32) != 0) {
                        c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                        c6476p9 = c6464o0.f79530j0;
                        if (c6476p9 == null) {
                            long jD9 = C6478q0.d(c6464o0, Q.f84336o);
                            long jD10 = C6478q0.d(c6464o0, Q.f84339r);
                            long j12 = C2558y.f23310h;
                            long jD11 = C6478q0.d(c6464o0, Q.f84338q);
                            long jD12 = C6478q0.d(c6464o0, Q.f84345y);
                            long jD13 = C6478q0.d(c6464o0, Q.f84322B);
                            long jD14 = C6478q0.d(c6464o0, Q.f84344x);
                            long jD15 = C6478q0.d(c6464o0, Q.f84321A);
                            long jB2 = C2558y.b(C6478q0.d(c6464o0, Q.f84323a), Q.f84324b);
                            long j13 = c6464o0.f79537p;
                            long jA2 = m.A(jB2, j13);
                            long jD16 = C6478q0.d(c6464o0, Q.f84327e);
                            float f11 = Q.f84328f;
                            c6476p9 = new C6476p5(jD9, jD10, j12, jD11, jD12, jD13, jD14, jD15, jA2, m.A(C2558y.b(jD16, f11), j13), j12, m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84325c), Q.f84326d), j13), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84329g), Q.f84330h), j13), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84333k), f11), j13), m.A(C2558y.b(C6478q0.d(c6464o0, Q.l), f11), j13), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84331i), Q.f84332j), j13));
                            c6464o0.f79530j0 = c6476p9;
                        }
                        i16 &= -458753;
                        c6476p6 = c6476p9;
                    }
                    C6476p5 c6476p12 = c6476p6;
                    i18 = i16;
                    c6476p8 = c6476p12;
                    iVar4 = iVar2;
                    z15 = z16;
                } else {
                    if (i21 != 0) {
                        iVar2 = iVarA;
                    }
                    if (i14 == 0) {
                    }
                    if ((i11 & 32) != 0) {
                        c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                        c6476p9 = c6464o0.f79530j0;
                        if (c6476p9 == null) {
                            long jD17 = C6478q0.d(c6464o0, Q.f84336o);
                            long jD18 = C6478q0.d(c6464o0, Q.f84339r);
                            long j14 = C2558y.f23310h;
                            long jD19 = C6478q0.d(c6464o0, Q.f84338q);
                            long jD110 = C6478q0.d(c6464o0, Q.f84345y);
                            long jD111 = C6478q0.d(c6464o0, Q.f84322B);
                            long jD112 = C6478q0.d(c6464o0, Q.f84344x);
                            long jD113 = C6478q0.d(c6464o0, Q.f84321A);
                            long jB3 = C2558y.b(C6478q0.d(c6464o0, Q.f84323a), Q.f84324b);
                            long j15 = c6464o0.f79537p;
                            long jA3 = m.A(jB3, j15);
                            long jD114 = C6478q0.d(c6464o0, Q.f84327e);
                            float f12 = Q.f84328f;
                            c6476p9 = new C6476p5(jD17, jD18, j14, jD19, jD110, jD111, jD112, jD113, jA3, m.A(C2558y.b(jD114, f12), j15), j14, m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84325c), Q.f84326d), j15), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84329g), Q.f84330h), j15), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84333k), f12), j15), m.A(C2558y.b(C6478q0.d(c6464o0, Q.l), f12), j15), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84331i), Q.f84332j), j15));
                            c6464o0.f79530j0 = c6476p9;
                        }
                        i16 &= -458753;
                        c6476p6 = c6476p9;
                    }
                    C6476p5 c6476p13 = c6476p6;
                    i18 = i16;
                    c6476p8 = c6476p13;
                    iVar4 = iVar2;
                    z15 = z16;
                }
                c6994qI.Z();
                c6994qI.P(1768604058);
                objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = C1344j.c(c6994qI);
                }
                kVar = (k) objA;
                c6994qI.Y(false);
                if (lVar != null) {
                    C5461o c5461o2 = W1.f78708a;
                    kVar2 = kVar;
                    i19 = 2;
                    boolean z18 = z15;
                    iVarA = g.a(C6438k2.f79316a, z10, kVar2, z18, new C6557l(2), lVar);
                    z15 = z18;
                } else {
                    kVar2 = kVar;
                    i19 = 2;
                }
                int i24 = i18 << 3;
                int i25 = i18 >> 6;
                b(C2062f1.l(C2062f1.w(iVar4.d1(iVarA), c.a.f14343e, i19), f79774c, f79775d), z10, z15, c6476p8, kVar2, C6391d4.b(Q.f84334m, c6994qI), c6994qI, (i24 & 112) | (i25 & 896) | (i25 & 7168) | (i24 & 57344));
                iVar3 = iVar4;
                z14 = z15;
                c6476p7 = c6476p8;
            } else {
                c6994qI.I();
                z14 = z12;
                iVar3 = iVar2;
                c6476p7 = c6476p6;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.r5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        C6476p5 c6476p14 = c6476p7;
                        C6503t5.a(z10, lVar, iVar3, z14, c6476p14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        i13 = i12 | 3072;
        i14 = i11 & 16;
        if (i14 != 0) {
            if ((i10 & 24576) == 0) {
                z12 = z11;
                if (c6994qI.c(z12)) {
                    i15 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i15;
            }
            if ((196608 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    c6476p6 = c6476p5;
                    if (c6994qI.O(c6476p6)) {
                        i20 = 131072;
                    }
                    i13 |= i20;
                } else {
                    c6476p6 = c6476p5;
                }
                i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i13 |= i20;
            } else {
                c6476p6 = c6476p5;
            }
            i16 = i13 | 1572864;
            if ((599187 & i16) != 599186) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (c6994qI.s(i16 & 1, z13)) {
                c6994qI.z0();
                i17 = i10 & 1;
                iVarA = i.a.f14365a;
                if (i17 != 0) {
                    if (i21 != 0) {
                        iVar2 = iVarA;
                    }
                    if (i14 == 0) {
                    }
                    if ((i11 & 32) != 0) {
                        c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                        c6476p9 = c6464o0.f79530j0;
                        if (c6476p9 == null) {
                            long jD115 = C6478q0.d(c6464o0, Q.f84336o);
                            long jD116 = C6478q0.d(c6464o0, Q.f84339r);
                            long j16 = C2558y.f23310h;
                            long jD117 = C6478q0.d(c6464o0, Q.f84338q);
                            long jD118 = C6478q0.d(c6464o0, Q.f84345y);
                            long jD119 = C6478q0.d(c6464o0, Q.f84322B);
                            long jD1110 = C6478q0.d(c6464o0, Q.f84344x);
                            long jD1111 = C6478q0.d(c6464o0, Q.f84321A);
                            long jB4 = C2558y.b(C6478q0.d(c6464o0, Q.f84323a), Q.f84324b);
                            long j17 = c6464o0.f79537p;
                            long jA4 = m.A(jB4, j17);
                            long jD1112 = C6478q0.d(c6464o0, Q.f84327e);
                            float f13 = Q.f84328f;
                            c6476p9 = new C6476p5(jD115, jD116, j16, jD117, jD118, jD119, jD1110, jD1111, jA4, m.A(C2558y.b(jD1112, f13), j17), j16, m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84325c), Q.f84326d), j17), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84329g), Q.f84330h), j17), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84333k), f13), j17), m.A(C2558y.b(C6478q0.d(c6464o0, Q.l), f13), j17), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84331i), Q.f84332j), j17));
                            c6464o0.f79530j0 = c6476p9;
                        }
                        i16 &= -458753;
                        c6476p6 = c6476p9;
                    }
                    C6476p5 c6476p14 = c6476p6;
                    i18 = i16;
                    c6476p8 = c6476p14;
                    iVar4 = iVar2;
                    z15 = z16;
                } else {
                    if (i21 != 0) {
                        iVar2 = iVarA;
                    }
                    if (i14 == 0) {
                    }
                    if ((i11 & 32) != 0) {
                        c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                        c6476p9 = c6464o0.f79530j0;
                        if (c6476p9 == null) {
                            long jD1113 = C6478q0.d(c6464o0, Q.f84336o);
                            long jD1114 = C6478q0.d(c6464o0, Q.f84339r);
                            long j18 = C2558y.f23310h;
                            long jD1115 = C6478q0.d(c6464o0, Q.f84338q);
                            long jD1116 = C6478q0.d(c6464o0, Q.f84345y);
                            long jD1117 = C6478q0.d(c6464o0, Q.f84322B);
                            long jD1118 = C6478q0.d(c6464o0, Q.f84344x);
                            long jD1119 = C6478q0.d(c6464o0, Q.f84321A);
                            long jB5 = C2558y.b(C6478q0.d(c6464o0, Q.f84323a), Q.f84324b);
                            long j19 = c6464o0.f79537p;
                            long jA5 = m.A(jB5, j19);
                            long jD11110 = C6478q0.d(c6464o0, Q.f84327e);
                            float f14 = Q.f84328f;
                            c6476p9 = new C6476p5(jD1113, jD1114, j18, jD1115, jD1116, jD1117, jD1118, jD1119, jA5, m.A(C2558y.b(jD11110, f14), j19), j18, m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84325c), Q.f84326d), j19), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84329g), Q.f84330h), j19), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84333k), f14), j19), m.A(C2558y.b(C6478q0.d(c6464o0, Q.l), f14), j19), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84331i), Q.f84332j), j19));
                            c6464o0.f79530j0 = c6476p9;
                        }
                        i16 &= -458753;
                        c6476p6 = c6476p9;
                    }
                    C6476p5 c6476p15 = c6476p6;
                    i18 = i16;
                    c6476p8 = c6476p15;
                    iVar4 = iVar2;
                    z15 = z16;
                }
                c6994qI.Z();
                c6994qI.P(1768604058);
                objA = c6994qI.A();
                if (objA == InterfaceC6988n.a.f86081a) {
                    objA = C1344j.c(c6994qI);
                }
                kVar = (k) objA;
                c6994qI.Y(false);
                if (lVar != null) {
                    C5461o c5461o3 = W1.f78708a;
                    kVar2 = kVar;
                    i19 = 2;
                    boolean z19 = z15;
                    iVarA = g.a(C6438k2.f79316a, z10, kVar2, z19, new C6557l(2), lVar);
                    z15 = z19;
                } else {
                    kVar2 = kVar;
                    i19 = 2;
                }
                int i26 = i18 << 3;
                int i27 = i18 >> 6;
                b(C2062f1.l(C2062f1.w(iVar4.d1(iVarA), c.a.f14343e, i19), f79774c, f79775d), z10, z15, c6476p8, kVar2, C6391d4.b(Q.f84334m, c6994qI), c6994qI, (i26 & 112) | (i27 & 896) | (i27 & 7168) | (i26 & 57344));
                iVar3 = iVar4;
                z14 = z15;
                c6476p7 = c6476p8;
            } else {
                c6994qI.I();
                z14 = z12;
                iVar3 = iVar2;
                c6476p7 = c6476p6;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.r5
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        C6476p5 c6476p16 = c6476p7;
                        C6503t5.a(z10, lVar, iVar3, z14, c6476p16, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 = i12 | 27648;
        z12 = z11;
        if ((196608 & i10) == 0) {
            if ((i11 & 32) == 0) {
                c6476p6 = c6476p5;
                if (c6994qI.O(c6476p6)) {
                    i20 = 131072;
                }
                i13 |= i20;
            } else {
                c6476p6 = c6476p5;
            }
            i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i13 |= i20;
        } else {
            c6476p6 = c6476p5;
        }
        i16 = i13 | 1572864;
        if ((599187 & i16) != 599186) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (c6994qI.s(i16 & 1, z13)) {
            c6994qI.z0();
            i17 = i10 & 1;
            iVarA = i.a.f14365a;
            if (i17 != 0) {
                if (i21 != 0) {
                    iVar2 = iVarA;
                }
                if (i14 == 0) {
                }
                if ((i11 & 32) != 0) {
                    c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                    c6476p9 = c6464o0.f79530j0;
                    if (c6476p9 == null) {
                        long jD11111 = C6478q0.d(c6464o0, Q.f84336o);
                        long jD11112 = C6478q0.d(c6464o0, Q.f84339r);
                        long j110 = C2558y.f23310h;
                        long jD11113 = C6478q0.d(c6464o0, Q.f84338q);
                        long jD11114 = C6478q0.d(c6464o0, Q.f84345y);
                        long jD11115 = C6478q0.d(c6464o0, Q.f84322B);
                        long jD11116 = C6478q0.d(c6464o0, Q.f84344x);
                        long jD11117 = C6478q0.d(c6464o0, Q.f84321A);
                        long jB6 = C2558y.b(C6478q0.d(c6464o0, Q.f84323a), Q.f84324b);
                        long j111 = c6464o0.f79537p;
                        long jA6 = m.A(jB6, j111);
                        long jD11118 = C6478q0.d(c6464o0, Q.f84327e);
                        float f15 = Q.f84328f;
                        c6476p9 = new C6476p5(jD11111, jD11112, j110, jD11113, jD11114, jD11115, jD11116, jD11117, jA6, m.A(C2558y.b(jD11118, f15), j111), j110, m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84325c), Q.f84326d), j111), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84329g), Q.f84330h), j111), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84333k), f15), j111), m.A(C2558y.b(C6478q0.d(c6464o0, Q.l), f15), j111), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84331i), Q.f84332j), j111));
                        c6464o0.f79530j0 = c6476p9;
                    }
                    i16 &= -458753;
                    c6476p6 = c6476p9;
                }
                C6476p5 c6476p16 = c6476p6;
                i18 = i16;
                c6476p8 = c6476p16;
                iVar4 = iVar2;
                z15 = z16;
            } else {
                if (i21 != 0) {
                    iVar2 = iVarA;
                }
                if (i14 == 0) {
                }
                if ((i11 & 32) != 0) {
                    c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
                    c6476p9 = c6464o0.f79530j0;
                    if (c6476p9 == null) {
                        long jD11119 = C6478q0.d(c6464o0, Q.f84336o);
                        long jD111110 = C6478q0.d(c6464o0, Q.f84339r);
                        long j112 = C2558y.f23310h;
                        long jD111111 = C6478q0.d(c6464o0, Q.f84338q);
                        long jD111112 = C6478q0.d(c6464o0, Q.f84345y);
                        long jD111113 = C6478q0.d(c6464o0, Q.f84322B);
                        long jD111114 = C6478q0.d(c6464o0, Q.f84344x);
                        long jD111115 = C6478q0.d(c6464o0, Q.f84321A);
                        long jB7 = C2558y.b(C6478q0.d(c6464o0, Q.f84323a), Q.f84324b);
                        long j113 = c6464o0.f79537p;
                        long jA7 = m.A(jB7, j113);
                        long jD111116 = C6478q0.d(c6464o0, Q.f84327e);
                        float f16 = Q.f84328f;
                        c6476p9 = new C6476p5(jD11119, jD111110, j112, jD111111, jD111112, jD111113, jD111114, jD111115, jA7, m.A(C2558y.b(jD111116, f16), j113), j112, m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84325c), Q.f84326d), j113), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84329g), Q.f84330h), j113), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84333k), f16), j113), m.A(C2558y.b(C6478q0.d(c6464o0, Q.l), f16), j113), m.A(C2558y.b(C6478q0.d(c6464o0, Q.f84331i), Q.f84332j), j113));
                        c6464o0.f79530j0 = c6476p9;
                    }
                    i16 &= -458753;
                    c6476p6 = c6476p9;
                }
                C6476p5 c6476p17 = c6476p6;
                i18 = i16;
                c6476p8 = c6476p17;
                iVar4 = iVar2;
                z15 = z16;
            }
            c6994qI.Z();
            c6994qI.P(1768604058);
            objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = C1344j.c(c6994qI);
            }
            kVar = (k) objA;
            c6994qI.Y(false);
            if (lVar != null) {
                C5461o c5461o4 = W1.f78708a;
                kVar2 = kVar;
                i19 = 2;
                boolean z110 = z15;
                iVarA = g.a(C6438k2.f79316a, z10, kVar2, z110, new C6557l(2), lVar);
                z15 = z110;
            } else {
                kVar2 = kVar;
                i19 = 2;
            }
            int i28 = i18 << 3;
            int i29 = i18 >> 6;
            b(C2062f1.l(C2062f1.w(iVar4.d1(iVarA), c.a.f14343e, i19), f79774c, f79775d), z10, z15, c6476p8, kVar2, C6391d4.b(Q.f84334m, c6994qI), c6994qI, (i28 & 112) | (i29 & 896) | (i29 & 7168) | (i28 & 57344));
            iVar3 = iVar4;
            z14 = z15;
            c6476p7 = c6476p8;
        } else {
            c6994qI.I();
            z14 = z12;
            iVar3 = iVar2;
            c6476p7 = c6476p6;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.r5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    C6476p5 c6476p18 = c6476p7;
                    C6503t5.a(z10, lVar, iVar3, z14, c6476p18, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final i iVar, final boolean z10, final boolean z11, final C6476p5 c6476p5, final k kVar, final f0 f0Var, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        long j10;
        long j11;
        long j12;
        long j13;
        C6994q c6994qI = interfaceC6988n.i(-670917213);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.c(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(c6476p5) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(null) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.O(kVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(f0Var) ? 1048576 : 524288;
        }
        if (c6994qI.s(i11 & 1, (599187 & i11) != 599186)) {
            if (z11) {
                j10 = z10 ? c6476p5.f79614b : c6476p5.f79618f;
            } else {
                j10 = z10 ? c6476p5.f79622j : c6476p5.f79625n;
            }
            if (z11) {
                j11 = z10 ? c6476p5.f79613a : c6476p5.f79617e;
            } else {
                j11 = z10 ? c6476p5.f79621i : c6476p5.f79624m;
            }
            f0 f0VarB = C6391d4.b(Q.f84343v, c6994qI);
            float f10 = Q.f84342u;
            if (!z11) {
                j12 = j11;
                j13 = z10 ? c6476p5.f79623k : c6476p5.f79626o;
            } else if (z10) {
                j12 = j11;
                j13 = c6476p5.f79615c;
            } else {
                j12 = j11;
                j13 = c6476p5.f79619g;
            }
            i iVarB = C1565w.b(E.a(f10, j13, iVar, f0VarB), j10, f0VarB);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                b.b(iK, c6994qI, iK, bVar);
            }
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            i iVarB2 = C1565w.b(E0.a(C2086q.f18836a.a(i.a.f14365a, c.a.f14342d).d1(new T5(kVar, z10, U2.b(A.FastSpatial, c6994qI))), kVar, C3.a(Q.f84340s / 2, 4, 0L, false)), j12, f0Var);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(c.a.f14343e, false);
            int iK2 = c6994qI.K();
            J0 j0T2 = c6994qI.T();
            i iVarC2 = h.c(iVarB2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK2))) {
                b.b(iK2, c6994qI, iK2, bVar);
            }
            H1.c(iVarC2, dVar, c6994qI);
            c6994qI.P(1236071411);
            c6994qI.Y(false);
            c6994qI.Y(true);
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.s5
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    k kVar2 = kVar;
                    f0 f0Var2 = f0Var;
                    C6503t5.b(iVar, z10, z11, c6476p5, kVar2, f0Var2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
