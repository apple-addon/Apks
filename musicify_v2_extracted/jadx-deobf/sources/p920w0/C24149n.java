package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p379S1.C5684H;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p963y0.C25259o;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24149n {
    /* JADX WARN: Code duplicated, block: B:101:0x0143  */
    /* JADX WARN: Code duplicated, block: B:104:0x014d  */
    /* JADX WARN: Code duplicated, block: B:118:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x018e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0196  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:127:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:130:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:134:0x021a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0232  */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105  */
    /* JADX WARN: Code duplicated, block: B:87:0x010d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0111  */
    /* JADX WARN: Code duplicated, block: B:92:0x011a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0125  */
    /* JADX INFO: renamed from: a */
    public static final void m30406a(final InterfaceC21222a interfaceC21222a, final C1852h c1852h, final InterfaceC4280i interfaceC4280i, final InterfaceC21237p interfaceC21237p, InterfaceC21237p interfaceC21237p2, final C1852h c1852h2, InterfaceC6991f0 interfaceC6991f0, long j10, long j11, long j12, long j13, float f10, C5684H c5684h, InterfaceC25604n interfaceC25604n, final int i10, final int i11, final int i12) {
        InterfaceC21222a interfaceC21222a2;
        int i13;
        C1852h c1852h3;
        InterfaceC4280i interfaceC4280i2;
        InterfaceC21237p interfaceC21237p3;
        InterfaceC21237p interfaceC21237p4;
        InterfaceC6991f0 interfaceC6991f1;
        boolean z10;
        long jM30426e;
        int i14;
        int i15;
        int i16;
        int i17;
        C5684H c5684h2;
        int i18;
        int i19;
        boolean z11;
        C25613q c25613q;
        final long j14;
        final long j15;
        final float f11;
        final C5684H c5684h3;
        final long j16;
        final InterfaceC21237p interfaceC21237p5;
        final long j17;
        final InterfaceC6991f0 interfaceC6991f2;
        C25550S0 c25550s0M31919a0;
        InterfaceC6991f0 interfaceC6991f0M30368b;
        int i20;
        int i21;
        int i22;
        float f12;
        C5684H c5684h4;
        long j18;
        long j19;
        long j20;
        long j21;
        int i23;
        int i24;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(94478519);
        if ((i10 & 6) == 0) {
            interfaceC21222a2 = interfaceC21222a;
            i13 = (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 4 : 2) | i10;
        } else {
            interfaceC21222a2 = interfaceC21222a;
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            c1852h3 = c1852h;
            i13 |= c25613qMo31819i.mo31797C(c1852h3) ? 32 : 16;
        } else {
            c1852h3 = c1852h;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i13 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
        } else {
            interfaceC4280i2 = interfaceC4280i;
        }
        int i25 = i10 & 3072;
        int i26 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i25 == 0) {
            interfaceC21237p3 = interfaceC21237p;
            i13 |= c25613qMo31819i.mo31797C(interfaceC21237p3) ? 2048 : 1024;
        } else {
            interfaceC21237p3 = interfaceC21237p;
        }
        int i27 = i13 | 24576;
        int i28 = 32 & i12;
        if (i28 == 0) {
            if ((196608 & i10) == 0) {
                interfaceC21237p4 = interfaceC21237p2;
                i27 |= c25613qMo31819i.mo31797C(interfaceC21237p4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i10 & 1572864) != 0) {
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i24 = 1048576;
                } else {
                    i24 = 524288;
                }
                i27 |= i24;
            }
            if ((i10 & 12582912) == 0) {
                z10 = true;
                if ((i12 & 128) == 0) {
                    interfaceC6991f1 = interfaceC6991f0;
                    int i29 = c25613qMo31819i.mo31809O(interfaceC6991f1) ? 8388608 : 4194304;
                    i27 |= i29;
                } else {
                    interfaceC6991f1 = interfaceC6991f0;
                }
                i27 |= i29;
            } else {
                interfaceC6991f1 = interfaceC6991f0;
                z10 = true;
            }
            if ((i10 & 100663296) == 0) {
                jM30426e = j10;
                if ((i12 & 256) == 0 || !c25613qMo31819i.mo31816f(jM30426e)) {
                    i23 = 33554432;
                } else {
                    i23 = 67108864;
                }
                i27 |= i23;
            } else {
                jM30426e = j10;
            }
            if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
                i27 |= 268435456;
            }
            if ((i11 & 6) == 0) {
                i14 = i11 | 2;
            } else {
                i14 = i11;
            }
            if ((i11 & 48) == 0) {
                i14 |= 16;
            }
            i15 = i14;
            i16 = i15 | C13449BR.showDescription;
            i17 = i12 & C16311C.ROLE_FLAG_EASY_TO_READ;
            if (i17 != 0) {
                i18 = i15 | 3456;
                c5684h2 = c5684h;
            } else if ((i11 & 3072) == 0) {
                c5684h2 = c5684h;
                if (!c25613qMo31819i.mo31809O(c5684h2)) {
                    i26 = 1024;
                }
                i18 = i16 | i26;
            } else {
                c5684h2 = c5684h;
                i18 = i16;
            }
            i19 = i27;
            if ((i27 & 306783379) == 306783378 || (i18 & 1171) != 1170) {
                z11 = z10;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i19 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i28 != 0) {
                        interfaceC21237p4 = null;
                    }
                    if ((i12 & 128) != 0) {
                        float f13 = C24045a.f80652a;
                        interfaceC6991f0M30368b = C24074d4.m30368b(C25259o.f86550d, c25613qMo31819i);
                        i20 = i19 & (-29360129);
                    } else {
                        interfaceC6991f0M30368b = interfaceC6991f1;
                        i20 = i19;
                    }
                    if ((256 & i12) != 0) {
                        float f14 = C24045a.f80652a;
                        jM30426e = C24173q0.m30426e(C25259o.f86549c, c25613qMo31819i);
                        i20 &= -234881025;
                    }
                    float f15 = C24045a.f80652a;
                    long jM30426e2 = C24173q0.m30426e(C25259o.f86555i, c25613qMo31819i);
                    i21 = (-1879048193) & i20;
                    long jM30426e3 = C24173q0.m30426e(C25259o.f86551e, c25613qMo31819i);
                    long jM30426e4 = C24173q0.m30426e(C25259o.f86553g, c25613qMo31819i);
                    i22 = i18 & (-127);
                    f12 = C24045a.f80652a;
                    if (i17 != 0) {
                        i22 = i22;
                        c5684h4 = new C5684H(7, false, false);
                    } else {
                        c5684h4 = c5684h;
                    }
                    j18 = jM30426e4;
                    j19 = jM30426e3;
                    j20 = jM30426e2;
                    j21 = jM30426e;
                } else {
                    c25613qMo31819i.mo31803I();
                    int i30 = (128 & i12) != 0 ? i19 & (-29360129) : i19;
                    if ((256 & i12) != 0) {
                        i30 &= -234881025;
                    }
                    i21 = i30 & (-1879048193);
                    i22 = i18 & (-127);
                    j20 = j11;
                    j19 = j12;
                    j18 = j13;
                    f12 = f10;
                    interfaceC6991f0M30368b = interfaceC6991f1;
                    j21 = jM30426e;
                    c5684h4 = c5684h2;
                }
                c25613qMo31819i.m31918Z();
                InterfaceC21237p interfaceC21237p6 = interfaceC21237p3;
                InterfaceC21237p interfaceC21237p7 = interfaceC21237p4;
                c25613q = c25613qMo31819i;
                C24133l.m30391c(interfaceC21222a2, c1852h3, interfaceC4280i2, interfaceC21237p6, interfaceC21237p7, c1852h2, interfaceC6991f0M30368b, j21, j20, j19, j18, f12, c5684h4, c25613q, i21 & 2147483646, i22 & 8190);
                interfaceC21237p5 = interfaceC21237p7;
                interfaceC6991f2 = interfaceC6991f0M30368b;
                j16 = j21;
                j17 = j20;
                j14 = j19;
                j15 = j18;
                f11 = f12;
                c5684h3 = c5684h4;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                j14 = j12;
                j15 = j13;
                f11 = f10;
                c5684h3 = c5684h;
                j16 = jM30426e;
                interfaceC21237p5 = interfaceC21237p4;
                j17 = j11;
                interfaceC6991f2 = interfaceC6991f1;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.m
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        int iM16738m2 = C13017o.m16738m(i11);
                        C1852h c1852h4 = c1852h;
                        C5684H c5684h5 = c5684h3;
                        int i31 = i12;
                        C24149n.m30406a(interfaceC21222a, c1852h4, interfaceC4280i, interfaceC21237p, interfaceC21237p5, c1852h2, interfaceC6991f2, j16, j17, j14, j15, f11, c5684h5, (InterfaceC25604n) obj, iM16738m, iM16738m2, i31);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i27 = 221184 | i13;
        interfaceC21237p4 = interfaceC21237p2;
        if ((i10 & 1572864) != 0) {
            if (c25613qMo31819i.mo31797C(c1852h2)) {
                i24 = 1048576;
            } else {
                i24 = 524288;
            }
            i27 |= i24;
        }
        if ((i10 & 12582912) == 0) {
            z10 = true;
            if ((i12 & 128) == 0) {
                interfaceC6991f1 = interfaceC6991f0;
                if (c25613qMo31819i.mo31809O(interfaceC6991f1)) {
                }
                i27 |= i29;
            } else {
                interfaceC6991f1 = interfaceC6991f0;
            }
            i27 |= i29;
        } else {
            interfaceC6991f1 = interfaceC6991f0;
            z10 = true;
        }
        if ((i10 & 100663296) == 0) {
            jM30426e = j10;
            if ((i12 & 256) == 0) {
                i23 = 33554432;
            } else {
                i23 = 33554432;
            }
            i27 |= i23;
        } else {
            jM30426e = j10;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i27 |= 268435456;
        }
        if ((i11 & 6) == 0) {
            i14 = i11 | 2;
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= 16;
        }
        i15 = i14;
        i16 = i15 | C13449BR.showDescription;
        i17 = i12 & C16311C.ROLE_FLAG_EASY_TO_READ;
        if (i17 != 0) {
            i18 = i15 | 3456;
            c5684h2 = c5684h;
        } else if ((i11 & 3072) == 0) {
            c5684h2 = c5684h;
            if (!c25613qMo31819i.mo31809O(c5684h2)) {
                i26 = 1024;
            }
            i18 = i16 | i26;
        } else {
            c5684h2 = c5684h;
            i18 = i16;
        }
        i19 = i27;
        if ((i27 & 306783379) == 306783378) {
            z11 = z10;
        } else {
            z11 = z10;
        }
        if (c25613qMo31819i.mo31829s(i19 & 1, z11)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i28 != 0) {
                    interfaceC21237p4 = null;
                }
                if ((i12 & 128) != 0) {
                    float f16 = C24045a.f80652a;
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25259o.f86550d, c25613qMo31819i);
                    i20 = i19 & (-29360129);
                } else {
                    interfaceC6991f0M30368b = interfaceC6991f1;
                    i20 = i19;
                }
                if ((256 & i12) != 0) {
                    float f17 = C24045a.f80652a;
                    jM30426e = C24173q0.m30426e(C25259o.f86549c, c25613qMo31819i);
                    i20 &= -234881025;
                }
                float f18 = C24045a.f80652a;
                long jM30426e5 = C24173q0.m30426e(C25259o.f86555i, c25613qMo31819i);
                i21 = (-1879048193) & i20;
                long jM30426e6 = C24173q0.m30426e(C25259o.f86551e, c25613qMo31819i);
                long jM30426e7 = C24173q0.m30426e(C25259o.f86553g, c25613qMo31819i);
                i22 = i18 & (-127);
                f12 = C24045a.f80652a;
                if (i17 != 0) {
                    i22 = i22;
                    c5684h4 = new C5684H(7, false, false);
                } else {
                    c5684h4 = c5684h;
                }
                j18 = jM30426e7;
                j19 = jM30426e6;
                j20 = jM30426e5;
                j21 = jM30426e;
            } else {
                if (i28 != 0) {
                    interfaceC21237p4 = null;
                }
                if ((i12 & 128) != 0) {
                    float f19 = C24045a.f80652a;
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25259o.f86550d, c25613qMo31819i);
                    i20 = i19 & (-29360129);
                } else {
                    interfaceC6991f0M30368b = interfaceC6991f1;
                    i20 = i19;
                }
                if ((256 & i12) != 0) {
                    float f110 = C24045a.f80652a;
                    jM30426e = C24173q0.m30426e(C25259o.f86549c, c25613qMo31819i);
                    i20 &= -234881025;
                }
                float f111 = C24045a.f80652a;
                long jM30426e8 = C24173q0.m30426e(C25259o.f86555i, c25613qMo31819i);
                i21 = (-1879048193) & i20;
                long jM30426e9 = C24173q0.m30426e(C25259o.f86551e, c25613qMo31819i);
                long jM30426e10 = C24173q0.m30426e(C25259o.f86553g, c25613qMo31819i);
                i22 = i18 & (-127);
                f12 = C24045a.f80652a;
                if (i17 != 0) {
                    i22 = i22;
                    c5684h4 = new C5684H(7, false, false);
                } else {
                    c5684h4 = c5684h;
                }
                j18 = jM30426e10;
                j19 = jM30426e9;
                j20 = jM30426e8;
                j21 = jM30426e;
            }
            c25613qMo31819i.m31918Z();
            InterfaceC21237p interfaceC21237p8 = interfaceC21237p3;
            InterfaceC21237p interfaceC21237p9 = interfaceC21237p4;
            c25613q = c25613qMo31819i;
            C24133l.m30391c(interfaceC21222a2, c1852h3, interfaceC4280i2, interfaceC21237p8, interfaceC21237p9, c1852h2, interfaceC6991f0M30368b, j21, j20, j19, j18, f12, c5684h4, c25613q, i21 & 2147483646, i22 & 8190);
            interfaceC21237p5 = interfaceC21237p9;
            interfaceC6991f2 = interfaceC6991f0M30368b;
            j16 = j21;
            j17 = j20;
            j14 = j19;
            j15 = j18;
            f11 = f12;
            c5684h3 = c5684h4;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            j14 = j12;
            j15 = j13;
            f11 = f10;
            c5684h3 = c5684h;
            j16 = jM30426e;
            interfaceC21237p5 = interfaceC21237p4;
            j17 = j11;
            interfaceC6991f2 = interfaceC6991f1;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C1852h c1852h4 = c1852h;
                    C5684H c5684h5 = c5684h3;
                    int i31 = i12;
                    C24149n.m30406a(interfaceC21222a, c1852h4, interfaceC4280i, interfaceC21237p, interfaceC21237p5, c1852h2, interfaceC6991f2, j16, j17, j14, j15, f11, c5684h5, (InterfaceC25604n) obj, iM16738m, iM16738m2, i31);
                    return Unit.f64582a;
                }
            };
        }
    }
}
