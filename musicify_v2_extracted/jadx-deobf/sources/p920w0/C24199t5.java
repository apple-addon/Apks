package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p118F9.C1356b;
import p170I.C2120j0;
import p195J3.C2505j;
import p212K.C2949E;
import p212K.C2950E0;
import p212K.C3058w;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p517Z.C8033g;
import p757m1.C20535o;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24271l;
import p963y0.C25238Q;
import p963y0.EnumC25222A;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.t5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24199t5 {

    /* JADX INFO: renamed from: a */
    public static final float f81586a;

    /* JADX INFO: renamed from: b */
    public static final float f81587b;

    /* JADX INFO: renamed from: c */
    public static final float f81588c;

    /* JADX INFO: renamed from: d */
    public static final float f81589d;

    /* JADX INFO: renamed from: e */
    public static final float f81590e;

    /* JADX INFO: renamed from: f */
    public static final C2120j0<Float> f81591f;

    static {
        float f10 = C25238Q.f86206p;
        f81586a = f10;
        f81587b = C25238Q.f86216z;
        f81588c = C25238Q.f86213w;
        float f11 = C25238Q.f86210t;
        f81589d = f11;
        f81590e = (f11 - f10) / 2;
        f81591f = new C2120j0<>(0);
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
    /* JADX INFO: renamed from: a */
    public static final void m30433a(final boolean z10, final InterfaceC21233l interfaceC21233l, InterfaceC4280i interfaceC4280i, boolean z11, C24171p5 c24171p5, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        int i14;
        boolean z12;
        int i15;
        C24171p5 c24171p6;
        int i16;
        boolean z13;
        final boolean z14;
        final InterfaceC4280i interfaceC4280i3;
        final C24171p5 c24171p7;
        C25550S0 c25550s0M31919a0;
        int i17;
        InterfaceC4280i interfaceC4280iM10560a;
        int i18;
        C24171p5 c24171p8;
        InterfaceC4280i interfaceC4280i4;
        boolean z15;
        C24158o0 c24158o0;
        C24171p5 c24171p9;
        Object objMo31795A;
        InterfaceC4709k interfaceC4709k;
        InterfaceC4709k interfaceC4709k2;
        int i19;
        int i20;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-263339167);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16;
        }
        int i21 = i11 & 4;
        if (i21 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            i13 = i12 | 3072;
            i14 = i11 & 16;
            if (i14 != 0) {
                if ((i10 & 24576) == 0) {
                    z12 = z11;
                    if (c25613qMo31819i.mo31813c(z12)) {
                        i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i13 |= i15;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        c24171p6 = c24171p5;
                        if (c25613qMo31819i.mo31809O(c24171p6)) {
                            i20 = 131072;
                        }
                        i13 |= i20;
                    } else {
                        c24171p6 = c24171p5;
                    }
                    i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    i13 |= i20;
                } else {
                    c24171p6 = c24171p5;
                }
                i16 = i13 | 1572864;
                if ((599187 & i16) != 599186) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (c25613qMo31819i.mo31829s(i16 & 1, z13)) {
                    c25613qMo31819i.m31941z0();
                    i17 = i10 & 1;
                    interfaceC4280iM10560a = InterfaceC4280i.a.f14547a;
                    if (i17 != 0 || c25613qMo31819i.m31925g0()) {
                        if (i21 != 0) {
                            interfaceC4280i2 = interfaceC4280iM10560a;
                        }
                        boolean z16 = i14 == 0 ? z12 : true;
                        if ((i11 & 32) != 0) {
                            c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                            c24171p9 = c24158o0.f81337j0;
                            if (c24171p9 == null) {
                                long jM30425d = C24173q0.m30425d(c24158o0, C25238Q.f86205o);
                                long jM30425d2 = C24173q0.m30425d(c24158o0, C25238Q.f86208r);
                                long j10 = C7017y.f23611h;
                                long jM30425d3 = C24173q0.m30425d(c24158o0, C25238Q.f86207q);
                                long jM30425d4 = C24173q0.m30425d(c24158o0, C25238Q.f86215y);
                                long jM30425d5 = C24173q0.m30425d(c24158o0, C25238Q.f86190B);
                                long jM30425d6 = C24173q0.m30425d(c24158o0, C25238Q.f86214x);
                                long jM30425d7 = C24173q0.m30425d(c24158o0, C25238Q.f86189A);
                                long jM9469b = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86191a), C25238Q.f86192b);
                                long j11 = c24158o0.f81345p;
                                long jM2176A = C1255m.m2176A(jM9469b, j11);
                                long jM30425d8 = C24173q0.m30425d(c24158o0, C25238Q.f86195e);
                                float f10 = C25238Q.f86196f;
                                c24171p9 = new C24171p5(jM30425d, jM30425d2, j10, jM30425d3, jM30425d4, jM30425d5, jM30425d6, jM30425d7, jM2176A, C1255m.m2176A(C7017y.m9469b(jM30425d8, f10), j11), j10, C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86193c), C25238Q.f86194d), j11), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86197g), C25238Q.f86198h), j11), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86201k), f10), j11), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86202l), f10), j11), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86199i), C25238Q.f86200j), j11));
                                c24158o0.f81337j0 = c24171p9;
                            }
                            i16 &= -458753;
                            c24171p6 = c24171p9;
                        }
                        C24171p5 c24171p10 = c24171p6;
                        i18 = i16;
                        c24171p8 = c24171p10;
                        interfaceC4280i4 = interfaceC4280i2;
                        z15 = z16;
                    } else {
                        c25613qMo31819i.mo31803I();
                        if ((i11 & 32) != 0) {
                            i16 &= -458753;
                        }
                        C24171p5 c24171p11 = c24171p6;
                        i18 = i16;
                        c24171p8 = c24171p11;
                        interfaceC4280i4 = interfaceC4280i2;
                        z15 = z12;
                    }
                    c25613qMo31819i.m31918Z();
                    c25613qMo31819i.mo31810P(1768604058);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = C2505j.m3997c(c25613qMo31819i);
                    }
                    interfaceC4709k = (InterfaceC4709k) objMo31795A;
                    c25613qMo31819i.m31917Y(false);
                    if (interfaceC21233l != null) {
                        C20535o c20535o = C24019W1.f80494a;
                        interfaceC4709k2 = interfaceC4709k;
                        i19 = 2;
                        boolean z17 = z15;
                        interfaceC4280iM10560a = C8033g.m10560a(C24128k2.f81118a, z10, interfaceC4709k2, z17, new C24271l(2), interfaceC21233l);
                        z15 = z17;
                    } else {
                        interfaceC4709k2 = interfaceC4709k;
                        i19 = 2;
                    }
                    int i22 = i18 << 3;
                    int i23 = i18 >> 6;
                    m30434b(C5589f1.m8201l(C5589f1.m8212w(interfaceC4280i4.mo6436d1(interfaceC4280iM10560a), InterfaceC4274c.a.f14524e, i19), f81588c, f81589d), z10, z15, c24171p8, interfaceC4709k2, C24074d4.m30368b(C25238Q.f86203m, c25613qMo31819i), c25613qMo31819i, (i22 & 112) | (i23 & 896) | (i23 & 7168) | (i22 & 57344));
                    interfaceC4280i3 = interfaceC4280i4;
                    z14 = z15;
                    c24171p7 = c24171p8;
                } else {
                    c25613qMo31819i.mo31803I();
                    z14 = z12;
                    interfaceC4280i3 = interfaceC4280i2;
                    c24171p7 = c24171p6;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.r5
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C24171p5 c24171p12 = c24171p7;
                            C24199t5.m30433a(z10, interfaceC21233l, interfaceC4280i3, z14, c24171p12, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 = i12 | 27648;
            z12 = z11;
            if ((196608 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    c24171p6 = c24171p5;
                    if (c25613qMo31819i.mo31809O(c24171p6)) {
                        i20 = 131072;
                    }
                    i13 |= i20;
                } else {
                    c24171p6 = c24171p5;
                }
                i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i13 |= i20;
            } else {
                c24171p6 = c24171p5;
            }
            i16 = i13 | 1572864;
            if ((599187 & i16) != 599186) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z13)) {
                c25613qMo31819i.m31941z0();
                i17 = i10 & 1;
                interfaceC4280iM10560a = InterfaceC4280i.a.f14547a;
                if (i17 != 0) {
                    if (i21 != 0) {
                        interfaceC4280i2 = interfaceC4280iM10560a;
                    }
                    if (i14 == 0) {
                    }
                    if ((i11 & 32) != 0) {
                        c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                        c24171p9 = c24158o0.f81337j0;
                        if (c24171p9 == null) {
                            long jM30425d9 = C24173q0.m30425d(c24158o0, C25238Q.f86205o);
                            long jM30425d10 = C24173q0.m30425d(c24158o0, C25238Q.f86208r);
                            long j12 = C7017y.f23611h;
                            long jM30425d11 = C24173q0.m30425d(c24158o0, C25238Q.f86207q);
                            long jM30425d12 = C24173q0.m30425d(c24158o0, C25238Q.f86215y);
                            long jM30425d13 = C24173q0.m30425d(c24158o0, C25238Q.f86190B);
                            long jM30425d14 = C24173q0.m30425d(c24158o0, C25238Q.f86214x);
                            long jM30425d15 = C24173q0.m30425d(c24158o0, C25238Q.f86189A);
                            long jM9469b2 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86191a), C25238Q.f86192b);
                            long j13 = c24158o0.f81345p;
                            long jM2176A2 = C1255m.m2176A(jM9469b2, j13);
                            long jM30425d16 = C24173q0.m30425d(c24158o0, C25238Q.f86195e);
                            float f11 = C25238Q.f86196f;
                            c24171p9 = new C24171p5(jM30425d9, jM30425d10, j12, jM30425d11, jM30425d12, jM30425d13, jM30425d14, jM30425d15, jM2176A2, C1255m.m2176A(C7017y.m9469b(jM30425d16, f11), j13), j12, C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86193c), C25238Q.f86194d), j13), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86197g), C25238Q.f86198h), j13), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86201k), f11), j13), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86202l), f11), j13), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86199i), C25238Q.f86200j), j13));
                            c24158o0.f81337j0 = c24171p9;
                        }
                        i16 &= -458753;
                        c24171p6 = c24171p9;
                    }
                    C24171p5 c24171p12 = c24171p6;
                    i18 = i16;
                    c24171p8 = c24171p12;
                    interfaceC4280i4 = interfaceC4280i2;
                    z15 = z16;
                } else {
                    if (i21 != 0) {
                        interfaceC4280i2 = interfaceC4280iM10560a;
                    }
                    if (i14 == 0) {
                    }
                    if ((i11 & 32) != 0) {
                        c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                        c24171p9 = c24158o0.f81337j0;
                        if (c24171p9 == null) {
                            long jM30425d17 = C24173q0.m30425d(c24158o0, C25238Q.f86205o);
                            long jM30425d18 = C24173q0.m30425d(c24158o0, C25238Q.f86208r);
                            long j14 = C7017y.f23611h;
                            long jM30425d19 = C24173q0.m30425d(c24158o0, C25238Q.f86207q);
                            long jM30425d110 = C24173q0.m30425d(c24158o0, C25238Q.f86215y);
                            long jM30425d111 = C24173q0.m30425d(c24158o0, C25238Q.f86190B);
                            long jM30425d112 = C24173q0.m30425d(c24158o0, C25238Q.f86214x);
                            long jM30425d113 = C24173q0.m30425d(c24158o0, C25238Q.f86189A);
                            long jM9469b3 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86191a), C25238Q.f86192b);
                            long j15 = c24158o0.f81345p;
                            long jM2176A3 = C1255m.m2176A(jM9469b3, j15);
                            long jM30425d114 = C24173q0.m30425d(c24158o0, C25238Q.f86195e);
                            float f12 = C25238Q.f86196f;
                            c24171p9 = new C24171p5(jM30425d17, jM30425d18, j14, jM30425d19, jM30425d110, jM30425d111, jM30425d112, jM30425d113, jM2176A3, C1255m.m2176A(C7017y.m9469b(jM30425d114, f12), j15), j14, C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86193c), C25238Q.f86194d), j15), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86197g), C25238Q.f86198h), j15), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86201k), f12), j15), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86202l), f12), j15), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86199i), C25238Q.f86200j), j15));
                            c24158o0.f81337j0 = c24171p9;
                        }
                        i16 &= -458753;
                        c24171p6 = c24171p9;
                    }
                    C24171p5 c24171p13 = c24171p6;
                    i18 = i16;
                    c24171p8 = c24171p13;
                    interfaceC4280i4 = interfaceC4280i2;
                    z15 = z16;
                }
                c25613qMo31819i.m31918Z();
                c25613qMo31819i.mo31810P(1768604058);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = C2505j.m3997c(c25613qMo31819i);
                }
                interfaceC4709k = (InterfaceC4709k) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                if (interfaceC21233l != null) {
                    C20535o c20535o2 = C24019W1.f80494a;
                    interfaceC4709k2 = interfaceC4709k;
                    i19 = 2;
                    boolean z18 = z15;
                    interfaceC4280iM10560a = C8033g.m10560a(C24128k2.f81118a, z10, interfaceC4709k2, z18, new C24271l(2), interfaceC21233l);
                    z15 = z18;
                } else {
                    interfaceC4709k2 = interfaceC4709k;
                    i19 = 2;
                }
                int i24 = i18 << 3;
                int i25 = i18 >> 6;
                m30434b(C5589f1.m8201l(C5589f1.m8212w(interfaceC4280i4.mo6436d1(interfaceC4280iM10560a), InterfaceC4274c.a.f14524e, i19), f81588c, f81589d), z10, z15, c24171p8, interfaceC4709k2, C24074d4.m30368b(C25238Q.f86203m, c25613qMo31819i), c25613qMo31819i, (i24 & 112) | (i25 & 896) | (i25 & 7168) | (i24 & 57344));
                interfaceC4280i3 = interfaceC4280i4;
                z14 = z15;
                c24171p7 = c24171p8;
            } else {
                c25613qMo31819i.mo31803I();
                z14 = z12;
                interfaceC4280i3 = interfaceC4280i2;
                c24171p7 = c24171p6;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.r5
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C24171p5 c24171p14 = c24171p7;
                        C24199t5.m30433a(z10, interfaceC21233l, interfaceC4280i3, z14, c24171p14, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i12 | 3072;
        i14 = i11 & 16;
        if (i14 != 0) {
            if ((i10 & 24576) == 0) {
                z12 = z11;
                if (c25613qMo31819i.mo31813c(z12)) {
                    i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i15;
            }
            if ((196608 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    c24171p6 = c24171p5;
                    if (c25613qMo31819i.mo31809O(c24171p6)) {
                        i20 = 131072;
                    }
                    i13 |= i20;
                } else {
                    c24171p6 = c24171p5;
                }
                i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i13 |= i20;
            } else {
                c24171p6 = c24171p5;
            }
            i16 = i13 | 1572864;
            if ((599187 & i16) != 599186) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z13)) {
                c25613qMo31819i.m31941z0();
                i17 = i10 & 1;
                interfaceC4280iM10560a = InterfaceC4280i.a.f14547a;
                if (i17 != 0) {
                    if (i21 != 0) {
                        interfaceC4280i2 = interfaceC4280iM10560a;
                    }
                    if (i14 == 0) {
                    }
                    if ((i11 & 32) != 0) {
                        c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                        c24171p9 = c24158o0.f81337j0;
                        if (c24171p9 == null) {
                            long jM30425d115 = C24173q0.m30425d(c24158o0, C25238Q.f86205o);
                            long jM30425d116 = C24173q0.m30425d(c24158o0, C25238Q.f86208r);
                            long j16 = C7017y.f23611h;
                            long jM30425d117 = C24173q0.m30425d(c24158o0, C25238Q.f86207q);
                            long jM30425d118 = C24173q0.m30425d(c24158o0, C25238Q.f86215y);
                            long jM30425d119 = C24173q0.m30425d(c24158o0, C25238Q.f86190B);
                            long jM30425d1110 = C24173q0.m30425d(c24158o0, C25238Q.f86214x);
                            long jM30425d1111 = C24173q0.m30425d(c24158o0, C25238Q.f86189A);
                            long jM9469b4 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86191a), C25238Q.f86192b);
                            long j17 = c24158o0.f81345p;
                            long jM2176A4 = C1255m.m2176A(jM9469b4, j17);
                            long jM30425d1112 = C24173q0.m30425d(c24158o0, C25238Q.f86195e);
                            float f13 = C25238Q.f86196f;
                            c24171p9 = new C24171p5(jM30425d115, jM30425d116, j16, jM30425d117, jM30425d118, jM30425d119, jM30425d1110, jM30425d1111, jM2176A4, C1255m.m2176A(C7017y.m9469b(jM30425d1112, f13), j17), j16, C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86193c), C25238Q.f86194d), j17), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86197g), C25238Q.f86198h), j17), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86201k), f13), j17), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86202l), f13), j17), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86199i), C25238Q.f86200j), j17));
                            c24158o0.f81337j0 = c24171p9;
                        }
                        i16 &= -458753;
                        c24171p6 = c24171p9;
                    }
                    C24171p5 c24171p14 = c24171p6;
                    i18 = i16;
                    c24171p8 = c24171p14;
                    interfaceC4280i4 = interfaceC4280i2;
                    z15 = z16;
                } else {
                    if (i21 != 0) {
                        interfaceC4280i2 = interfaceC4280iM10560a;
                    }
                    if (i14 == 0) {
                    }
                    if ((i11 & 32) != 0) {
                        c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                        c24171p9 = c24158o0.f81337j0;
                        if (c24171p9 == null) {
                            long jM30425d1113 = C24173q0.m30425d(c24158o0, C25238Q.f86205o);
                            long jM30425d1114 = C24173q0.m30425d(c24158o0, C25238Q.f86208r);
                            long j18 = C7017y.f23611h;
                            long jM30425d1115 = C24173q0.m30425d(c24158o0, C25238Q.f86207q);
                            long jM30425d1116 = C24173q0.m30425d(c24158o0, C25238Q.f86215y);
                            long jM30425d1117 = C24173q0.m30425d(c24158o0, C25238Q.f86190B);
                            long jM30425d1118 = C24173q0.m30425d(c24158o0, C25238Q.f86214x);
                            long jM30425d1119 = C24173q0.m30425d(c24158o0, C25238Q.f86189A);
                            long jM9469b5 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86191a), C25238Q.f86192b);
                            long j19 = c24158o0.f81345p;
                            long jM2176A5 = C1255m.m2176A(jM9469b5, j19);
                            long jM30425d11110 = C24173q0.m30425d(c24158o0, C25238Q.f86195e);
                            float f14 = C25238Q.f86196f;
                            c24171p9 = new C24171p5(jM30425d1113, jM30425d1114, j18, jM30425d1115, jM30425d1116, jM30425d1117, jM30425d1118, jM30425d1119, jM2176A5, C1255m.m2176A(C7017y.m9469b(jM30425d11110, f14), j19), j18, C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86193c), C25238Q.f86194d), j19), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86197g), C25238Q.f86198h), j19), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86201k), f14), j19), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86202l), f14), j19), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86199i), C25238Q.f86200j), j19));
                            c24158o0.f81337j0 = c24171p9;
                        }
                        i16 &= -458753;
                        c24171p6 = c24171p9;
                    }
                    C24171p5 c24171p15 = c24171p6;
                    i18 = i16;
                    c24171p8 = c24171p15;
                    interfaceC4280i4 = interfaceC4280i2;
                    z15 = z16;
                }
                c25613qMo31819i.m31918Z();
                c25613qMo31819i.mo31810P(1768604058);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = C2505j.m3997c(c25613qMo31819i);
                }
                interfaceC4709k = (InterfaceC4709k) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                if (interfaceC21233l != null) {
                    C20535o c20535o3 = C24019W1.f80494a;
                    interfaceC4709k2 = interfaceC4709k;
                    i19 = 2;
                    boolean z19 = z15;
                    interfaceC4280iM10560a = C8033g.m10560a(C24128k2.f81118a, z10, interfaceC4709k2, z19, new C24271l(2), interfaceC21233l);
                    z15 = z19;
                } else {
                    interfaceC4709k2 = interfaceC4709k;
                    i19 = 2;
                }
                int i26 = i18 << 3;
                int i27 = i18 >> 6;
                m30434b(C5589f1.m8201l(C5589f1.m8212w(interfaceC4280i4.mo6436d1(interfaceC4280iM10560a), InterfaceC4274c.a.f14524e, i19), f81588c, f81589d), z10, z15, c24171p8, interfaceC4709k2, C24074d4.m30368b(C25238Q.f86203m, c25613qMo31819i), c25613qMo31819i, (i26 & 112) | (i27 & 896) | (i27 & 7168) | (i26 & 57344));
                interfaceC4280i3 = interfaceC4280i4;
                z14 = z15;
                c24171p7 = c24171p8;
            } else {
                c25613qMo31819i.mo31803I();
                z14 = z12;
                interfaceC4280i3 = interfaceC4280i2;
                c24171p7 = c24171p6;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.r5
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C24171p5 c24171p16 = c24171p7;
                        C24199t5.m30433a(z10, interfaceC21233l, interfaceC4280i3, z14, c24171p16, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 = i12 | 27648;
        z12 = z11;
        if ((196608 & i10) == 0) {
            if ((i11 & 32) == 0) {
                c24171p6 = c24171p5;
                if (c25613qMo31819i.mo31809O(c24171p6)) {
                    i20 = 131072;
                }
                i13 |= i20;
            } else {
                c24171p6 = c24171p5;
            }
            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i13 |= i20;
        } else {
            c24171p6 = c24171p5;
        }
        i16 = i13 | 1572864;
        if ((599187 & i16) != 599186) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (c25613qMo31819i.mo31829s(i16 & 1, z13)) {
            c25613qMo31819i.m31941z0();
            i17 = i10 & 1;
            interfaceC4280iM10560a = InterfaceC4280i.a.f14547a;
            if (i17 != 0) {
                if (i21 != 0) {
                    interfaceC4280i2 = interfaceC4280iM10560a;
                }
                if (i14 == 0) {
                }
                if ((i11 & 32) != 0) {
                    c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                    c24171p9 = c24158o0.f81337j0;
                    if (c24171p9 == null) {
                        long jM30425d11111 = C24173q0.m30425d(c24158o0, C25238Q.f86205o);
                        long jM30425d11112 = C24173q0.m30425d(c24158o0, C25238Q.f86208r);
                        long j110 = C7017y.f23611h;
                        long jM30425d11113 = C24173q0.m30425d(c24158o0, C25238Q.f86207q);
                        long jM30425d11114 = C24173q0.m30425d(c24158o0, C25238Q.f86215y);
                        long jM30425d11115 = C24173q0.m30425d(c24158o0, C25238Q.f86190B);
                        long jM30425d11116 = C24173q0.m30425d(c24158o0, C25238Q.f86214x);
                        long jM30425d11117 = C24173q0.m30425d(c24158o0, C25238Q.f86189A);
                        long jM9469b6 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86191a), C25238Q.f86192b);
                        long j111 = c24158o0.f81345p;
                        long jM2176A6 = C1255m.m2176A(jM9469b6, j111);
                        long jM30425d11118 = C24173q0.m30425d(c24158o0, C25238Q.f86195e);
                        float f15 = C25238Q.f86196f;
                        c24171p9 = new C24171p5(jM30425d11111, jM30425d11112, j110, jM30425d11113, jM30425d11114, jM30425d11115, jM30425d11116, jM30425d11117, jM2176A6, C1255m.m2176A(C7017y.m9469b(jM30425d11118, f15), j111), j110, C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86193c), C25238Q.f86194d), j111), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86197g), C25238Q.f86198h), j111), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86201k), f15), j111), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86202l), f15), j111), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86199i), C25238Q.f86200j), j111));
                        c24158o0.f81337j0 = c24171p9;
                    }
                    i16 &= -458753;
                    c24171p6 = c24171p9;
                }
                C24171p5 c24171p16 = c24171p6;
                i18 = i16;
                c24171p8 = c24171p16;
                interfaceC4280i4 = interfaceC4280i2;
                z15 = z16;
            } else {
                if (i21 != 0) {
                    interfaceC4280i2 = interfaceC4280iM10560a;
                }
                if (i14 == 0) {
                }
                if ((i11 & 32) != 0) {
                    c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                    c24171p9 = c24158o0.f81337j0;
                    if (c24171p9 == null) {
                        long jM30425d11119 = C24173q0.m30425d(c24158o0, C25238Q.f86205o);
                        long jM30425d111110 = C24173q0.m30425d(c24158o0, C25238Q.f86208r);
                        long j112 = C7017y.f23611h;
                        long jM30425d111111 = C24173q0.m30425d(c24158o0, C25238Q.f86207q);
                        long jM30425d111112 = C24173q0.m30425d(c24158o0, C25238Q.f86215y);
                        long jM30425d111113 = C24173q0.m30425d(c24158o0, C25238Q.f86190B);
                        long jM30425d111114 = C24173q0.m30425d(c24158o0, C25238Q.f86214x);
                        long jM30425d111115 = C24173q0.m30425d(c24158o0, C25238Q.f86189A);
                        long jM9469b7 = C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86191a), C25238Q.f86192b);
                        long j113 = c24158o0.f81345p;
                        long jM2176A7 = C1255m.m2176A(jM9469b7, j113);
                        long jM30425d111116 = C24173q0.m30425d(c24158o0, C25238Q.f86195e);
                        float f16 = C25238Q.f86196f;
                        c24171p9 = new C24171p5(jM30425d11119, jM30425d111110, j112, jM30425d111111, jM30425d111112, jM30425d111113, jM30425d111114, jM30425d111115, jM2176A7, C1255m.m2176A(C7017y.m9469b(jM30425d111116, f16), j113), j112, C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86193c), C25238Q.f86194d), j113), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86197g), C25238Q.f86198h), j113), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86201k), f16), j113), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86202l), f16), j113), C1255m.m2176A(C7017y.m9469b(C24173q0.m30425d(c24158o0, C25238Q.f86199i), C25238Q.f86200j), j113));
                        c24158o0.f81337j0 = c24171p9;
                    }
                    i16 &= -458753;
                    c24171p6 = c24171p9;
                }
                C24171p5 c24171p17 = c24171p6;
                i18 = i16;
                c24171p8 = c24171p17;
                interfaceC4280i4 = interfaceC4280i2;
                z15 = z16;
            }
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(1768604058);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            if (interfaceC21233l != null) {
                C20535o c20535o4 = C24019W1.f80494a;
                interfaceC4709k2 = interfaceC4709k;
                i19 = 2;
                boolean z110 = z15;
                interfaceC4280iM10560a = C8033g.m10560a(C24128k2.f81118a, z10, interfaceC4709k2, z110, new C24271l(2), interfaceC21233l);
                z15 = z110;
            } else {
                interfaceC4709k2 = interfaceC4709k;
                i19 = 2;
            }
            int i28 = i18 << 3;
            int i29 = i18 >> 6;
            m30434b(C5589f1.m8201l(C5589f1.m8212w(interfaceC4280i4.mo6436d1(interfaceC4280iM10560a), InterfaceC4274c.a.f14524e, i19), f81588c, f81589d), z10, z15, c24171p8, interfaceC4709k2, C24074d4.m30368b(C25238Q.f86203m, c25613qMo31819i), c25613qMo31819i, (i28 & 112) | (i29 & 896) | (i29 & 7168) | (i28 & 57344));
            interfaceC4280i3 = interfaceC4280i4;
            z14 = z15;
            c24171p7 = c24171p8;
        } else {
            c25613qMo31819i.mo31803I();
            z14 = z12;
            interfaceC4280i3 = interfaceC4280i2;
            c24171p7 = c24171p6;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.r5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C24171p5 c24171p18 = c24171p7;
                    C24199t5.m30433a(z10, interfaceC21233l, interfaceC4280i3, z14, c24171p18, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30434b(final InterfaceC4280i interfaceC4280i, final boolean z10, final boolean z11, final C24171p5 c24171p5, final InterfaceC4709k interfaceC4709k, final InterfaceC6991f0 interfaceC6991f0, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        long j10;
        long j11;
        long j12;
        long j13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-670917213);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c24171p5) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(null) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4709k) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC6991f0) ? 1048576 : 524288;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (599187 & i11) != 599186)) {
            if (z11) {
                j10 = z10 ? c24171p5.f81425b : c24171p5.f81429f;
            } else {
                j10 = z10 ? c24171p5.f81433j : c24171p5.f81437n;
            }
            if (z11) {
                j11 = z10 ? c24171p5.f81424a : c24171p5.f81428e;
            } else {
                j11 = z10 ? c24171p5.f81432i : c24171p5.f81436m;
            }
            InterfaceC6991f0 interfaceC6991f0M30368b = C24074d4.m30368b(C25238Q.f86212v, c25613qMo31819i);
            float f10 = C25238Q.f86211u;
            if (!z11) {
                j12 = j11;
                j13 = z10 ? c24171p5.f81434k : c24171p5.f81438o;
            } else if (z10) {
                j12 = j11;
                j13 = c24171p5.f81426c;
            } else {
                j12 = j11;
                j13 = c24171p5.f81430g;
            }
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C2949E.m4782a(f10, j13, interfaceC4280i, interfaceC6991f0M30368b), j10, interfaceC6991f0M30368b);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM4886b2 = C3058w.m4886b(C2950E0.m4784a(C5620q.f19077a.mo8226a(InterfaceC4280i.a.f14547a, InterfaceC4274c.a.f14523d).mo6436d1(new C24002T5(interfaceC4709k, z10, C24006U2.m30346b(EnumC25222A.FastSpatial, c25613qMo31819i))), interfaceC4709k, C23882C3.m30275a(C25238Q.f86209s / 2, 4, 0L, false)), j12, interfaceC6991f0);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iM31805K2 = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM4886b2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K2))) {
                C1356b.m2281b(iM31805K2, c25613qMo31819i, iM31805K2, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1236071411);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.s5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4709k interfaceC4709k2 = interfaceC4709k;
                    InterfaceC6991f0 interfaceC6991f1 = interfaceC6991f0;
                    C24199t5.m30434b(interfaceC4280i, z10, z11, c24171p5, interfaceC4709k2, interfaceC6991f1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
