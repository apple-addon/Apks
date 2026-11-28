package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p152H1.C1878n;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p963y0.C25260p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.C1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23880C1 {
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m30274a(InterfaceC4280i interfaceC4280i, float f10, long j10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        final float f11;
        final long jM30426e;
        boolean z10;
        final InterfaceC4280i interfaceC4280i3;
        final float f12;
        final long j11;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i4;
        boolean z11;
        boolean z12;
        Object objMo31795A;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(75144485);
        boolean z13 = true;
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i12 |= c25613qMo31819i.mo31814d(f11) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                jM30426e = j10;
                if ((i11 & 4) == 0 || !c25613qMo31819i.mo31816f(jM30426e)) {
                    i13 = 128;
                } else {
                    i13 = 256;
                }
                i12 |= i13;
            } else {
                jM30426e = j10;
            }
            if ((i12 & C13449BR.forceLyricsButtonEnabled) != 146) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i14 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if (i15 != 0) {
                        f11 = C24237z1.f81851a;
                    }
                    if ((i11 & 4) != 0) {
                        float f13 = C24237z1.f81851a;
                        i12 &= -897;
                        jM30426e = C24173q0.m30426e(C25260p.f86556a, c25613qMo31819i);
                    }
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    interfaceC4280i4 = interfaceC4280i2;
                }
                c25613qMo31819i.m31918Z();
                InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(interfaceC4280i4, 1.0f), f11);
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((((i12 & 896) ^ C13449BR.showDescription) > 256 || !c25613qMo31819i.mo31816f(jM30426e)) && (i12 & C13449BR.showDescription) != 256) {
                }
                z12 = z11 | z13;
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC21233l() { // from class: w0.A1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                            float f14 = f11;
                            float fMo6312A1 = interfaceC7568e.mo6312A1(f14);
                            float f15 = 2;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(interfaceC7568e.mo6312A1(f14) / f15)) & 4294967295L);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32));
                            interfaceC7568e.mo10005M(jM30426e, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(interfaceC7568e.mo6312A1(f14) / f15)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), fMo6312A1, (480 & 16) != 0 ? 0 : 0);
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                C1878n.m3120c(interfaceC4280iM8195f, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0);
                interfaceC4280i3 = interfaceC4280i4;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC4280i3 = interfaceC4280i2;
            }
            f12 = f11;
            j11 = jM30426e;
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.B1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        long j12 = j11;
                        C23880C1.m30274a(interfaceC4280i3, f12, j12, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        f11 = f10;
        if ((i10 & C13449BR.showDescription) == 0) {
            jM30426e = j10;
            if ((i11 & 4) == 0) {
                i13 = 128;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        } else {
            jM30426e = j10;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) != 146) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, z10)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if (i15 != 0) {
                    f11 = C24237z1.f81851a;
                }
                if ((i11 & 4) != 0) {
                    float f14 = C24237z1.f81851a;
                    i12 &= -897;
                    jM30426e = C24173q0.m30426e(C25260p.f86556a, c25613qMo31819i);
                }
            } else {
                if (i14 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if (i15 != 0) {
                    f11 = C24237z1.f81851a;
                }
                if ((i11 & 4) != 0) {
                    float f15 = C24237z1.f81851a;
                    i12 &= -897;
                    jM30426e = C24173q0.m30426e(C25260p.f86556a, c25613qMo31819i);
                }
            }
            c25613qMo31819i.m31918Z();
            InterfaceC4280i interfaceC4280iM8195f2 = C5589f1.m8195f(C5589f1.m8194e(interfaceC4280i4, 1.0f), f11);
            if ((i12 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z13 = ((i12 & 896) ^ C13449BR.showDescription) > 256 ? false : false;
            z12 = z11 | z13;
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z12) {
                objMo31795A = new InterfaceC21233l() { // from class: w0.A1
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                        float f16 = f11;
                        float fMo6312A1 = interfaceC7568e.mo6312A1(f16);
                        float f17 = 2;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(interfaceC7568e.mo6312A1(f16) / f17)) & 4294967295L);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32));
                        interfaceC7568e.mo10005M(jM30426e, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(interfaceC7568e.mo6312A1(f16) / f17)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), fMo6312A1, (480 & 16) != 0 ? 0 : 0);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new InterfaceC21233l() { // from class: w0.A1
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                        float f16 = f11;
                        float fMo6312A1 = interfaceC7568e.mo6312A1(f16);
                        float f17 = 2;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(interfaceC7568e.mo6312A1(f16) / f17)) & 4294967295L);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32));
                        interfaceC7568e.mo10005M(jM30426e, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(interfaceC7568e.mo6312A1(f16) / f17)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), fMo6312A1, (480 & 16) != 0 ? 0 : 0);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C1878n.m3120c(interfaceC4280iM8195f2, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0);
            interfaceC4280i3 = interfaceC4280i4;
        } else {
            c25613qMo31819i.mo31803I();
            interfaceC4280i3 = interfaceC4280i2;
        }
        f12 = f11;
        j11 = jM30426e;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.B1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j12 = j11;
                    C23880C1.m30274a(interfaceC4280i3, f12, j12, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
