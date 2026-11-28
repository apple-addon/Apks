package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.C16116M;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0101g;
import p118F9.C1356b;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2505j;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p371Re.C5173M;
import p377S.C5589f1;
import p377S.C5605l;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p757m1.C20535o;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24271l;
import p921w1.C24281v;
import p963y0.C25235N;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23957N1 {
    /* JADX INFO: renamed from: a */
    public static final void m30299a(InterfaceC21222a interfaceC21222a, InterfaceC6991f0 interfaceC6991f0, C23915H1 c23915h1, C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC21222a interfaceC21222a2;
        final C1852h c1852h2;
        final C23915H1 c23915h2;
        final InterfaceC6991f0 interfaceC6991f1;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-399178234);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(aVar) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(true) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23915h1) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        int i12 = i11 | 196608;
        if ((1572864 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 1048576 : 524288;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (599187 & i12) != 599186)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                interfaceC6991f0 = C24074d4.m30368b(C25235N.f86175b, c25613qMo31819i);
            } else {
                c25613qMo31819i.mo31803I();
            }
            int i13 = i12 & (-7169);
            InterfaceC6991f0 interfaceC6991f2 = interfaceC6991f0;
            c25613qMo31819i.m31918Z();
            int i14 = (i13 & 14) | 196608 | (i13 & 112) | (i13 & 896) | (57344 & i13);
            int i15 = i13 << 3;
            interfaceC21222a2 = interfaceC21222a;
            m30302d(interfaceC21222a2, interfaceC6991f2, c23915h1, c1852h, c25613qMo31819i, i14 | (3670016 & i15) | (i15 & 29360128));
            c23915h2 = c23915h1;
            c1852h2 = c1852h;
            interfaceC6991f1 = interfaceC6991f2;
        } else {
            interfaceC21222a2 = interfaceC21222a;
            c1852h2 = c1852h;
            c23915h2 = c23915h1;
            c25613qMo31819i.mo31803I();
            interfaceC6991f1 = interfaceC6991f0;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.L1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C23915H1 c23915h3 = c23915h2;
                    C1852h c1852h3 = c1852h2;
                    C23957N1.m30299a(interfaceC21222a3, interfaceC6991f1, c23915h3, c1852h3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m30300b(final InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, boolean z10, C23915H1 c23915h1, InterfaceC6991f0 interfaceC6991f0, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        final InterfaceC4280i interfaceC4280i2;
        int i13;
        boolean z11;
        int i14;
        int i15;
        boolean z12;
        final InterfaceC6991f0 interfaceC6991f1;
        final boolean z13;
        final C23915H1 c23915h2;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i3;
        C23915H1 c23915h1M30287a;
        InterfaceC6991f0 interfaceC6991f0M30368b;
        boolean z14;
        InterfaceC4280i interfaceC4280i4;
        int i16;
        int i17;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1413012038);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    z11 = z10;
                    if (c25613qMo31819i.mo31813c(z11)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i10 & 3072) == 0) {
                    i12 |= 1024;
                }
                i15 = i12 | 24576;
                if ((196608 & i10) == 0) {
                    i15 = 90112 | i12;
                }
                if ((1572864 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(c1852h)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i15 |= i17;
                }
                if ((599187 & i15) != 599186) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (c25613qMo31819i.mo31829s(i15 & 1, z12)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        if (i18 != 0) {
                            interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i3 = interfaceC4280i2;
                        }
                        boolean z15 = i13 == 0 ? z11 : true;
                        c23915h1M30287a = C23922I1.m30287a(c25613qMo31819i);
                        interfaceC6991f0M30368b = C24074d4.m30368b(C25235N.f86175b, c25613qMo31819i);
                        z14 = z15;
                        interfaceC4280i4 = interfaceC4280i3;
                        i16 = i15 & (-465921);
                    } else {
                        c25613qMo31819i.mo31803I();
                        i16 = i15 & (-465921);
                        c23915h1M30287a = c23915h1;
                        interfaceC6991f0M30368b = interfaceC6991f0;
                        interfaceC4280i4 = interfaceC4280i2;
                        z14 = z11;
                    }
                    c25613qMo31819i.m31918Z();
                    int i19 = i16 << 3;
                    m30301c(interfaceC4280i4, interfaceC21222a, z14, interfaceC6991f0M30368b, c23915h1M30287a, c1852h, c25613qMo31819i, ((i16 >> 3) & 14) | (i19 & 112) | (i16 & 896) | (i19 & 458752) | (i16 & 3670016));
                    interfaceC4280i2 = interfaceC4280i4;
                    z13 = z14;
                    interfaceC6991f1 = interfaceC6991f0M30368b;
                    c23915h2 = c23915h1M30287a;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC6991f1 = interfaceC6991f0;
                    z13 = z11;
                    c23915h2 = c23915h1;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.J1
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h2 = c1852h;
                            C23957N1.m30300b(interfaceC21222a, interfaceC4280i2, z13, c23915h2, interfaceC6991f1, c1852h2, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= C13449BR.showDescription;
            z11 = z10;
            if ((i10 & 3072) == 0) {
                i12 |= 1024;
            }
            i15 = i12 | 24576;
            if ((196608 & i10) == 0) {
                i15 = 90112 | i12;
            }
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i15 |= i17;
            }
            if ((599187 & i15) != 599186) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i15 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 == 0) {
                    }
                    c23915h1M30287a = C23922I1.m30287a(c25613qMo31819i);
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25235N.f86175b, c25613qMo31819i);
                    z14 = z15;
                    interfaceC4280i4 = interfaceC4280i3;
                    i16 = i15 & (-465921);
                } else {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 == 0) {
                    }
                    c23915h1M30287a = C23922I1.m30287a(c25613qMo31819i);
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25235N.f86175b, c25613qMo31819i);
                    z14 = z15;
                    interfaceC4280i4 = interfaceC4280i3;
                    i16 = i15 & (-465921);
                }
                c25613qMo31819i.m31918Z();
                int i110 = i16 << 3;
                m30301c(interfaceC4280i4, interfaceC21222a, z14, interfaceC6991f0M30368b, c23915h1M30287a, c1852h, c25613qMo31819i, ((i16 >> 3) & 14) | (i110 & 112) | (i16 & 896) | (i110 & 458752) | (i16 & 3670016));
                interfaceC4280i2 = interfaceC4280i4;
                z13 = z14;
                interfaceC6991f1 = interfaceC6991f0M30368b;
                c23915h2 = c23915h1M30287a;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC6991f1 = interfaceC6991f0;
                z13 = z11;
                c23915h2 = c23915h1;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.J1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        C23957N1.m30300b(interfaceC21222a, interfaceC4280i2, z13, c23915h2, interfaceC6991f1, c1852h2, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z11 = z10;
                if (c25613qMo31819i.mo31813c(z11)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i10 & 3072) == 0) {
                i12 |= 1024;
            }
            i15 = i12 | 24576;
            if ((196608 & i10) == 0) {
                i15 = 90112 | i12;
            }
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i15 |= i17;
            }
            if ((599187 & i15) != 599186) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c25613qMo31819i.mo31829s(i15 & 1, z12)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 == 0) {
                    }
                    c23915h1M30287a = C23922I1.m30287a(c25613qMo31819i);
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25235N.f86175b, c25613qMo31819i);
                    z14 = z15;
                    interfaceC4280i4 = interfaceC4280i3;
                    i16 = i15 & (-465921);
                } else {
                    if (i18 != 0) {
                        interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i3 = interfaceC4280i2;
                    }
                    if (i13 == 0) {
                    }
                    c23915h1M30287a = C23922I1.m30287a(c25613qMo31819i);
                    interfaceC6991f0M30368b = C24074d4.m30368b(C25235N.f86175b, c25613qMo31819i);
                    z14 = z15;
                    interfaceC4280i4 = interfaceC4280i3;
                    i16 = i15 & (-465921);
                }
                c25613qMo31819i.m31918Z();
                int i111 = i16 << 3;
                m30301c(interfaceC4280i4, interfaceC21222a, z14, interfaceC6991f0M30368b, c23915h1M30287a, c1852h, c25613qMo31819i, ((i16 >> 3) & 14) | (i111 & 112) | (i16 & 896) | (i111 & 458752) | (i16 & 3670016));
                interfaceC4280i2 = interfaceC4280i4;
                z13 = z14;
                interfaceC6991f1 = interfaceC6991f0M30368b;
                c23915h2 = c23915h1M30287a;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC6991f1 = interfaceC6991f0;
                z13 = z11;
                c23915h2 = c23915h1;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.J1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        C23957N1.m30300b(interfaceC21222a, interfaceC4280i2, z13, c23915h2, interfaceC6991f1, c1852h2, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        z11 = z10;
        if ((i10 & 3072) == 0) {
            i12 |= 1024;
        }
        i15 = i12 | 24576;
        if ((196608 & i10) == 0) {
            i15 = 90112 | i12;
        }
        if ((1572864 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h)) {
                i17 = 1048576;
            } else {
                i17 = 524288;
            }
            i15 |= i17;
        }
        if ((599187 & i15) != 599186) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c25613qMo31819i.mo31829s(i15 & 1, z12)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i18 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 == 0) {
                }
                c23915h1M30287a = C23922I1.m30287a(c25613qMo31819i);
                interfaceC6991f0M30368b = C24074d4.m30368b(C25235N.f86175b, c25613qMo31819i);
                z14 = z15;
                interfaceC4280i4 = interfaceC4280i3;
                i16 = i15 & (-465921);
            } else {
                if (i18 != 0) {
                    interfaceC4280i3 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i3 = interfaceC4280i2;
                }
                if (i13 == 0) {
                }
                c23915h1M30287a = C23922I1.m30287a(c25613qMo31819i);
                interfaceC6991f0M30368b = C24074d4.m30368b(C25235N.f86175b, c25613qMo31819i);
                z14 = z15;
                interfaceC4280i4 = interfaceC4280i3;
                i16 = i15 & (-465921);
            }
            c25613qMo31819i.m31918Z();
            int i112 = i16 << 3;
            m30301c(interfaceC4280i4, interfaceC21222a, z14, interfaceC6991f0M30368b, c23915h1M30287a, c1852h, c25613qMo31819i, ((i16 >> 3) & 14) | (i112 & 112) | (i16 & 896) | (i112 & 458752) | (i16 & 3670016));
            interfaceC4280i2 = interfaceC4280i4;
            z13 = z14;
            interfaceC6991f1 = interfaceC6991f0M30368b;
            c23915h2 = c23915h1M30287a;
        } else {
            c25613qMo31819i.mo31803I();
            interfaceC6991f1 = interfaceC6991f0;
            z13 = z11;
            c23915h2 = c23915h1;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.J1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C23957N1.m30300b(interfaceC21222a, interfaceC4280i2, z13, c23915h2, interfaceC6991f1, c1852h2, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30301c(final InterfaceC4280i interfaceC4280i, final InterfaceC21222a interfaceC21222a, final boolean z10, final InterfaceC6991f0 interfaceC6991f0, final C23915H1 c23915h1, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1134296466);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC6991f0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23915h1) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(null) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 1048576 : 524288;
        }
        int i12 = i11;
        if (c25613qMo31819i.mo31829s(i12 & 1, (599187 & i12) != 599186)) {
            c25613qMo31819i.mo31810P(977045485);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C20535o c20535o = C24019W1.f80494a;
            InterfaceC4280i interfaceC4280iM7510c = C5173M.m7510c(C2980U.m4800b(C3058w.m4886b(C3300f.m5179f(C5589f1.m8204o(C23922I1.m30288b(), interfaceC4280i.mo6436d1(C24128k2.f81118a)), interfaceC6991f0), z10 ? c23915h1.f80010a : c23915h1.f80012c, interfaceC6991f0), interfaceC4709k, C23882C3.m30275a(0.0f, 7, 0L, false), z10, new C24271l(0), interfaceC21222a, 8));
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            c25613q = c25613qMo31819i;
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM7510c, c25613q);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613q);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613q, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613q);
            C25520F.m31681a(C24215w0.f81714a.mo31680b(new C7017y(z10 ? c23915h1.f80011b : c23915h1.f80013d)), c1852h, c25613q, ((i12 >> 15) & 112) | 8);
            c25613q.m31917Y(true);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.K1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C23957N1.m30301c(interfaceC4280i, interfaceC21222a, z10, interfaceC6991f0, c23915h1, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30302d(InterfaceC21222a interfaceC21222a, InterfaceC6991f0 interfaceC6991f0, C23915H1 c23915h1, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613q;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-171935091);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(aVar) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(true) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC6991f0) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c23915h1) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(null) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(null) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 8388608 : 4194304;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (4793491 & i11) != 4793490)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0101g(8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            int i12 = i11 & 8078;
            int i13 = i11 << 9;
            c25613q = c25613qMo31819i;
            C24147m5.m30403c(interfaceC21222a, C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A), true, interfaceC6991f0, c23915h1.f80010a, c23915h1.f80011b, 0.0f, null, null, C1853i.m3073c(669231714, true, new C23950M1(c1852h), c25613qMo31819i), c25613q, i12 | (234881024 & i13) | (i13 & 1879048192), 192);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16116M(interfaceC21222a, interfaceC6991f0, c23915h1, c1852h, i10);
        }
    }
}
