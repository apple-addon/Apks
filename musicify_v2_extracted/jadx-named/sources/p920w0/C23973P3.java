package p920w0;

import android.view.View;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.EnumC4300n;
import p343Q7.C4751j;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5604k1;
import p377S.C5609m0;
import p377S.C5640w1;
import p377S.C5646y1;
import p377S.InterfaceC5631t1;
import p757m1.AbstractC20556y0;
import p757m1.C20479K0;
import p757m1.InterfaceC20485N0;
import p757m1.InterfaceC20506Z;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p941x0.C24816i0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.P3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23973P3 {

    /* JADX INFO: renamed from: a */
    public static final float f80252a = 16;

    /* JADX WARN: Code duplicated, block: B:100:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:76:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x010a  */
    /* JADX WARN: Code duplicated, block: B:78:0x010d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0110  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /* JADX WARN: Code duplicated, block: B:83:0x0116  */
    /* JADX WARN: Code duplicated, block: B:86:0x0121  */
    /* JADX WARN: Code duplicated, block: B:89:0x0130  */
    /* JADX WARN: Code duplicated, block: B:93:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:97:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0180  */
    /* JADX INFO: renamed from: a */
    public static final void m30318a(InterfaceC4280i interfaceC4280i, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C1852h c1852h4, int i10, long j10, long j11, C5604k1 c5604k1, final C1852h c1852h5, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        InterfaceC4280i interfaceC4280i2;
        int i13;
        C1852h c1852h6;
        int i14;
        C1852h c1852h7;
        int i15;
        int i16;
        long j12;
        boolean z10;
        int i17;
        long jM30423b;
        int i18;
        boolean z11;
        boolean z12;
        C25613q c25613q;
        final C1852h c1852h8;
        final InterfaceC4280i interfaceC4280i3;
        final C1852h c1852h9;
        final long j13;
        final int i19;
        final C5604k1 c5604k2;
        final C1852h c1852h10;
        final C1852h c1852h11;
        final long j14;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i4;
        C1852h c1852h12;
        C1852h c1852h13;
        C1852h c1852h14;
        long j15;
        C5604k1 c5604k3;
        int i20;
        int i21;
        boolean zMo31809O;
        Object objMo31795A;
        C24816i0 c24816i0;
        boolean zMo31809O2;
        Object objMo31795A2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1211482744);
        int i22 = i12 & 1;
        if (i22 != 0) {
            i13 = i11 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i11 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i13 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i11;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i13 = i11;
        }
        int i23 = i12 & 2;
        if (i23 == 0) {
            if ((i11 & 48) == 0) {
                c1852h6 = c1852h;
                i13 |= c25613qMo31819i.mo31797C(c1852h6) ? 32 : 16;
            }
            i14 = 4 & i12;
            if (i14 != 0) {
                if ((i11 & C13449BR.showDescription) == 0) {
                    c1852h7 = c1852h2;
                    if (c25613qMo31819i.mo31797C(c1852h7)) {
                        i15 = 256;
                    } else {
                        i15 = 128;
                    }
                    i13 |= i15;
                }
                i16 = i13 | 224256;
                if ((1572864 & i11) == 0) {
                    if ((i12 & 64) == 0) {
                        j12 = j10;
                        int i24 = c25613qMo31819i.mo31816f(j12) ? 1048576 : 524288;
                        i16 |= i24;
                    } else {
                        j12 = j10;
                    }
                    i16 |= i24;
                } else {
                    j12 = j10;
                }
                if ((i11 & 12582912) == 0) {
                    if ((i12 & 128) == 0) {
                        z10 = true;
                        i17 = i22;
                        jM30423b = j11;
                        int i25 = c25613qMo31819i.mo31816f(jM30423b) ? 8388608 : 4194304;
                        i16 |= i25;
                    } else {
                        z10 = true;
                        i17 = i22;
                        jM30423b = j11;
                    }
                    i16 |= i25;
                } else {
                    z10 = true;
                    i17 = i22;
                    jM30423b = j11;
                }
                i18 = i16 | 33554432;
                z11 = z10;
                if ((i18 & 306783379) != 306783378) {
                    z12 = z11;
                } else {
                    z12 = false;
                }
                if (c25613qMo31819i.mo31829s(i18 & 1, z12)) {
                    c25613qMo31819i.m31941z0();
                    if ((i11 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        if (i17 != 0) {
                            interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i4 = interfaceC4280i2;
                        }
                        if (i23 != 0) {
                            c1852h12 = C24194t0.f81566a;
                        } else {
                            c1852h12 = c1852h6;
                        }
                        if (i14 != 0) {
                            c1852h7 = C24194t0.f81567b;
                        }
                        c1852h13 = C24194t0.f81568c;
                        c1852h14 = C24194t0.f81569d;
                        if ((i12 & 64) != 0) {
                            j12 = ((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a)).f81343n;
                            i18 &= -3670017;
                        }
                        if ((128 & i12) != 0) {
                            jM30423b = C24173q0.m30423b(j12, c25613qMo31819i);
                            i18 &= -29360129;
                        }
                        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
                        j15 = jM30423b;
                        c5604k3 = new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b);
                        i20 = i18 & (-234881025);
                        i21 = 2;
                    } else {
                        c25613qMo31819i.mo31803I();
                        if ((i12 & 64) != 0) {
                            i18 &= -3670017;
                        }
                        if ((i12 & 128) != 0) {
                            i18 &= -29360129;
                        }
                        c1852h14 = c1852h4;
                        i21 = i10;
                        j15 = jM30423b;
                        interfaceC4280i4 = interfaceC4280i2;
                        c1852h12 = c1852h6;
                        c5604k3 = c5604k1;
                        i20 = i18 & (-234881025);
                        c1852h13 = c1852h3;
                    }
                    long j16 = j12;
                    c25613qMo31819i.m31918Z();
                    zMo31809O = c25613qMo31819i.mo31809O(c5604k3);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    if (zMo31809O || objMo31795A == c26305a) {
                        objMo31795A = new C24816i0(c5604k3);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c24816i0 = (C24816i0) objMo31795A;
                    zMo31809O2 = c25613qMo31819i.mo31809O(c24816i0) | c25613qMo31819i.mo31809O(c5604k3);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31809O2 || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C4751j(c24816i0, 5, c5604k3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    int i26 = i20 >> 12;
                    c25613q = c25613qMo31819i;
                    C24147m5.m30401a(C5646y1.m8248b(interfaceC4280i4, (InterfaceC21233l) objMo31795A2), null, j16, j15, 0.0f, 0.0f, null, C1853i.m3073c(848889571, true, new C23924I3(i21, c1852h12, c1852h5, c1852h13, c1852h14, c24816i0, c1852h7), c25613qMo31819i), c25613q, (i26 & 896) | 12582912 | (i26 & 7168), 114);
                    c1852h10 = c1852h13;
                    c5604k2 = c5604k3;
                    c1852h9 = c1852h12;
                    c1852h11 = c1852h7;
                    j14 = j15;
                    i19 = i21;
                    interfaceC4280i3 = interfaceC4280i4;
                    c1852h8 = c1852h14;
                    j13 = j16;
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31803I();
                    c1852h8 = c1852h4;
                    interfaceC4280i3 = interfaceC4280i2;
                    c1852h9 = c1852h6;
                    j13 = j12;
                    i19 = i10;
                    c5604k2 = c5604k1;
                    long j17 = jM30423b;
                    c1852h10 = c1852h3;
                    c1852h11 = c1852h7;
                    j14 = j17;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.E3
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i11 | 1);
                            C1852h c1852h15 = c1852h5;
                            int i27 = i12;
                            C23973P3.m30318a(interfaceC4280i3, c1852h9, c1852h11, c1852h10, c1852h8, i19, j13, j14, c5604k2, c1852h15, (InterfaceC25604n) obj, iM16738m, i27);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 |= C13449BR.showDescription;
            c1852h7 = c1852h2;
            i16 = i13 | 224256;
            if ((1572864 & i11) == 0) {
                if ((i12 & 64) == 0) {
                    j12 = j10;
                    if (c25613qMo31819i.mo31816f(j12)) {
                    }
                    i16 |= i24;
                } else {
                    j12 = j10;
                }
                i16 |= i24;
            } else {
                j12 = j10;
            }
            if ((i11 & 12582912) == 0) {
                if ((i12 & 128) == 0) {
                    z10 = true;
                    i17 = i22;
                    jM30423b = j11;
                    if (c25613qMo31819i.mo31816f(jM30423b)) {
                    }
                    i16 |= i25;
                } else {
                    z10 = true;
                    i17 = i22;
                    jM30423b = j11;
                }
                i16 |= i25;
            } else {
                z10 = true;
                i17 = i22;
                jM30423b = j11;
            }
            i18 = i16 | 33554432;
            z11 = z10;
            if ((i18 & 306783379) != 306783378) {
                z12 = z11;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i18 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i11 & 1) != 0) {
                    if (i17 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if (i23 != 0) {
                        c1852h12 = C24194t0.f81566a;
                    } else {
                        c1852h12 = c1852h6;
                    }
                    if (i14 != 0) {
                        c1852h7 = C24194t0.f81567b;
                    }
                    c1852h13 = C24194t0.f81568c;
                    c1852h14 = C24194t0.f81569d;
                    if ((i12 & 64) != 0) {
                        j12 = ((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a)).f81343n;
                        i18 &= -3670017;
                    }
                    if ((128 & i12) != 0) {
                        jM30423b = C24173q0.m30423b(j12, c25613qMo31819i);
                        i18 &= -29360129;
                    }
                    WeakHashMap<View, C5640w1> weakHashMap2 = C5640w1.f19107x;
                    j15 = jM30423b;
                    c5604k3 = new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b);
                    i20 = i18 & (-234881025);
                    i21 = 2;
                } else {
                    if (i17 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if (i23 != 0) {
                        c1852h12 = C24194t0.f81566a;
                    } else {
                        c1852h12 = c1852h6;
                    }
                    if (i14 != 0) {
                        c1852h7 = C24194t0.f81567b;
                    }
                    c1852h13 = C24194t0.f81568c;
                    c1852h14 = C24194t0.f81569d;
                    if ((i12 & 64) != 0) {
                        j12 = ((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a)).f81343n;
                        i18 &= -3670017;
                    }
                    if ((128 & i12) != 0) {
                        jM30423b = C24173q0.m30423b(j12, c25613qMo31819i);
                        i18 &= -29360129;
                    }
                    WeakHashMap<View, C5640w1> weakHashMap3 = C5640w1.f19107x;
                    j15 = jM30423b;
                    c5604k3 = new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b);
                    i20 = i18 & (-234881025);
                    i21 = 2;
                }
                long j18 = j12;
                c25613qMo31819i.m31918Z();
                zMo31809O = c25613qMo31819i.mo31809O(c5604k3);
                objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
                if (zMo31809O) {
                    objMo31795A = new C24816i0(c5604k3);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C24816i0(c5604k3);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c24816i0 = (C24816i0) objMo31795A;
                zMo31809O2 = c25613qMo31819i.mo31809O(c24816i0) | c25613qMo31819i.mo31809O(c5604k3);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O2) {
                    objMo31795A2 = new C4751j(c24816i0, 5, c5604k3);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C4751j(c24816i0, 5, c5604k3);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                int i27 = i20 >> 12;
                c25613q = c25613qMo31819i;
                C24147m5.m30401a(C5646y1.m8248b(interfaceC4280i4, (InterfaceC21233l) objMo31795A2), null, j18, j15, 0.0f, 0.0f, null, C1853i.m3073c(848889571, true, new C23924I3(i21, c1852h12, c1852h5, c1852h13, c1852h14, c24816i0, c1852h7), c25613qMo31819i), c25613q, (i27 & 896) | 12582912 | (i27 & 7168), 114);
                c1852h10 = c1852h13;
                c5604k2 = c5604k3;
                c1852h9 = c1852h12;
                c1852h11 = c1852h7;
                j14 = j15;
                i19 = i21;
                interfaceC4280i3 = interfaceC4280i4;
                c1852h8 = c1852h14;
                j13 = j18;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                c1852h8 = c1852h4;
                interfaceC4280i3 = interfaceC4280i2;
                c1852h9 = c1852h6;
                j13 = j12;
                i19 = i10;
                c5604k2 = c5604k1;
                long j19 = jM30423b;
                c1852h10 = c1852h3;
                c1852h11 = c1852h7;
                j14 = j19;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.E3
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        C1852h c1852h15 = c1852h5;
                        int i28 = i12;
                        C23973P3.m30318a(interfaceC4280i3, c1852h9, c1852h11, c1852h10, c1852h8, i19, j13, j14, c5604k2, c1852h15, (InterfaceC25604n) obj, iM16738m, i28);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 48;
        c1852h6 = c1852h;
        i14 = 4 & i12;
        if (i14 != 0) {
            if ((i11 & C13449BR.showDescription) == 0) {
                c1852h7 = c1852h2;
                if (c25613qMo31819i.mo31797C(c1852h7)) {
                    i15 = 256;
                } else {
                    i15 = 128;
                }
                i13 |= i15;
            }
            i16 = i13 | 224256;
            if ((1572864 & i11) == 0) {
                if ((i12 & 64) == 0) {
                    j12 = j10;
                    if (c25613qMo31819i.mo31816f(j12)) {
                    }
                    i16 |= i24;
                } else {
                    j12 = j10;
                }
                i16 |= i24;
            } else {
                j12 = j10;
            }
            if ((i11 & 12582912) == 0) {
                if ((i12 & 128) == 0) {
                    z10 = true;
                    i17 = i22;
                    jM30423b = j11;
                    if (c25613qMo31819i.mo31816f(jM30423b)) {
                    }
                    i16 |= i25;
                } else {
                    z10 = true;
                    i17 = i22;
                    jM30423b = j11;
                }
                i16 |= i25;
            } else {
                z10 = true;
                i17 = i22;
                jM30423b = j11;
            }
            i18 = i16 | 33554432;
            z11 = z10;
            if ((i18 & 306783379) != 306783378) {
                z12 = z11;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i18 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i11 & 1) != 0) {
                    if (i17 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if (i23 != 0) {
                        c1852h12 = C24194t0.f81566a;
                    } else {
                        c1852h12 = c1852h6;
                    }
                    if (i14 != 0) {
                        c1852h7 = C24194t0.f81567b;
                    }
                    c1852h13 = C24194t0.f81568c;
                    c1852h14 = C24194t0.f81569d;
                    if ((i12 & 64) != 0) {
                        j12 = ((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a)).f81343n;
                        i18 &= -3670017;
                    }
                    if ((128 & i12) != 0) {
                        jM30423b = C24173q0.m30423b(j12, c25613qMo31819i);
                        i18 &= -29360129;
                    }
                    WeakHashMap<View, C5640w1> weakHashMap4 = C5640w1.f19107x;
                    j15 = jM30423b;
                    c5604k3 = new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b);
                    i20 = i18 & (-234881025);
                    i21 = 2;
                } else {
                    if (i17 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if (i23 != 0) {
                        c1852h12 = C24194t0.f81566a;
                    } else {
                        c1852h12 = c1852h6;
                    }
                    if (i14 != 0) {
                        c1852h7 = C24194t0.f81567b;
                    }
                    c1852h13 = C24194t0.f81568c;
                    c1852h14 = C24194t0.f81569d;
                    if ((i12 & 64) != 0) {
                        j12 = ((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a)).f81343n;
                        i18 &= -3670017;
                    }
                    if ((128 & i12) != 0) {
                        jM30423b = C24173q0.m30423b(j12, c25613qMo31819i);
                        i18 &= -29360129;
                    }
                    WeakHashMap<View, C5640w1> weakHashMap5 = C5640w1.f19107x;
                    j15 = jM30423b;
                    c5604k3 = new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b);
                    i20 = i18 & (-234881025);
                    i21 = 2;
                }
                long j110 = j12;
                c25613qMo31819i.m31918Z();
                zMo31809O = c25613qMo31819i.mo31809O(c5604k3);
                objMo31795A = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
                if (zMo31809O) {
                    objMo31795A = new C24816i0(c5604k3);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C24816i0(c5604k3);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c24816i0 = (C24816i0) objMo31795A;
                zMo31809O2 = c25613qMo31819i.mo31809O(c24816i0) | c25613qMo31819i.mo31809O(c5604k3);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O2) {
                    objMo31795A2 = new C4751j(c24816i0, 5, c5604k3);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C4751j(c24816i0, 5, c5604k3);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                int i28 = i20 >> 12;
                c25613q = c25613qMo31819i;
                C24147m5.m30401a(C5646y1.m8248b(interfaceC4280i4, (InterfaceC21233l) objMo31795A2), null, j110, j15, 0.0f, 0.0f, null, C1853i.m3073c(848889571, true, new C23924I3(i21, c1852h12, c1852h5, c1852h13, c1852h14, c24816i0, c1852h7), c25613qMo31819i), c25613q, (i28 & 896) | 12582912 | (i28 & 7168), 114);
                c1852h10 = c1852h13;
                c5604k2 = c5604k3;
                c1852h9 = c1852h12;
                c1852h11 = c1852h7;
                j14 = j15;
                i19 = i21;
                interfaceC4280i3 = interfaceC4280i4;
                c1852h8 = c1852h14;
                j13 = j110;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                c1852h8 = c1852h4;
                interfaceC4280i3 = interfaceC4280i2;
                c1852h9 = c1852h6;
                j13 = j12;
                i19 = i10;
                c5604k2 = c5604k1;
                long j111 = jM30423b;
                c1852h10 = c1852h3;
                c1852h11 = c1852h7;
                j14 = j111;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.E3
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        C1852h c1852h15 = c1852h5;
                        int i29 = i12;
                        C23973P3.m30318a(interfaceC4280i3, c1852h9, c1852h11, c1852h10, c1852h8, i19, j13, j14, c5604k2, c1852h15, (InterfaceC25604n) obj, iM16738m, i29);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= C13449BR.showDescription;
        c1852h7 = c1852h2;
        i16 = i13 | 224256;
        if ((1572864 & i11) == 0) {
            if ((i12 & 64) == 0) {
                j12 = j10;
                if (c25613qMo31819i.mo31816f(j12)) {
                }
                i16 |= i24;
            } else {
                j12 = j10;
            }
            i16 |= i24;
        } else {
            j12 = j10;
        }
        if ((i11 & 12582912) == 0) {
            if ((i12 & 128) == 0) {
                z10 = true;
                i17 = i22;
                jM30423b = j11;
                if (c25613qMo31819i.mo31816f(jM30423b)) {
                }
                i16 |= i25;
            } else {
                z10 = true;
                i17 = i22;
                jM30423b = j11;
            }
            i16 |= i25;
        } else {
            z10 = true;
            i17 = i22;
            jM30423b = j11;
        }
        i18 = i16 | 33554432;
        z11 = z10;
        if ((i18 & 306783379) != 306783378) {
            z12 = z11;
        } else {
            z12 = false;
        }
        if (c25613qMo31819i.mo31829s(i18 & 1, z12)) {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) != 0) {
                if (i17 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if (i23 != 0) {
                    c1852h12 = C24194t0.f81566a;
                } else {
                    c1852h12 = c1852h6;
                }
                if (i14 != 0) {
                    c1852h7 = C24194t0.f81567b;
                }
                c1852h13 = C24194t0.f81568c;
                c1852h14 = C24194t0.f81569d;
                if ((i12 & 64) != 0) {
                    j12 = ((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a)).f81343n;
                    i18 &= -3670017;
                }
                if ((128 & i12) != 0) {
                    jM30423b = C24173q0.m30423b(j12, c25613qMo31819i);
                    i18 &= -29360129;
                }
                WeakHashMap<View, C5640w1> weakHashMap6 = C5640w1.f19107x;
                j15 = jM30423b;
                c5604k3 = new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b);
                i20 = i18 & (-234881025);
                i21 = 2;
            } else {
                if (i17 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if (i23 != 0) {
                    c1852h12 = C24194t0.f81566a;
                } else {
                    c1852h12 = c1852h6;
                }
                if (i14 != 0) {
                    c1852h7 = C24194t0.f81567b;
                }
                c1852h13 = C24194t0.f81568c;
                c1852h14 = C24194t0.f81569d;
                if ((i12 & 64) != 0) {
                    j12 = ((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a)).f81343n;
                    i18 &= -3670017;
                }
                if ((128 & i12) != 0) {
                    jM30423b = C24173q0.m30423b(j12, c25613qMo31819i);
                    i18 &= -29360129;
                }
                WeakHashMap<View, C5640w1> weakHashMap7 = C5640w1.f19107x;
                j15 = jM30423b;
                c5604k3 = new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b);
                i20 = i18 & (-234881025);
                i21 = 2;
            }
            long j112 = j12;
            c25613qMo31819i.m31918Z();
            zMo31809O = c25613qMo31819i.mo31809O(c5604k3);
            objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a4 = InterfaceC25604n.a.f87992a;
            if (zMo31809O) {
                objMo31795A = new C24816i0(c5604k3);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C24816i0(c5604k3);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c24816i0 = (C24816i0) objMo31795A;
            zMo31809O2 = c25613qMo31819i.mo31809O(c24816i0) | c25613qMo31819i.mo31809O(c5604k3);
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O2) {
                objMo31795A2 = new C4751j(c24816i0, 5, c5604k3);
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new C4751j(c24816i0, 5, c5604k3);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            int i29 = i20 >> 12;
            c25613q = c25613qMo31819i;
            C24147m5.m30401a(C5646y1.m8248b(interfaceC4280i4, (InterfaceC21233l) objMo31795A2), null, j112, j15, 0.0f, 0.0f, null, C1853i.m3073c(848889571, true, new C23924I3(i21, c1852h12, c1852h5, c1852h13, c1852h14, c24816i0, c1852h7), c25613qMo31819i), c25613q, (i29 & 896) | 12582912 | (i29 & 7168), 114);
            c1852h10 = c1852h13;
            c5604k2 = c5604k3;
            c1852h9 = c1852h12;
            c1852h11 = c1852h7;
            j14 = j15;
            i19 = i21;
            interfaceC4280i3 = interfaceC4280i4;
            c1852h8 = c1852h14;
            j13 = j112;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            c1852h8 = c1852h4;
            interfaceC4280i3 = interfaceC4280i2;
            c1852h9 = c1852h6;
            j13 = j12;
            i19 = i10;
            c5604k2 = c5604k1;
            long j113 = jM30423b;
            c1852h10 = c1852h3;
            c1852h11 = c1852h7;
            j14 = j113;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.E3
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    C1852h c1852h15 = c1852h5;
                    int i210 = i12;
                    C23973P3.m30318a(interfaceC4280i3, c1852h9, c1852h11, c1852h10, c1852h8, i19, j13, j14, c5604k2, c1852h15, (InterfaceC25604n) obj, iM16738m, i210);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30319b(final int i10, final C1852h c1852h, final C1852h c1852h2, final C1852h c1852h3, final C1852h c1852h4, final InterfaceC5631t1 interfaceC5631t1, final C1852h c1852h5, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-280287501);
        int i14 = i11 | (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | (c25613qMo31819i.mo31797C(c1852h) ? 32 : 16) | (c25613qMo31819i.mo31797C(c1852h2) ? 256 : 128) | (c25613qMo31819i.mo31797C(c1852h3) ? 2048 : 1024) | (c25613qMo31819i.mo31797C(c1852h4) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(interfaceC5631t1) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(c1852h5) ? 1048576 : 524288);
        if (c25613qMo31819i.mo31829s(i14 & 1, (599187 & i14) != 599186)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C23945L3();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final C23945L3 c23945l3 = (C23945L3) objMo31795A;
            boolean z10 = (i14 & 112) == 32;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C1852h(605195056, new C23966O3(c1852h), true);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A2;
            boolean z11 = (i14 & 7168) == 2048;
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C1852h(418899191, new C23959N3(c1852h3), true);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            final InterfaceC21237p interfaceC21237p2 = (InterfaceC21237p) objMo31795A3;
            boolean z12 = (57344 & i14) == 16384;
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C1852h(338600263, new C23952M3(c1852h4, 0), true);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            final InterfaceC21237p interfaceC21237p3 = (InterfaceC21237p) objMo31795A4;
            boolean z13 = (i14 & 896) == 256;
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A5 == c26305a) {
                objMo31795A5 = new C1852h(-1776388365, new C23931J3(c1852h2, c23945l3), true);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            final InterfaceC21237p interfaceC21237p4 = (InterfaceC21237p) objMo31795A5;
            boolean z14 = (i14 & 3670016) == 1048576;
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (z14 || objMo31795A6 == c26305a) {
                objMo31795A6 = new C1852h(-1731662488, new C23938K3(c1852h5), true);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            final InterfaceC21237p interfaceC21237p5 = (InterfaceC21237p) objMo31795A6;
            boolean zMo31809O = ((i14 & 458752) == 131072) | c25613qMo31819i.mo31809O(interfaceC21237p) | c25613qMo31819i.mo31809O(interfaceC21237p2) | c25613qMo31819i.mo31809O(interfaceC21237p3) | ((i14 & 14) == 4) | c25613qMo31819i.mo31809O(interfaceC21237p5) | c25613qMo31819i.mo31809O(interfaceC21237p4);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A7 == c26305a) {
                i12 = 1;
                i13 = 0;
                InterfaceC21237p interfaceC21237p6 = new InterfaceC21237p() { // from class: w0.F3
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        int i15;
                        int i16;
                        int iMo6324x0;
                        int iMo6324x1;
                        int i17;
                        C23887D1 c23887d1;
                        final Integer numValueOf;
                        int i18;
                        int iIntValue;
                        int iMo6324x2;
                        int iMo8132a;
                        final InterfaceC20485N0 interfaceC20485N0 = (InterfaceC20485N0) obj;
                        C4287a c4287a = (C4287a) obj2;
                        int iM6453h = C4287a.m6453h(c4287a.f14574a);
                        final int iM6452g = C4287a.m6452g(c4287a.f14574a);
                        long jM6446a = C4287a.m6446a(c4287a.f14574a, 0, 0, 0, 0, 10);
                        EnumC4300n layoutDirection = interfaceC20485N0.getLayoutDirection();
                        final InterfaceC5631t1 interfaceC5631t2 = interfaceC5631t1;
                        int iMo8134c = interfaceC5631t2.mo8134c(interfaceC20485N0, layoutDirection);
                        int iMo8133b = interfaceC5631t2.mo8133b(interfaceC20485N0, interfaceC20485N0.getLayoutDirection());
                        int iMo8132a2 = interfaceC5631t2.mo8132a(interfaceC20485N0);
                        final AbstractC20556y0 abstractC20556y0Mo27057z = ((InterfaceC20506Z) C10083v.m14446b0(interfaceC20485N0.mo27036S(EnumC23980Q3.TopBar, interfaceC21237p))).mo27057z(jM6446a);
                        int i19 = (-iMo8134c) - iMo8133b;
                        int i20 = -iMo8132a2;
                        final AbstractC20556y0 abstractC20556y0Mo27057z2 = ((InterfaceC20506Z) C10083v.m14446b0(interfaceC20485N0.mo27036S(EnumC23980Q3.Snackbar, interfaceC21237p2))).mo27057z(C4288b.m6467i(i19, i20, jM6446a));
                        final AbstractC20556y0 abstractC20556y0Mo27057z3 = ((InterfaceC20506Z) C10083v.m14446b0(interfaceC20485N0.mo27036S(EnumC23980Q3.Fab, interfaceC21237p3))).mo27057z(C4288b.m6467i(i19, i20, jM6446a));
                        int i21 = abstractC20556y0Mo27057z3.f66670a;
                        float f10 = C23973P3.f80252a;
                        int i22 = i10;
                        if (i21 == 0 && abstractC20556y0Mo27057z3.f66671b == 0) {
                            i16 = iM6453h;
                            c23887d1 = null;
                        } else {
                            int i23 = abstractC20556y0Mo27057z3.f66671b;
                            if (i22 == 0) {
                                i15 = iMo8134c;
                                i16 = iM6453h;
                                if (interfaceC20485N0.getLayoutDirection() == EnumC4300n.Ltr) {
                                    iMo6324x0 = interfaceC20485N0.mo6324x0(f10);
                                    i17 = iMo6324x0 + i15;
                                } else {
                                    iMo6324x1 = interfaceC20485N0.mo6324x0(f10);
                                    i17 = ((i16 - iMo6324x1) - i21) - iMo8133b;
                                }
                            } else {
                                i15 = iMo8134c;
                                i16 = iM6453h;
                                if (i22 != 2 && i22 != 3) {
                                    i17 = (((i16 - i21) + i15) - iMo8133b) / 2;
                                } else if (interfaceC20485N0.getLayoutDirection() == EnumC4300n.Ltr) {
                                    iMo6324x1 = interfaceC20485N0.mo6324x0(f10);
                                    i17 = ((i16 - iMo6324x1) - i21) - iMo8133b;
                                } else {
                                    iMo6324x0 = interfaceC20485N0.mo6324x0(f10);
                                    i17 = iMo6324x0 + i15;
                                }
                            }
                            c23887d1 = new C23887D1(i17, i23);
                        }
                        final AbstractC20556y0 abstractC20556y0Mo27057z4 = ((InterfaceC20506Z) C10083v.m14446b0(interfaceC20485N0.mo27036S(EnumC23980Q3.BottomBar, interfaceC21237p5))).mo27057z(jM6446a);
                        boolean z15 = abstractC20556y0Mo27057z4.f66670a == 0 && abstractC20556y0Mo27057z4.f66671b == 0;
                        if (c23887d1 != null) {
                            int i24 = c23887d1.f79817b;
                            if (z15 || i22 == 3) {
                                iMo6324x2 = interfaceC20485N0.mo6324x0(f10) + i24;
                                iMo8132a = interfaceC5631t2.mo8132a(interfaceC20485N0);
                            } else {
                                iMo6324x2 = abstractC20556y0Mo27057z4.f66671b + i24;
                                iMo8132a = interfaceC20485N0.mo6324x0(f10);
                            }
                            numValueOf = Integer.valueOf(iMo8132a + iMo6324x2);
                        } else {
                            numValueOf = null;
                        }
                        int i25 = abstractC20556y0Mo27057z2.f66671b;
                        if (i25 != 0) {
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                Integer numValueOf2 = z15 ? null : Integer.valueOf(abstractC20556y0Mo27057z4.f66671b);
                                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : interfaceC5631t2.mo8132a(interfaceC20485N0);
                            }
                            i18 = i25 + iIntValue;
                        } else {
                            i18 = 0;
                        }
                        C5609m0 c5609m0 = new C5609m0(interfaceC5631t2, interfaceC20485N0);
                        final C23887D1 c23887d2 = c23887d1;
                        c23945l3.f80134b.setValue(new C5559T0(C5550O0.m8146d(c5609m0, interfaceC20485N0.getLayoutDirection()), (abstractC20556y0Mo27057z.f66670a == 0 && abstractC20556y0Mo27057z.f66671b == 0) ? c5609m0.mo8156d() : interfaceC20485N0.mo6322q1(abstractC20556y0Mo27057z.f66671b), C5550O0.m8145c(c5609m0, interfaceC20485N0.getLayoutDirection()), z15 ? c5609m0.mo8153a() : interfaceC20485N0.mo6322q1(abstractC20556y0Mo27057z4.f66671b)));
                        final AbstractC20556y0 abstractC20556y0Mo27057z5 = ((InterfaceC20506Z) C10083v.m14446b0(interfaceC20485N0.mo27036S(EnumC23980Q3.MainContent, interfaceC21237p4))).mo27057z(jM6446a);
                        final int i26 = i18;
                        final int i27 = i16;
                        return interfaceC20485N0.mo9770G0(i27, iM6452g, C10086y.f36820a, new InterfaceC21233l() { // from class: w0.H3
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj3) {
                                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj3;
                                aVar.m27094h(abstractC20556y0Mo27057z5, 0, 0, 0.0f);
                                aVar.m27094h(abstractC20556y0Mo27057z, 0, 0, 0.0f);
                                AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z2;
                                int i28 = i27 - abstractC20556y0.f66670a;
                                InterfaceC20485N0 interfaceC20485N1 = interfaceC20485N0;
                                EnumC4300n layoutDirection2 = interfaceC20485N1.getLayoutDirection();
                                InterfaceC5631t1 interfaceC5631t3 = interfaceC5631t2;
                                int iMo8134c2 = ((interfaceC5631t3.mo8134c(interfaceC20485N1, layoutDirection2) + i28) - interfaceC5631t3.mo8133b(interfaceC20485N1, interfaceC20485N1.getLayoutDirection())) / 2;
                                int i29 = i26;
                                int i30 = iM6452g;
                                aVar.m27094h(abstractC20556y0, iMo8134c2, i30 - i29, 0.0f);
                                AbstractC20556y0 abstractC20556y1 = abstractC20556y0Mo27057z4;
                                aVar.m27094h(abstractC20556y1, 0, i30 - abstractC20556y1.f66671b, 0.0f);
                                C23887D1 c23887d3 = c23887d2;
                                if (c23887d3 != null) {
                                    Integer num = numValueOf;
                                    C19981l.m26522d(num);
                                    aVar.m27094h(abstractC20556y0Mo27057z3, c23887d3.f79816a, i30 - num.intValue(), 0.0f);
                                }
                                return Unit.f64582a;
                            }
                        });
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21237p6);
                objMo31795A7 = interfaceC21237p6;
            } else {
                i12 = 1;
                i13 = 0;
            }
            C20479K0.m27022a(null, (InterfaceC21237p) objMo31795A7, c25613qMo31819i, i13, i12);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, c1852h, c1852h2, c1852h3, c1852h4, interfaceC5631t1, c1852h5, i11) { // from class: w0.G3

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f79976a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C1852h f79977b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C1852h f79978c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C1852h f79979d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C1852h f79980e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC5631t1 f79981f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1852h f79982g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C1852h c1852h6 = this.f79978c;
                    InterfaceC5631t1 interfaceC5631t2 = this.f79981f;
                    C1852h c1852h7 = this.f79982g;
                    C23973P3.m30319b(this.f79976a, this.f79977b, c1852h6, this.f79979d, this.f79980e, interfaceC5631t2, c1852h7, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
