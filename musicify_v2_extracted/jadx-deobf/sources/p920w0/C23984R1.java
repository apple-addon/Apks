package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p378S0.C5668r;
import p419U0.C6546f;
import p438V0.C6992g;
import p438V0.C7010r;
import p438V0.C7017y;
import p438V0.C7018z;
import p518Z0.AbstractC8041c;
import p518Z0.C8039a;
import p559b1.C9743d;
import p559b1.C9754o;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21390G0;
import p921w1.C24281v;
import p963y0.C25235N;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23984R1 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i f80324a = C5589f1.m8203n(InterfaceC4280i.a.f14547a, C25235N.f86177d);

    /* JADX INFO: renamed from: a */
    public static final void m30320a(final C6992g c6992g, InterfaceC4280i interfaceC4280i, long j10, InterfaceC25604n interfaceC25604n, final int i10) {
        final long j11;
        final InterfaceC4280i interfaceC4280i2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1092052280);
        int i11 = (c25613qMo31819i.mo31797C(c6992g) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128);
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 1171) != 1170)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            boolean zMo31809O = c25613qMo31819i.mo31809O(c6992g);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C8039a(c6992g);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            m30321b((C8039a) objMo31795A, null, interfaceC4280i, j10, c25613qMo31819i, i11 & 8176, 0);
            interfaceC4280i2 = interfaceC4280i;
            j11 = j10;
        } else {
            j11 = j10;
            interfaceC4280i2 = interfaceC4280i;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.P1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    C23984R1.m30320a(c6992g, interfaceC4280i2, j11, (InterfaceC25604n) obj, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0134  */
    /* JADX WARN: Code duplicated, block: B:90:0x014f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0158  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m30321b(final AbstractC8041c abstractC8041c, final String str, InterfaceC4280i interfaceC4280i, final long j10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        boolean z10;
        C25550S0 c25550s0M31919a0;
        int i13;
        InterfaceC4280i interfaceC4280i3;
        boolean z11;
        Object c7010r;
        InterfaceC4280i interfaceC4280iM30493b;
        long jMo1185h;
        boolean z12;
        Object objMo31795A;
        int i14;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2142239481);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(abstractC8041c) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31816f(j10)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) != 1170) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                c25613qMo31819i.m31941z0();
                i13 = i10 & 1;
                interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                if (i13 == 0 && !c25613qMo31819i.m31925g0()) {
                    c25613qMo31819i.mo31803I();
                } else if (i15 != 0) {
                    interfaceC4280i2 = interfaceC4280i3;
                }
                InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                c25613qMo31819i.m31918Z();
                z11 = (((i12 & 7168) ^ 3072) <= 2048 && c25613qMo31819i.mo31816f(j10)) || (i12 & 3072) == 2048;
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (!z11 || objMo31795A2 == c26305a) {
                    if (C7017y.m9470c(j10, C7017y.f23612i)) {
                        c7010r = null;
                    } else {
                        c7010r = new C7010r(j10, 5);
                    }
                    c25613qMo31819i.mo31830t(c7010r);
                } else {
                    c7010r = objMo31795A2;
                }
                C7018z c7018z = (C7018z) c7010r;
                if (str != null) {
                    c25613qMo31819i.mo31810P(-536990979);
                    if ((i12 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z12 || objMo31795A == c26305a) {
                        objMo31795A = new C23942L0(str, 1);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i3, false, (InterfaceC21233l) objMo31795A);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-536832197);
                    c25613qMo31819i.m31917Y(false);
                    interfaceC4280iM30493b = interfaceC4280i3;
                }
                C21390G0.a aVar = C21390G0.f69483a;
                if (C6546f.m8832a(abstractC8041c.mo1185h(), 9205357640488583168L)) {
                    interfaceC4280i3 = f80324a;
                } else {
                    jMo1185h = abstractC8041c.mo1185h();
                    if (Float.isInfinite(Float.intBitsToFloat((int) (jMo1185h >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jMo1185h & 4294967295L)))) {
                        interfaceC4280i3 = f80324a;
                    }
                }
                C5605l.m8222a(C5668r.m8259a(interfaceC4280i4.mo6436d1(interfaceC4280i3), abstractC8041c, null, InterfaceC20527k.a.f66631b, 0.0f, c7018z, 22).mo6436d1(interfaceC4280iM30493b), c25613qMo31819i, 0);
                interfaceC4280i2 = interfaceC4280i4;
            } else {
                c25613qMo31819i.mo31803I();
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                final InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Q1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        long j11 = j10;
                        C23984R1.m30321b(abstractC8041c, str, interfaceC4280i5, j11, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31816f(j10)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i12 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
            c25613qMo31819i.m31941z0();
            i13 = i10 & 1;
            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
            if (i13 == 0) {
                if (i15 != 0) {
                    interfaceC4280i2 = interfaceC4280i3;
                }
            } else if (i15 != 0) {
                interfaceC4280i2 = interfaceC4280i3;
            }
            InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
            c25613qMo31819i.m31918Z();
            if (((i12 & 7168) ^ 3072) <= 2048) {
            }
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (z11) {
                if (C7017y.m9470c(j10, C7017y.f23612i)) {
                    c7010r = null;
                } else {
                    c7010r = new C7010r(j10, 5);
                }
                c25613qMo31819i.mo31830t(c7010r);
            } else {
                if (C7017y.m9470c(j10, C7017y.f23612i)) {
                    c7010r = null;
                } else {
                    c7010r = new C7010r(j10, 5);
                }
                c25613qMo31819i.mo31830t(c7010r);
            }
            C7018z c7018z2 = (C7018z) c7010r;
            if (str != null) {
                c25613qMo31819i.mo31810P(-536990979);
                if ((i12 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z12) {
                    objMo31795A = new C23942L0(str, 1);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C23942L0(str, 1);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i3, false, (InterfaceC21233l) objMo31795A);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-536832197);
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM30493b = interfaceC4280i3;
            }
            C21390G0.a aVar2 = C21390G0.f69483a;
            if (C6546f.m8832a(abstractC8041c.mo1185h(), 9205357640488583168L)) {
                jMo1185h = abstractC8041c.mo1185h();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jMo1185h >> 32)))) {
                    interfaceC4280i3 = f80324a;
                }
            } else {
                interfaceC4280i3 = f80324a;
            }
            C5605l.m8222a(C5668r.m8259a(interfaceC4280i6.mo6436d1(interfaceC4280i3), abstractC8041c, null, InterfaceC20527k.a.f66631b, 0.0f, c7018z2, 22).mo6436d1(interfaceC4280iM30493b), c25613qMo31819i, 0);
            interfaceC4280i2 = interfaceC4280i6;
        } else {
            c25613qMo31819i.mo31803I();
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i interfaceC4280i7 = interfaceC4280i2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Q1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j11 = j10;
                    C23984R1.m30321b(abstractC8041c, str, interfaceC4280i7, j11, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m30322c(final C9743d c9743d, final String str, InterfaceC4280i interfaceC4280i, long j10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        long j11;
        boolean z10;
        final long j12;
        final InterfaceC4280i interfaceC4280i3;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i4;
        InterfaceC4280i interfaceC4280i5;
        long j13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-126890956);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(c9743d) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                if ((i11 & 8) == 0) {
                    j11 = j10;
                    int i14 = c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                    i12 |= i14;
                } else {
                    j11 = j10;
                }
                i12 |= i14;
            } else {
                j11 = j10;
            }
            if ((i12 & 1171) != 1170) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i13 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        interfaceC4280i5 = interfaceC4280i4;
                        j13 = ((C7017y) c25613qMo31819i.mo31835y(C24215w0.f81714a)).f23614a;
                    } else {
                        interfaceC4280i5 = interfaceC4280i4;
                    }
                    c25613qMo31819i.m31918Z();
                    m30321b(C9754o.m14066b(c9743d, c25613qMo31819i), str, interfaceC4280i5, j13, c25613qMo31819i, (i12 & 112) | 8 | (i12 & 896) | (i12 & 7168), 0);
                    interfaceC4280i3 = interfaceC4280i5;
                    j12 = j13;
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    interfaceC4280i5 = interfaceC4280i2;
                }
                j13 = j11;
                c25613qMo31819i.m31918Z();
                m30321b(C9754o.m14066b(c9743d, c25613qMo31819i), str, interfaceC4280i5, j13, c25613qMo31819i, (i12 & 112) | 8 | (i12 & 896) | (i12 & 7168), 0);
                interfaceC4280i3 = interfaceC4280i5;
                j12 = j13;
            } else {
                c25613qMo31819i.mo31803I();
                j12 = j11;
                interfaceC4280i3 = interfaceC4280i2;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.O1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        long j14 = j12;
                        C23984R1.m30322c(c9743d, str, interfaceC4280i3, j14, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                j11 = j10;
                if (c25613qMo31819i.mo31816f(j11)) {
                }
                i12 |= i14;
            } else {
                j11 = j10;
            }
            i12 |= i14;
        } else {
            j11 = j10;
        }
        if ((i12 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i13 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    interfaceC4280i5 = interfaceC4280i4;
                    j13 = ((C7017y) c25613qMo31819i.mo31835y(C24215w0.f81714a)).f23614a;
                } else {
                    interfaceC4280i5 = interfaceC4280i4;
                    j13 = j11;
                }
            } else {
                if (i13 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    interfaceC4280i5 = interfaceC4280i4;
                    j13 = ((C7017y) c25613qMo31819i.mo31835y(C24215w0.f81714a)).f23614a;
                } else {
                    interfaceC4280i5 = interfaceC4280i4;
                    j13 = j11;
                }
            }
            c25613qMo31819i.m31918Z();
            m30321b(C9754o.m14066b(c9743d, c25613qMo31819i), str, interfaceC4280i5, j13, c25613qMo31819i, (i12 & 112) | 8 | (i12 & 896) | (i12 & 7168), 0);
            interfaceC4280i3 = interfaceC4280i5;
            j12 = j13;
        } else {
            c25613qMo31819i.mo31803I();
            j12 = j11;
            interfaceC4280i3 = interfaceC4280i2;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.O1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j14 = j12;
                    C23984R1.m30322c(c9743d, str, interfaceC4280i3, j14, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
