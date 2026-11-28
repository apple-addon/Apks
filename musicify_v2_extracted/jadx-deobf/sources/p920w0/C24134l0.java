package p920w0;

import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p035Bd.C0354c;
import p048C4.C0558f;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2098c;
import p170I.C2118i1;
import p170I.C2131n;
import p195J3.C2505j;
import p212K.C2965M;
import p253M0.C3584q;
import p292Nj.C4042B;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p335Q.C4700b;
import p335Q.C4702d;
import p335Q.C4705g;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p377S.C5550O0;
import p377S.C5559T0;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p963y0.C25267w;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24134l0 {

    /* JADX INFO: renamed from: a */
    public static final float f81145a;

    /* JADX INFO: renamed from: b */
    public static final C5559T0 f81146b;

    static {
        float f10 = 8;
        f81145a = f10;
        C5550O0.m8143a(f10, 2);
        f81146b = C5550O0.m8143a(f10, 2);
        C5550O0.m8143a(f10, 2);
    }

    /* JADX INFO: renamed from: a */
    public static final void m30393a(final C1852h c1852h, final C25665X c25665x, final long j10, final C1852h c1852h2, final long j11, final long j12, final float f10, final C5559T0 c5559t0, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2070754602);
        int i11 = i10 | (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | (c25613qMo31819i.mo31809O(c25665x) ? 32 : 16) | (c25613qMo31819i.mo31816f(j10) ? 256 : 128) | (c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(null) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(null) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31816f(j11) ? 1048576 : 524288) | (c25613qMo31819i.mo31816f(j12) ? 8388608 : 4194304) | (c25613qMo31819i.mo31814d(f10) ? 67108864 : 33554432) | (c25613qMo31819i.mo31809O(c5559t0) ? 536870912 : 268435456);
        if (c25613qMo31819i.mo31829s(i11 & 1, (306783379 & i11) != 306783378)) {
            C25520F.m31682b(new C25545P0[]{C24215w0.f81714a.mo31680b(new C7017y(j10)), C23995S5.f80362a.mo31680b(c25665x)}, C1853i.m3073c(-668234218, true, new C24110i0(f10, c5559t0, c1852h2, j11, c1852h, j12), c25613qMo31819i), c25613qMo31819i, 56);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c25665x, j10, c1852h2, j11, j12, f10, c5559t0, i10) { // from class: w0.f0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C25665X f80917b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f80918c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C1852h f80919d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ long f80920e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ long f80921f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ float f80922g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ C5559T0 f80923h;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C1852h c1852h3 = this.f80916a;
                    float f11 = this.f80922g;
                    C5559T0 c5559t1 = this.f80923h;
                    C24134l0.m30393a(c1852h3, this.f80917b, this.f80918c, this.f80919d, this.f80920e, this.f80921f, f11, c5559t1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019c  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0104  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0143  */
    /* JADX WARN: Code duplicated, block: B:99:0x0146  */
    /* JADX INFO: renamed from: b */
    public static final void m30394b(final boolean z10, final InterfaceC21222a interfaceC21222a, final C1852h c1852h, final InterfaceC4280i interfaceC4280i, boolean z11, C1852h c1852h2, final InterfaceC6991f0 interfaceC6991f0, final C24014V3 c24014v3, C24035Y3 c24035y3, C2965M c2965m, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C1852h c1852h3;
        InterfaceC4280i interfaceC4280i2;
        boolean z12;
        int i13;
        C1852h c1852h4;
        int i14;
        int i15;
        C24014V3 c24014v4;
        boolean z13;
        final boolean z14;
        final C1852h c1852h5;
        final C24035Y3 c24035y4;
        final C2965M c2965mM558b;
        C25550S0 c25550s0M31919a0;
        int i16;
        long jM30426e;
        long j10;
        long jM9469b;
        float f10;
        float f11;
        boolean z15;
        int i17;
        int i18;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1385473344);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            c1852h3 = c1852h;
            i12 |= c25613qMo31819i.mo31797C(c1852h3) ? 256 : 128;
        } else {
            c1852h3 = c1852h;
        }
        if ((i10 & 3072) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            interfaceC4280i2 = interfaceC4280i;
        }
        int i19 = i11 & 16;
        if (i19 == 0) {
            if ((i10 & 24576) == 0) {
                z12 = z11;
                i12 |= c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    c1852h4 = c1852h2;
                    if (c25613qMo31819i.mo31797C(c1852h4)) {
                        i14 = 131072;
                    } else {
                        i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i14;
                }
                i15 = i12 | 1572864;
                if ((i10 & 12582912) != 0) {
                    if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i15 |= i18;
                }
                if ((100663296 & i10) == 0) {
                    c24014v4 = c24014v3;
                    if (c25613qMo31819i.mo31809O(c24014v4)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i15 |= i17;
                } else {
                    c24014v4 = c24014v3;
                }
                if ((805306368 & i10) == 0) {
                    i15 |= 268435456;
                }
                if ((306783379 & i15) == 306783378) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (c25613qMo31819i.mo31829s(i15 & 1, z13)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        if (i19 != 0) {
                            z12 = true;
                        }
                        if (i13 != 0) {
                            c1852h4 = null;
                        }
                        float f12 = C23908G1.f79968a;
                        float f13 = C25267w.f86640e;
                        C24035Y3 c24035y5 = new C24035Y3(f13, C25267w.f86649n, C25267w.f86646k, C25267w.f86647l, C25267w.f86639d, f13);
                        i16 = i15 & (-1879048193);
                        jM30426e = C24173q0.m30426e(C25267w.f86650o, c25613qMo31819i);
                        j10 = C7017y.f23611h;
                        jM9469b = C7017y.m9469b(C24173q0.m30426e(C25267w.f86643h, c25613qMo31819i), C25267w.f86644i);
                        f10 = C25267w.f86651p;
                        f11 = C25267w.f86648m;
                        if (z12) {
                            if (z10) {
                                jM30426e = j10;
                            }
                        } else if (z10) {
                            jM30426e = j10;
                        } else {
                            jM30426e = jM9469b;
                        }
                        if (z10) {
                            f10 = f11;
                        }
                        c1852h5 = c1852h4;
                        c2965mM558b = C0354c.m558b(jM30426e, f10);
                        z15 = z12;
                        c24035y4 = c24035y5;
                    } else {
                        c25613qMo31819i.mo31803I();
                        i16 = i15 & (-1879048193);
                        z15 = z12;
                        c1852h5 = c1852h4;
                        c24035y4 = c24035y3;
                        c2965mM558b = c2965m;
                    }
                    c25613qMo31819i.m31918Z();
                    int i20 = i16 << 3;
                    int i21 = i16 << 6;
                    C1852h c1852h6 = c1852h3;
                    m30395c(z10, interfaceC4280i2, interfaceC21222a, z15, c1852h6, C24164o6.m30413a(C25267w.f86652q, c25613qMo31819i), c1852h5, interfaceC6991f0, c24014v4, c24035y4, c2965mM558b, C23908G1.f79968a, f81146b, c25613qMo31819i, (i16 & 14) | 12582912 | ((i16 >> 6) & 112) | (i20 & 896) | ((i16 >> 3) & 7168) | (i21 & 57344) | (i20 & 3670016) | (234881024 & i21) | (1879048192 & i21), ((i16 >> 24) & 14) | 224256);
                    z14 = z15;
                } else {
                    c25613qMo31819i.mo31803I();
                    z14 = z12;
                    c1852h5 = c1852h4;
                    c24035y4 = c24035y3;
                    c2965mM558b = c2965m;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.d0
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h7 = c1852h;
                            C24014V3 c24014v5 = c24014v3;
                            C2965M c2965m2 = c2965mM558b;
                            C24134l0.m30394b(z10, interfaceC21222a, c1852h7, interfaceC4280i, z14, c1852h5, interfaceC6991f0, c24014v5, c24035y4, c2965m2, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 196608;
            c1852h4 = c1852h2;
            i15 = i12 | 1572864;
            if ((i10 & 12582912) != 0) {
                if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i15 |= i18;
            }
            if ((100663296 & i10) == 0) {
                c24014v4 = c24014v3;
                if (c25613qMo31819i.mo31809O(c24014v4)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i15 |= i17;
            } else {
                c24014v4 = c24014v3;
            }
            if ((805306368 & i10) == 0) {
                i15 |= 268435456;
            }
            if ((306783379 & i15) == 306783378) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (c25613qMo31819i.mo31829s(i15 & 1, z13)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        c1852h4 = null;
                    }
                    float f14 = C23908G1.f79968a;
                    float f15 = C25267w.f86640e;
                    C24035Y3 c24035y6 = new C24035Y3(f15, C25267w.f86649n, C25267w.f86646k, C25267w.f86647l, C25267w.f86639d, f15);
                    i16 = i15 & (-1879048193);
                    jM30426e = C24173q0.m30426e(C25267w.f86650o, c25613qMo31819i);
                    j10 = C7017y.f23611h;
                    jM9469b = C7017y.m9469b(C24173q0.m30426e(C25267w.f86643h, c25613qMo31819i), C25267w.f86644i);
                    f10 = C25267w.f86651p;
                    f11 = C25267w.f86648m;
                    if (z12) {
                        if (z10) {
                            jM30426e = j10;
                        }
                    } else if (z10) {
                        jM30426e = j10;
                    } else {
                        jM30426e = jM9469b;
                    }
                    if (z10) {
                        f10 = f11;
                    }
                    c1852h5 = c1852h4;
                    c2965mM558b = C0354c.m558b(jM30426e, f10);
                    z15 = z12;
                    c24035y4 = c24035y6;
                } else {
                    if (i19 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        c1852h4 = null;
                    }
                    float f16 = C23908G1.f79968a;
                    float f17 = C25267w.f86640e;
                    C24035Y3 c24035y7 = new C24035Y3(f17, C25267w.f86649n, C25267w.f86646k, C25267w.f86647l, C25267w.f86639d, f17);
                    i16 = i15 & (-1879048193);
                    jM30426e = C24173q0.m30426e(C25267w.f86650o, c25613qMo31819i);
                    j10 = C7017y.f23611h;
                    jM9469b = C7017y.m9469b(C24173q0.m30426e(C25267w.f86643h, c25613qMo31819i), C25267w.f86644i);
                    f10 = C25267w.f86651p;
                    f11 = C25267w.f86648m;
                    if (z12) {
                        if (z10) {
                            jM30426e = j10;
                        }
                    } else if (z10) {
                        jM30426e = j10;
                    } else {
                        jM30426e = jM9469b;
                    }
                    if (z10) {
                        f10 = f11;
                    }
                    c1852h5 = c1852h4;
                    c2965mM558b = C0354c.m558b(jM30426e, f10);
                    z15 = z12;
                    c24035y4 = c24035y7;
                }
                c25613qMo31819i.m31918Z();
                int i22 = i16 << 3;
                int i23 = i16 << 6;
                C1852h c1852h7 = c1852h3;
                m30395c(z10, interfaceC4280i2, interfaceC21222a, z15, c1852h7, C24164o6.m30413a(C25267w.f86652q, c25613qMo31819i), c1852h5, interfaceC6991f0, c24014v4, c24035y4, c2965mM558b, C23908G1.f79968a, f81146b, c25613qMo31819i, (i16 & 14) | 12582912 | ((i16 >> 6) & 112) | (i22 & 896) | ((i16 >> 3) & 7168) | (i23 & 57344) | (i22 & 3670016) | (234881024 & i23) | (1879048192 & i23), ((i16 >> 24) & 14) | 224256);
                z14 = z15;
            } else {
                c25613qMo31819i.mo31803I();
                z14 = z12;
                c1852h5 = c1852h4;
                c24035y4 = c24035y3;
                c2965mM558b = c2965m;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.d0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h8 = c1852h;
                        C24014V3 c24014v5 = c24014v3;
                        C2965M c2965m2 = c2965mM558b;
                        C24134l0.m30394b(z10, interfaceC21222a, c1852h8, interfaceC4280i, z14, c1852h5, interfaceC6991f0, c24014v5, c24035y4, c2965m2, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 24576;
        z12 = z11;
        i13 = i11 & 32;
        if (i13 != 0) {
            if ((196608 & i10) == 0) {
                c1852h4 = c1852h2;
                if (c25613qMo31819i.mo31797C(c1852h4)) {
                    i14 = 131072;
                } else {
                    i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i14;
            }
            i15 = i12 | 1572864;
            if ((i10 & 12582912) != 0) {
                if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i15 |= i18;
            }
            if ((100663296 & i10) == 0) {
                c24014v4 = c24014v3;
                if (c25613qMo31819i.mo31809O(c24014v4)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i15 |= i17;
            } else {
                c24014v4 = c24014v3;
            }
            if ((805306368 & i10) == 0) {
                i15 |= 268435456;
            }
            if ((306783379 & i15) == 306783378) {
                z13 = false;
            } else {
                z13 = true;
            }
            if (c25613qMo31819i.mo31829s(i15 & 1, z13)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i19 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        c1852h4 = null;
                    }
                    float f18 = C23908G1.f79968a;
                    float f19 = C25267w.f86640e;
                    C24035Y3 c24035y8 = new C24035Y3(f19, C25267w.f86649n, C25267w.f86646k, C25267w.f86647l, C25267w.f86639d, f19);
                    i16 = i15 & (-1879048193);
                    jM30426e = C24173q0.m30426e(C25267w.f86650o, c25613qMo31819i);
                    j10 = C7017y.f23611h;
                    jM9469b = C7017y.m9469b(C24173q0.m30426e(C25267w.f86643h, c25613qMo31819i), C25267w.f86644i);
                    f10 = C25267w.f86651p;
                    f11 = C25267w.f86648m;
                    if (z12) {
                        if (z10) {
                            jM30426e = j10;
                        }
                    } else if (z10) {
                        jM30426e = j10;
                    } else {
                        jM30426e = jM9469b;
                    }
                    if (z10) {
                        f10 = f11;
                    }
                    c1852h5 = c1852h4;
                    c2965mM558b = C0354c.m558b(jM30426e, f10);
                    z15 = z12;
                    c24035y4 = c24035y8;
                } else {
                    if (i19 != 0) {
                        z12 = true;
                    }
                    if (i13 != 0) {
                        c1852h4 = null;
                    }
                    float f110 = C23908G1.f79968a;
                    float f111 = C25267w.f86640e;
                    C24035Y3 c24035y9 = new C24035Y3(f111, C25267w.f86649n, C25267w.f86646k, C25267w.f86647l, C25267w.f86639d, f111);
                    i16 = i15 & (-1879048193);
                    jM30426e = C24173q0.m30426e(C25267w.f86650o, c25613qMo31819i);
                    j10 = C7017y.f23611h;
                    jM9469b = C7017y.m9469b(C24173q0.m30426e(C25267w.f86643h, c25613qMo31819i), C25267w.f86644i);
                    f10 = C25267w.f86651p;
                    f11 = C25267w.f86648m;
                    if (z12) {
                        if (z10) {
                            jM30426e = j10;
                        }
                    } else if (z10) {
                        jM30426e = j10;
                    } else {
                        jM30426e = jM9469b;
                    }
                    if (z10) {
                        f10 = f11;
                    }
                    c1852h5 = c1852h4;
                    c2965mM558b = C0354c.m558b(jM30426e, f10);
                    z15 = z12;
                    c24035y4 = c24035y9;
                }
                c25613qMo31819i.m31918Z();
                int i24 = i16 << 3;
                int i25 = i16 << 6;
                C1852h c1852h8 = c1852h3;
                m30395c(z10, interfaceC4280i2, interfaceC21222a, z15, c1852h8, C24164o6.m30413a(C25267w.f86652q, c25613qMo31819i), c1852h5, interfaceC6991f0, c24014v4, c24035y4, c2965mM558b, C23908G1.f79968a, f81146b, c25613qMo31819i, (i16 & 14) | 12582912 | ((i16 >> 6) & 112) | (i24 & 896) | ((i16 >> 3) & 7168) | (i25 & 57344) | (i24 & 3670016) | (234881024 & i25) | (1879048192 & i25), ((i16 >> 24) & 14) | 224256);
                z14 = z15;
            } else {
                c25613qMo31819i.mo31803I();
                z14 = z12;
                c1852h5 = c1852h4;
                c24035y4 = c24035y3;
                c2965mM558b = c2965m;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.d0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h9 = c1852h;
                        C24014V3 c24014v5 = c24014v3;
                        C2965M c2965m2 = c2965mM558b;
                        C24134l0.m30394b(z10, interfaceC21222a, c1852h9, interfaceC4280i, z14, c1852h5, interfaceC6991f0, c24014v5, c24035y4, c2965m2, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 196608;
        c1852h4 = c1852h2;
        i15 = i12 | 1572864;
        if ((i10 & 12582912) != 0) {
            if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i15 |= i18;
        }
        if ((100663296 & i10) == 0) {
            c24014v4 = c24014v3;
            if (c25613qMo31819i.mo31809O(c24014v4)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i15 |= i17;
        } else {
            c24014v4 = c24014v3;
        }
        if ((805306368 & i10) == 0) {
            i15 |= 268435456;
        }
        if ((306783379 & i15) == 306783378) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (c25613qMo31819i.mo31829s(i15 & 1, z13)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i19 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    c1852h4 = null;
                }
                float f112 = C23908G1.f79968a;
                float f113 = C25267w.f86640e;
                C24035Y3 c24035y10 = new C24035Y3(f113, C25267w.f86649n, C25267w.f86646k, C25267w.f86647l, C25267w.f86639d, f113);
                i16 = i15 & (-1879048193);
                jM30426e = C24173q0.m30426e(C25267w.f86650o, c25613qMo31819i);
                j10 = C7017y.f23611h;
                jM9469b = C7017y.m9469b(C24173q0.m30426e(C25267w.f86643h, c25613qMo31819i), C25267w.f86644i);
                f10 = C25267w.f86651p;
                f11 = C25267w.f86648m;
                if (z12) {
                    if (z10) {
                        jM30426e = j10;
                    }
                } else if (z10) {
                    jM30426e = j10;
                } else {
                    jM30426e = jM9469b;
                }
                if (z10) {
                    f10 = f11;
                }
                c1852h5 = c1852h4;
                c2965mM558b = C0354c.m558b(jM30426e, f10);
                z15 = z12;
                c24035y4 = c24035y10;
            } else {
                if (i19 != 0) {
                    z12 = true;
                }
                if (i13 != 0) {
                    c1852h4 = null;
                }
                float f114 = C23908G1.f79968a;
                float f115 = C25267w.f86640e;
                C24035Y3 c24035y11 = new C24035Y3(f115, C25267w.f86649n, C25267w.f86646k, C25267w.f86647l, C25267w.f86639d, f115);
                i16 = i15 & (-1879048193);
                jM30426e = C24173q0.m30426e(C25267w.f86650o, c25613qMo31819i);
                j10 = C7017y.f23611h;
                jM9469b = C7017y.m9469b(C24173q0.m30426e(C25267w.f86643h, c25613qMo31819i), C25267w.f86644i);
                f10 = C25267w.f86651p;
                f11 = C25267w.f86648m;
                if (z12) {
                    if (z10) {
                        jM30426e = j10;
                    }
                } else if (z10) {
                    jM30426e = j10;
                } else {
                    jM30426e = jM9469b;
                }
                if (z10) {
                    f10 = f11;
                }
                c1852h5 = c1852h4;
                c2965mM558b = C0354c.m558b(jM30426e, f10);
                z15 = z12;
                c24035y4 = c24035y11;
            }
            c25613qMo31819i.m31918Z();
            int i26 = i16 << 3;
            int i27 = i16 << 6;
            C1852h c1852h9 = c1852h3;
            m30395c(z10, interfaceC4280i2, interfaceC21222a, z15, c1852h9, C24164o6.m30413a(C25267w.f86652q, c25613qMo31819i), c1852h5, interfaceC6991f0, c24014v4, c24035y4, c2965mM558b, C23908G1.f79968a, f81146b, c25613qMo31819i, (i16 & 14) | 12582912 | ((i16 >> 6) & 112) | (i26 & 896) | ((i16 >> 3) & 7168) | (i27 & 57344) | (i26 & 3670016) | (234881024 & i27) | (1879048192 & i27), ((i16 >> 24) & 14) | 224256);
            z14 = z15;
        } else {
            c25613qMo31819i.mo31803I();
            z14 = z12;
            c1852h5 = c1852h4;
            c24035y4 = c24035y3;
            c2965mM558b = c2965m;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.d0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h10 = c1852h;
                    C24014V3 c24014v5 = c24014v3;
                    C2965M c2965m2 = c2965mM558b;
                    C24134l0.m30394b(z10, interfaceC21222a, c1852h10, interfaceC4280i, z14, c1852h5, interfaceC6991f0, c24014v5, c24035y4, c2965m2, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX INFO: renamed from: c */
    public static final void m30395c(final boolean z10, final InterfaceC4280i interfaceC4280i, final InterfaceC21222a interfaceC21222a, final boolean z11, final C1852h c1852h, final C25665X c25665x, final C1852h c1852h2, final InterfaceC6991f0 interfaceC6991f0, final C24014V3 c24014v3, final C24035Y3 c24035y3, final C2965M c2965m, final float f10, final C5559T0 c5559t0, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        C25613q c25613q;
        long j10;
        float f11;
        C2098c c2098c;
        boolean z12;
        boolean z13;
        C2131n c2131n;
        ?? r10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1786844928);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z11) ? 2048 : 1024;
        }
        int i14 = i10 & 24576;
        int i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
        if (i14 == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 16384 : 8192;
        }
        int i16 = i10 & 196608;
        int i17 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i16 == 0) {
            i12 |= c25613qMo31819i.mo31809O(c25665x) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c25613qMo31819i.mo31797C(null) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c25613qMo31819i.mo31797C(null) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC6991f0) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c25613qMo31819i.mo31809O(c24014v3) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c24035y3) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c2965m) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31814d(f10) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c25613qMo31819i.mo31809O(c5559t0)) {
                i15 = 16384;
            }
            i13 |= i15;
        }
        if ((i11 & 196608) == 0) {
            if (c25613qMo31819i.mo31809O(null)) {
                i17 = 131072;
            }
            i13 |= i17;
        }
        int i18 = i12;
        if (c25613qMo31819i.mo31829s(i18 & 1, ((306783379 & i12) == 306783378 && (i13 & 74899) == 74898) ? false : true)) {
            c25613qMo31819i.mo31810P(73215547);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C4042B(8);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i, false, (InterfaceC21233l) objMo31795A2);
            if (z11) {
                j10 = !z10 ? c24014v3.f80474a : c24014v3.f80482i;
            } else {
                j10 = z10 ? c24014v3.f80483j : c24014v3.f80478e;
            }
            long j11 = j10;
            if (c24035y3 == null) {
                c25613qMo31819i.mo31810P(73531126);
                c25613qMo31819i.m31917Y(false);
                interfaceC4709k = interfaceC4709k;
                r10 = 0;
                c2131n = null;
                z13 = true;
            } else {
                c25613qMo31819i.mo31810P(-828912021);
                int i19 = ((i18 >> 9) & 14) | ((i13 << 3) & 896);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C3584q();
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                C3584q c3584q = (C3584q) objMo31795A3;
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (objMo31795A4 == c26305a) {
                    objMo31795A4 = C0558f.m1093h(null);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A4;
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC4709k);
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C24021W3(interfaceC4709k, c3584q, null);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A5, c25613qMo31819i);
                InterfaceC4708j interfaceC4708j = (InterfaceC4708j) C10083v.m14457m0(c3584q);
                if (!z11) {
                    f11 = c24035y3.f80592f;
                } else if (interfaceC4708j instanceof InterfaceC4711m.b) {
                    f11 = c24035y3.f80588b;
                } else if (interfaceC4708j instanceof C4705g) {
                    f11 = c24035y3.f80590d;
                } else if (interfaceC4708j instanceof C4702d) {
                    f11 = c24035y3.f80589c;
                } else {
                    f11 = interfaceC4708j instanceof C4700b ? c24035y3.f80591e : c24035y3.f80587a;
                }
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                if (objMo31795A6 == c26305a) {
                    objMo31795A6 = new C2098c(new C4292f(f11), C2118i1.f6835c, null, 12);
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                C2098c c2098c2 = (C2098c) objMo31795A6;
                C4292f c4292f = new C4292f(f11);
                boolean zMo31797C = c25613qMo31819i.mo31797C(c2098c2) | c25613qMo31819i.mo31814d(f11) | ((((i19 & 14) ^ 6) > 4 && c25613qMo31819i.mo31813c(z11)) || (i19 & 6) == 4) | c25613qMo31819i.mo31797C(interfaceC4708j);
                Object objMo31795A7 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A7 == c26305a) {
                    c2098c = c2098c2;
                    z12 = false;
                    z13 = true;
                    C24028X3 c24028x3 = new C24028X3(c2098c, f11, z11, interfaceC4708j, interfaceC25623t0, null);
                    c25613qMo31819i.mo31830t(c24028x3);
                    objMo31795A7 = c24028x3;
                } else {
                    c2098c = c2098c2;
                    z12 = false;
                    z13 = true;
                }
                C25555V.m31754g(c4292f, (InterfaceC21237p) objMo31795A7, c25613qMo31819i);
                c2131n = c2098c.f6782c;
                c25613qMo31819i.m31917Y(z12);
                r10 = z12;
            }
            C25613q c25613q2 = c25613qMo31819i;
            C24147m5.m30402b(z10, interfaceC21222a, interfaceC4280iM30493b, z11, interfaceC6991f0, j11, c2131n != null ? ((C4292f) c2131n.f6868b.getValue()).f14580a : (float) r10, c2965m, interfaceC4709k, C1853i.m3073c(-990050154, z13, new C24118j0(c24014v3, z11, z10, c1852h, c25665x, c1852h2, f10, c5559t0), c25613qMo31819i), c25613q2, (i18 & 14) | ((i18 >> 3) & 112) | (i18 & 7168) | ((i18 >> 15) & 57344) | ((i13 << 21) & 1879048192), 192);
            c25613q = c25613q2;
        } else {
            C25613q c25613q3 = c25613qMo31819i;
            c25613q3.mo31803I();
            c25613q = c25613q3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.e0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C1852h c1852h3 = c1852h;
                    C24014V3 c24014v4 = c24014v3;
                    float f12 = f10;
                    C5559T0 c5559t1 = c5559t0;
                    C24134l0.m30395c(z10, interfaceC4280i, interfaceC21222a, z11, c1852h3, c25665x, c1852h2, interfaceC6991f0, c24014v4, c24035y3, c2965m, f12, c5559t1, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }
}
