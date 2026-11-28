package p389Sb;

import bi.C10055G;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p195J3.C2444A;
import p195J3.C2533x;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4302p;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p488Xb.C7782f;
import p757m1.AbstractC20556y0;
import p757m1.C20486O;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20514d0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p837qi.C22829a;
import p902ui.C23539j;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.W5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5981W5 {

    /* JADX INFO: renamed from: Sb.W5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4280i f20181a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C5988X5 f20182b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f20183c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f20184d;

        public a(InterfaceC4280i interfaceC4280i, C5988X5 c5988x5, long j10, boolean z10) {
            this.f20181a = interfaceC4280i;
            this.f20182b = c5988x5;
            this.f20183c = j10;
            this.f20184d = z10;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C5988X5 c5988x5 = this.f20182b;
                C5981W5.m8378c(this.f20181a, c5988x5, c5988x5.f20210b, this.f20183c, this.f20184d, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Sb.W5$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5988X5 f20185a;

        public b(C5988X5 c5988x5) {
            this.f20185a = c5988x5;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C5981W5.m8379d(null, this.f20185a, interfaceC25604n2, 0, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8376a(final InterfaceC4280i interfaceC4280i, final long j10, final C1852h c1852h, final C1852h c1852h2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-782197025);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(2058548404);
            boolean z10 = (i11 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5974V5(j10);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c1852h.invoke(c25613qMo31819i, Integer.valueOf((i11 >> 6) & 14));
            C2044B0.m3393g((i11 >> 9) & 14, c1852h2, c25613qMo31819i, true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.S5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    C5981W5.m8376a(interfaceC4280i, j10, c1852h3, c1852h4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0182  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0160  */
    /* JADX WARN: Code duplicated, block: B:92:0x0162  */
    /* JADX WARN: Code duplicated, block: B:95:0x016d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0170  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    /* JADX INFO: renamed from: b */
    public static final void m8377b(final InterfaceC4280i interfaceC4280i, InterfaceC4280i interfaceC4280i2, final boolean z10, final long j10, final C5988X5 c5988x5, C5988X5 c5988x6, boolean z11, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i3;
        int i13;
        final C5988X5 c5988x7;
        int i14;
        int i15;
        boolean z12;
        int i16;
        InterfaceC4280i interfaceC4280i4;
        final boolean z13;
        C1852h c1852hM3073c;
        C1852h c1852hM3073c2;
        C5988X5 c5988x8;
        C1852h c1852h;
        final InterfaceC4280i interfaceC4280i5;
        C20956E.a aVar;
        C25550S0 c25550s0M31919a0;
        C25550S0 c25550s0M31919a1;
        int i17;
        int i18;
        int i19;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-13733146);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i3 = interfaceC4280i2;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i3) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31813c(z10)) {
                    i19 = 256;
                } else {
                    i19 = 128;
                }
                i12 |= i19;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31816f(j10)) {
                    i18 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i12 |= i18;
            }
            if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31809O(c5988x5)) {
                    i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i17;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    c5988x7 = c5988x6;
                    if (c25613qMo31819i.mo31809O(c5988x7)) {
                        i14 = 131072;
                    } else {
                        i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                    if ((1572864 & i10) == 0) {
                        z12 = z11;
                        if (c25613qMo31819i.mo31813c(z12)) {
                            i16 = 1048576;
                        } else {
                            i16 = 524288;
                        }
                        i12 |= i16;
                    }
                    if ((599187 & i12) == 599186 || !c25613qMo31819i.mo31820j()) {
                        if (i20 != 0) {
                            interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i4 = interfaceC4280i3;
                        }
                        if (i13 != 0) {
                            c5988x7 = null;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        } else {
                            z13 = z12;
                        }
                        c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                        c25613qMo31819i.mo31810P(-286326534);
                        if (c5988x7 == null) {
                            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                            InterfaceC21000g.f68439I.getClass();
                            aVar = InterfaceC21000g.a.f68441b;
                            c25613qMo31819i.mo31801G();
                            if (c25613qMo31819i.f88052S) {
                                c25613qMo31819i.mo31802H(aVar);
                            } else {
                                c25613qMo31819i.mo31828r();
                            }
                            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                            c1852hM3073c.invoke(c25613qMo31819i, 6);
                            c25613qMo31819i.m31917Y(true);
                            c25613qMo31819i.m31917Y(false);
                            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                            if (c25550s0M31919a0 != null) {
                                final InterfaceC4280i interfaceC4280i6 = interfaceC4280i4;
                                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                                    @Override // p803oi.InterfaceC21237p
                                    public final Object invoke(Object obj, Object obj2) {
                                        ((Integer) obj2).getClass();
                                        int iM16738m = C13017o.m16738m(i10 | 1);
                                        InterfaceC4280i interfaceC4280i7 = interfaceC4280i;
                                        C5988X5 c5988x9 = c5988x5;
                                        boolean z14 = z13;
                                        C5981W5.m8377b(interfaceC4280i7, interfaceC4280i6, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                        return Unit.f64582a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        c25613qMo31819i.m31917Y(false);
                        c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                        if (z13) {
                            c5988x8 = c5988x7;
                        } else {
                            c5988x8 = c5988x5;
                        }
                        long j11 = c5988x8.f20211c.f88250b.f88340c;
                        if (z13) {
                            c1852hM3073c = c1852hM3073c2;
                        }
                        if (z13) {
                            c1852h = c1852hM3073c;
                        } else {
                            c1852h = c1852hM3073c2;
                        }
                        m8376a(interfaceC4280i, j11, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                        interfaceC4280i5 = interfaceC4280i4;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC4280i5 = interfaceC4280i3;
                        z13 = z12;
                    }
                    c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a1 != null) {
                        c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.O5
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                C5988X5 c5988x9 = c5988x5;
                                boolean z14 = z13;
                                C5981W5.m8377b(interfaceC4280i, interfaceC4280i5, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i12 |= 1572864;
                z12 = z11;
                if ((599187 & i12) == 599186) {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        c5988x7 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-286326534);
                    if (c5988x7 == null) {
                        C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                        int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a2, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        c1852hM3073c.invoke(c25613qMo31819i, 6);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            final InterfaceC4280i interfaceC4280i7 = interfaceC4280i4;
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM16738m = C13017o.m16738m(i10 | 1);
                                    InterfaceC4280i interfaceC4280i8 = interfaceC4280i;
                                    C5988X5 c5988x9 = c5988x5;
                                    boolean z14 = z13;
                                    C5981W5.m8377b(interfaceC4280i8, interfaceC4280i7, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                    return Unit.f64582a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c25613qMo31819i.m31917Y(false);
                    c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                    if (z13) {
                        c5988x8 = c5988x7;
                    } else {
                        c5988x8 = c5988x5;
                    }
                    long j12 = c5988x8.f20211c.f88250b.f88340c;
                    if (z13) {
                        c1852hM3073c = c1852hM3073c2;
                    }
                    if (z13) {
                        c1852h = c1852hM3073c;
                    } else {
                        c1852h = c1852hM3073c2;
                    }
                    m8376a(interfaceC4280i, j12, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                    interfaceC4280i5 = interfaceC4280i4;
                } else {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        c5988x7 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-286326534);
                    if (c5988x7 == null) {
                        C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                        int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a3, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        c1852hM3073c.invoke(c25613qMo31819i, 6);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            final InterfaceC4280i interfaceC4280i8 = interfaceC4280i4;
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM16738m = C13017o.m16738m(i10 | 1);
                                    InterfaceC4280i interfaceC4280i9 = interfaceC4280i;
                                    C5988X5 c5988x9 = c5988x5;
                                    boolean z14 = z13;
                                    C5981W5.m8377b(interfaceC4280i9, interfaceC4280i8, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                    return Unit.f64582a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c25613qMo31819i.m31917Y(false);
                    c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                    if (z13) {
                        c5988x8 = c5988x7;
                    } else {
                        c5988x8 = c5988x5;
                    }
                    long j13 = c5988x8.f20211c.f88250b.f88340c;
                    if (z13) {
                        c1852hM3073c = c1852hM3073c2;
                    }
                    if (z13) {
                        c1852h = c1852hM3073c;
                    } else {
                        c1852h = c1852hM3073c2;
                    }
                    m8376a(interfaceC4280i, j13, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                    interfaceC4280i5 = interfaceC4280i4;
                }
                c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.O5
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C5988X5 c5988x9 = c5988x5;
                            boolean z14 = z13;
                            C5981W5.m8377b(interfaceC4280i, interfaceC4280i5, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 196608;
            c5988x7 = c5988x6;
            i15 = i11 & 64;
            if (i15 != 0) {
                if ((1572864 & i10) == 0) {
                    z12 = z11;
                    if (c25613qMo31819i.mo31813c(z12)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i12 |= i16;
                }
                if ((599187 & i12) == 599186) {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        c5988x7 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-286326534);
                    if (c5988x7 == null) {
                        C5647z c5647zM8244a4 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                        int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a4, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T4, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode4), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c4, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        c1852hM3073c.invoke(c25613qMo31819i, 6);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            final InterfaceC4280i interfaceC4280i9 = interfaceC4280i4;
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM16738m = C13017o.m16738m(i10 | 1);
                                    InterfaceC4280i interfaceC4280i10 = interfaceC4280i;
                                    C5988X5 c5988x9 = c5988x5;
                                    boolean z14 = z13;
                                    C5981W5.m8377b(interfaceC4280i10, interfaceC4280i9, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                    return Unit.f64582a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c25613qMo31819i.m31917Y(false);
                    c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                    if (z13) {
                        c5988x8 = c5988x7;
                    } else {
                        c5988x8 = c5988x5;
                    }
                    long j14 = c5988x8.f20211c.f88250b.f88340c;
                    if (z13) {
                        c1852hM3073c = c1852hM3073c2;
                    }
                    if (z13) {
                        c1852h = c1852hM3073c;
                    } else {
                        c1852h = c1852hM3073c2;
                    }
                    m8376a(interfaceC4280i, j14, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                    interfaceC4280i5 = interfaceC4280i4;
                } else {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        c5988x7 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-286326534);
                    if (c5988x7 == null) {
                        C5647z c5647zM8244a5 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                        int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a5, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T5, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode5), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c5, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        c1852hM3073c.invoke(c25613qMo31819i, 6);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            final InterfaceC4280i interfaceC4280i10 = interfaceC4280i4;
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM16738m = C13017o.m16738m(i10 | 1);
                                    InterfaceC4280i interfaceC4280i11 = interfaceC4280i;
                                    C5988X5 c5988x9 = c5988x5;
                                    boolean z14 = z13;
                                    C5981W5.m8377b(interfaceC4280i11, interfaceC4280i10, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                    return Unit.f64582a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c25613qMo31819i.m31917Y(false);
                    c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                    if (z13) {
                        c5988x8 = c5988x7;
                    } else {
                        c5988x8 = c5988x5;
                    }
                    long j15 = c5988x8.f20211c.f88250b.f88340c;
                    if (z13) {
                        c1852hM3073c = c1852hM3073c2;
                    }
                    if (z13) {
                        c1852h = c1852hM3073c;
                    } else {
                        c1852h = c1852hM3073c2;
                    }
                    m8376a(interfaceC4280i, j15, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                    interfaceC4280i5 = interfaceC4280i4;
                }
                c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.O5
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C5988X5 c5988x9 = c5988x5;
                            boolean z14 = z13;
                            C5981W5.m8377b(interfaceC4280i, interfaceC4280i5, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            z12 = z11;
            if ((599187 & i12) == 599186) {
                if (i20 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    c5988x7 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                c25613qMo31819i.mo31810P(-286326534);
                if (c5988x7 == null) {
                    C5647z c5647zM8244a6 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                    int iHashCode6 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a6, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T6, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode6), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c6, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c1852hM3073c.invoke(c25613qMo31819i, 6);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        final InterfaceC4280i interfaceC4280i11 = interfaceC4280i4;
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                InterfaceC4280i interfaceC4280i12 = interfaceC4280i;
                                C5988X5 c5988x9 = c5988x5;
                                boolean z14 = z13;
                                C5981W5.m8377b(interfaceC4280i12, interfaceC4280i11, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c25613qMo31819i.m31917Y(false);
                c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                if (z13) {
                    c5988x8 = c5988x7;
                } else {
                    c5988x8 = c5988x5;
                }
                long j16 = c5988x8.f20211c.f88250b.f88340c;
                if (z13) {
                    c1852hM3073c = c1852hM3073c2;
                }
                if (z13) {
                    c1852h = c1852hM3073c;
                } else {
                    c1852h = c1852hM3073c2;
                }
                m8376a(interfaceC4280i, j16, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                interfaceC4280i5 = interfaceC4280i4;
            } else {
                if (i20 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    c5988x7 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                c25613qMo31819i.mo31810P(-286326534);
                if (c5988x7 == null) {
                    C5647z c5647zM8244a7 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                    int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a7, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T7, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode7), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c7, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c1852hM3073c.invoke(c25613qMo31819i, 6);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        final InterfaceC4280i interfaceC4280i12 = interfaceC4280i4;
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                InterfaceC4280i interfaceC4280i13 = interfaceC4280i;
                                C5988X5 c5988x9 = c5988x5;
                                boolean z14 = z13;
                                C5981W5.m8377b(interfaceC4280i13, interfaceC4280i12, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c25613qMo31819i.m31917Y(false);
                c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                if (z13) {
                    c5988x8 = c5988x7;
                } else {
                    c5988x8 = c5988x5;
                }
                long j17 = c5988x8.f20211c.f88250b.f88340c;
                if (z13) {
                    c1852hM3073c = c1852hM3073c2;
                }
                if (z13) {
                    c1852h = c1852hM3073c;
                } else {
                    c1852h = c1852hM3073c2;
                }
                m8376a(interfaceC4280i, j17, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                interfaceC4280i5 = interfaceC4280i4;
            }
            c25550s0M31919a1 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a1 != null) {
                c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.O5
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C5988X5 c5988x9 = c5988x5;
                        boolean z14 = z13;
                        C5981W5.m8377b(interfaceC4280i, interfaceC4280i5, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i3 = interfaceC4280i2;
        if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31813c(z10)) {
                i19 = 256;
            } else {
                i19 = 128;
            }
            i12 |= i19;
        }
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31816f(j10)) {
                i18 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i18 = 1024;
            }
            i12 |= i18;
        }
        if ((i10 & 24576) == 0) {
            if (c25613qMo31819i.mo31809O(c5988x5)) {
                i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i17;
        }
        i13 = i11 & 32;
        if (i13 != 0) {
            if ((196608 & i10) == 0) {
                c5988x7 = c5988x6;
                if (c25613qMo31819i.mo31809O(c5988x7)) {
                    i14 = 131072;
                } else {
                    i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i14;
            }
            i15 = i11 & 64;
            if (i15 != 0) {
                if ((1572864 & i10) == 0) {
                    z12 = z11;
                    if (c25613qMo31819i.mo31813c(z12)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i12 |= i16;
                }
                if ((599187 & i12) == 599186) {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        c5988x7 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-286326534);
                    if (c5988x7 == null) {
                        C5647z c5647zM8244a8 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                        int iHashCode8 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T8 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c8 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a8, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T8, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode8), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c8, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        c1852hM3073c.invoke(c25613qMo31819i, 6);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            final InterfaceC4280i interfaceC4280i13 = interfaceC4280i4;
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM16738m = C13017o.m16738m(i10 | 1);
                                    InterfaceC4280i interfaceC4280i14 = interfaceC4280i;
                                    C5988X5 c5988x9 = c5988x5;
                                    boolean z14 = z13;
                                    C5981W5.m8377b(interfaceC4280i14, interfaceC4280i13, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                    return Unit.f64582a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c25613qMo31819i.m31917Y(false);
                    c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                    if (z13) {
                        c5988x8 = c5988x7;
                    } else {
                        c5988x8 = c5988x5;
                    }
                    long j18 = c5988x8.f20211c.f88250b.f88340c;
                    if (z13) {
                        c1852hM3073c = c1852hM3073c2;
                    }
                    if (z13) {
                        c1852h = c1852hM3073c;
                    } else {
                        c1852h = c1852hM3073c2;
                    }
                    m8376a(interfaceC4280i, j18, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                    interfaceC4280i5 = interfaceC4280i4;
                } else {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i3;
                    }
                    if (i13 != 0) {
                        c5988x7 = null;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    } else {
                        z13 = z12;
                    }
                    c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-286326534);
                    if (c5988x7 == null) {
                        C5647z c5647zM8244a9 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                        int iHashCode9 = Long.hashCode(c25613qMo31819i.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T9 = c25613qMo31819i.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c9 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613qMo31819i.mo31801G();
                        if (c25613qMo31819i.f88052S) {
                            c25613qMo31819i.mo31802H(aVar);
                        } else {
                            c25613qMo31819i.mo31828r();
                        }
                        C25528H1.m31692c(c5647zM8244a9, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                        C25528H1.m31692c(interfaceC25533J0M31912T9, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                        C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode9), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c9, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                        c1852hM3073c.invoke(c25613qMo31819i, 6);
                        c25613qMo31819i.m31917Y(true);
                        c25613qMo31819i.m31917Y(false);
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            final InterfaceC4280i interfaceC4280i14 = interfaceC4280i4;
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM16738m = C13017o.m16738m(i10 | 1);
                                    InterfaceC4280i interfaceC4280i15 = interfaceC4280i;
                                    C5988X5 c5988x9 = c5988x5;
                                    boolean z14 = z13;
                                    C5981W5.m8377b(interfaceC4280i15, interfaceC4280i14, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                    return Unit.f64582a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    c25613qMo31819i.m31917Y(false);
                    c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                    if (z13) {
                        c5988x8 = c5988x7;
                    } else {
                        c5988x8 = c5988x5;
                    }
                    long j19 = c5988x8.f20211c.f88250b.f88340c;
                    if (z13) {
                        c1852hM3073c = c1852hM3073c2;
                    }
                    if (z13) {
                        c1852h = c1852hM3073c;
                    } else {
                        c1852h = c1852hM3073c2;
                    }
                    m8376a(interfaceC4280i, j19, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                    interfaceC4280i5 = interfaceC4280i4;
                }
                c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.O5
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C5988X5 c5988x9 = c5988x5;
                            boolean z14 = z13;
                            C5981W5.m8377b(interfaceC4280i, interfaceC4280i5, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 1572864;
            z12 = z11;
            if ((599187 & i12) == 599186) {
                if (i20 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    c5988x7 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                c25613qMo31819i.mo31810P(-286326534);
                if (c5988x7 == null) {
                    C5647z c5647zM8244a10 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                    int iHashCode10 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T10 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c10 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a10, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T10, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode10), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c10, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c1852hM3073c.invoke(c25613qMo31819i, 6);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        final InterfaceC4280i interfaceC4280i15 = interfaceC4280i4;
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                InterfaceC4280i interfaceC4280i16 = interfaceC4280i;
                                C5988X5 c5988x9 = c5988x5;
                                boolean z14 = z13;
                                C5981W5.m8377b(interfaceC4280i16, interfaceC4280i15, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c25613qMo31819i.m31917Y(false);
                c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                if (z13) {
                    c5988x8 = c5988x7;
                } else {
                    c5988x8 = c5988x5;
                }
                long j110 = c5988x8.f20211c.f88250b.f88340c;
                if (z13) {
                    c1852hM3073c = c1852hM3073c2;
                }
                if (z13) {
                    c1852h = c1852hM3073c;
                } else {
                    c1852h = c1852hM3073c2;
                }
                m8376a(interfaceC4280i, j110, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                interfaceC4280i5 = interfaceC4280i4;
            } else {
                if (i20 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    c5988x7 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                c25613qMo31819i.mo31810P(-286326534);
                if (c5988x7 == null) {
                    C5647z c5647zM8244a11 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                    int iHashCode11 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T11 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c11 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a11, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T11, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode11), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c11, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c1852hM3073c.invoke(c25613qMo31819i, 6);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        final InterfaceC4280i interfaceC4280i16 = interfaceC4280i4;
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                InterfaceC4280i interfaceC4280i17 = interfaceC4280i;
                                C5988X5 c5988x9 = c5988x5;
                                boolean z14 = z13;
                                C5981W5.m8377b(interfaceC4280i17, interfaceC4280i16, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c25613qMo31819i.m31917Y(false);
                c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                if (z13) {
                    c5988x8 = c5988x7;
                } else {
                    c5988x8 = c5988x5;
                }
                long j111 = c5988x8.f20211c.f88250b.f88340c;
                if (z13) {
                    c1852hM3073c = c1852hM3073c2;
                }
                if (z13) {
                    c1852h = c1852hM3073c;
                } else {
                    c1852h = c1852hM3073c2;
                }
                m8376a(interfaceC4280i, j111, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                interfaceC4280i5 = interfaceC4280i4;
            }
            c25550s0M31919a1 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a1 != null) {
                c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.O5
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C5988X5 c5988x9 = c5988x5;
                        boolean z14 = z13;
                        C5981W5.m8377b(interfaceC4280i, interfaceC4280i5, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 196608;
        c5988x7 = c5988x6;
        i15 = i11 & 64;
        if (i15 != 0) {
            if ((1572864 & i10) == 0) {
                z12 = z11;
                if (c25613qMo31819i.mo31813c(z12)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i12 |= i16;
            }
            if ((599187 & i12) == 599186) {
                if (i20 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    c5988x7 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                c25613qMo31819i.mo31810P(-286326534);
                if (c5988x7 == null) {
                    C5647z c5647zM8244a12 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                    int iHashCode12 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T12 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c12 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a12, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T12, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode12), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c12, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c1852hM3073c.invoke(c25613qMo31819i, 6);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        final InterfaceC4280i interfaceC4280i17 = interfaceC4280i4;
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                InterfaceC4280i interfaceC4280i18 = interfaceC4280i;
                                C5988X5 c5988x9 = c5988x5;
                                boolean z14 = z13;
                                C5981W5.m8377b(interfaceC4280i18, interfaceC4280i17, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c25613qMo31819i.m31917Y(false);
                c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                if (z13) {
                    c5988x8 = c5988x7;
                } else {
                    c5988x8 = c5988x5;
                }
                long j112 = c5988x8.f20211c.f88250b.f88340c;
                if (z13) {
                    c1852hM3073c = c1852hM3073c2;
                }
                if (z13) {
                    c1852h = c1852hM3073c;
                } else {
                    c1852h = c1852hM3073c2;
                }
                m8376a(interfaceC4280i, j112, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                interfaceC4280i5 = interfaceC4280i4;
            } else {
                if (i20 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i3;
                }
                if (i13 != 0) {
                    c5988x7 = null;
                }
                if (i15 != 0) {
                    z13 = false;
                } else {
                    z13 = z12;
                }
                c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
                c25613qMo31819i.mo31810P(-286326534);
                if (c5988x7 == null) {
                    C5647z c5647zM8244a13 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                    int iHashCode13 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T13 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c13 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a13, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T13, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                    C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode13), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c13, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                    c1852hM3073c.invoke(c25613qMo31819i, 6);
                    c25613qMo31819i.m31917Y(true);
                    c25613qMo31819i.m31917Y(false);
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        final InterfaceC4280i interfaceC4280i18 = interfaceC4280i4;
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i10 | 1);
                                InterfaceC4280i interfaceC4280i19 = interfaceC4280i;
                                C5988X5 c5988x9 = c5988x5;
                                boolean z14 = z13;
                                C5981W5.m8377b(interfaceC4280i19, interfaceC4280i18, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                                return Unit.f64582a;
                            }
                        };
                        return;
                    }
                    return;
                }
                c25613qMo31819i.m31917Y(false);
                c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
                if (z13) {
                    c5988x8 = c5988x7;
                } else {
                    c5988x8 = c5988x5;
                }
                long j113 = c5988x8.f20211c.f88250b.f88340c;
                if (z13) {
                    c1852hM3073c = c1852hM3073c2;
                }
                if (z13) {
                    c1852h = c1852hM3073c;
                } else {
                    c1852h = c1852hM3073c2;
                }
                m8376a(interfaceC4280i, j113, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
                interfaceC4280i5 = interfaceC4280i4;
            }
            c25550s0M31919a1 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a1 != null) {
                c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.O5
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C5988X5 c5988x9 = c5988x5;
                        boolean z14 = z13;
                        C5981W5.m8377b(interfaceC4280i, interfaceC4280i5, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 1572864;
        z12 = z11;
        if ((599187 & i12) == 599186) {
            if (i20 != 0) {
                interfaceC4280i4 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i4 = interfaceC4280i3;
            }
            if (i13 != 0) {
                c5988x7 = null;
            }
            if (i15 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-286326534);
            if (c5988x7 == null) {
                C5647z c5647zM8244a14 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                int iHashCode14 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T14 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c14 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a14, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T14, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode14), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c14, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c1852hM3073c.invoke(c25613qMo31819i, 6);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    final InterfaceC4280i interfaceC4280i19 = interfaceC4280i4;
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            InterfaceC4280i interfaceC4280i110 = interfaceC4280i;
                            C5988X5 c5988x9 = c5988x5;
                            boolean z14 = z13;
                            C5981W5.m8377b(interfaceC4280i110, interfaceC4280i19, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            c25613qMo31819i.m31917Y(false);
            c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
            if (z13) {
                c5988x8 = c5988x7;
            } else {
                c5988x8 = c5988x5;
            }
            long j114 = c5988x8.f20211c.f88250b.f88340c;
            if (z13) {
                c1852hM3073c = c1852hM3073c2;
            }
            if (z13) {
                c1852h = c1852hM3073c;
            } else {
                c1852h = c1852hM3073c2;
            }
            m8376a(interfaceC4280i, j114, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
            interfaceC4280i5 = interfaceC4280i4;
        } else {
            if (i20 != 0) {
                interfaceC4280i4 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i4 = interfaceC4280i3;
            }
            if (i13 != 0) {
                c5988x7 = null;
            }
            if (i15 != 0) {
                z13 = false;
            } else {
                z13 = z12;
            }
            c1852hM3073c = C1853i.m3073c(-2015699364, true, new a(interfaceC4280i4, c5988x5, j10, z10), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-286326534);
            if (c5988x7 == null) {
                C5647z c5647zM8244a15 = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
                int iHashCode15 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T15 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c15 = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a15, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T15, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode15), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c15, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                c1852hM3073c.invoke(c25613qMo31819i, 6);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    final InterfaceC4280i interfaceC4280i110 = interfaceC4280i4;
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.N5
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            InterfaceC4280i interfaceC4280i111 = interfaceC4280i;
                            C5988X5 c5988x9 = c5988x5;
                            boolean z14 = z13;
                            C5981W5.m8377b(interfaceC4280i111, interfaceC4280i110, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            c25613qMo31819i.m31917Y(false);
            c1852hM3073c2 = C1853i.m3073c(1847388010, true, new b(c5988x7), c25613qMo31819i);
            if (z13) {
                c5988x8 = c5988x7;
            } else {
                c5988x8 = c5988x5;
            }
            long j115 = c5988x8.f20211c.f88250b.f88340c;
            if (z13) {
                c1852hM3073c = c1852hM3073c2;
            }
            if (z13) {
                c1852h = c1852hM3073c;
            } else {
                c1852h = c1852hM3073c2;
            }
            m8376a(interfaceC4280i, j115, c1852hM3073c, c1852h, c25613qMo31819i, i12 & 14);
            interfaceC4280i5 = interfaceC4280i4;
        }
        c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Sb.O5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C5988X5 c5988x9 = c5988x5;
                    boolean z14 = z13;
                    C5981W5.m8377b(interfaceC4280i, interfaceC4280i5, z10, j10, c5988x9, c5988x7, z14, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8378c(final InterfaceC4280i firstLineCenter, final C5988X5 c5988x5, final long j10, final long j11, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(615988575);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(firstLineCenter) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5988x5) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            final long j12 = c5988x5.f20211c.f88250b.f88340c;
            C19981l.m26525g(firstLineCenter, "$this$firstLineCenter");
            c25613qMo31819i.mo31810P(1381352510);
            c25613qMo31819i.mo31810P(-1487777017);
            boolean zMo31816f = c25613qMo31819i.mo31816f(j12);
            final int i12 = c5988x5.f20212d;
            boolean zMo31815e = zMo31816f | c25613qMo31819i.mo31815e(i12);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C20486O.m27037a(InterfaceC4280i.a.f14547a, new InterfaceC21238q() { // from class: Sb.E5
                    @Override // p803oi.InterfaceC21238q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        InterfaceC20514d0 layout = (InterfaceC20514d0) obj;
                        InterfaceC20506Z measurable = (InterfaceC20506Z) obj2;
                        C19981l.m26525g(layout, "$this$layout");
                        C19981l.m26525g(measurable, "measurable");
                        AbstractC20556y0 abstractC20556y0Mo27057z = measurable.mo27057z(((C4287a) obj3).f14574a);
                        long j13 = j12;
                        int iM29860h = 1;
                        if (C4302p.m6501d(j13) && C4302p.m6500c(j13) > 0.0f) {
                            int iM29134b = C22829a.m29134b(abstractC20556y0Mo27057z.f66671b / layout.mo6315H0(j13));
                            int i13 = i12;
                            if (i13 < 1) {
                                i13 = 1;
                            }
                            iM29860h = C23539j.m29860h(iM29134b, 1, i13);
                        }
                        int i14 = abstractC20556y0Mo27057z.f66671b;
                        return layout.mo9770G0(abstractC20556y0Mo27057z.f66670a, i14, C10055G.m14318o(new Pair(ExtensionsKt.f52459a, Integer.valueOf((i14 / iM29860h) / 2))), new C5863F5(abstractC20556y0Mo27057z, 0));
                    }
                });
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iMo6436d1 = firstLineCenter.mo6436d1((InterfaceC4280i) objMo31795A);
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C7782f.m10248a(interfaceC4280iMo6436d1, c5988x5.f20209a, c5988x5.f20211c, c5988x5.f20212d, 0, j10, 0L, j11, false, z10, null, c25613q, ((i11 << 9) & 458752) | ((i11 << 12) & 29360128) | ((i11 << 15) & 1879048192), 1360);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.Q5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C5988X5 c5988x6 = c5988x5;
                    long j13 = j11;
                    boolean z11 = z10;
                    C5981W5.m8378c(firstLineCenter, c5988x6, j10, j13, z11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m8379d(InterfaceC4280i interfaceC4280i, final C5988X5 text, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        final InterfaceC4280i interfaceC4280i2;
        int i12;
        C25613q c25613q;
        C19981l.m26525g(text, "text");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2114095481);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        }
        int i14 = i12 | (c25613qMo31819i.mo31809O(text) ? 32 : 16);
        if ((i14 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            if (i13 != 0) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
            }
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(text.f20209a, interfaceC4280i2, text.f20210b, 0L, null, null, null, 0L, null, null, 0L, 2, false, text.f20212d, 0, null, text.f20211c, c25613q, (i14 << 3) & 112, C13449BR.showDescription, 110584);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(text, i10, i11) { // from class: Sb.P5

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C5988X5 f19955b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f19956c;

                {
                    this.f19956c = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C5988X5 c5988x5 = this.f19955b;
                    int i15 = this.f19956c;
                    C5981W5.m8379d(this.f19954a, c5988x5, (InterfaceC25604n) obj, iM16738m, i15);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m8380e(InterfaceC4280i interfaceC4280i, InterfaceC4280i interfaceC4280i2, final InterfaceC5835B5 config, final C5988X5 c5988x5, final C5988X5 c5988x6, C5988X5 c5988x7, final long j10, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        final InterfaceC4280i interfaceC4280i3;
        int i12;
        InterfaceC4280i interfaceC4280i4;
        int i13;
        C5988X5 c5988x8;
        int i14;
        InterfaceC4280i interfaceC4280i5;
        C19981l.m26525g(config, "config");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2014693033);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            interfaceC4280i3 = interfaceC4280i;
        } else {
            interfaceC4280i3 = interfaceC4280i;
            i12 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i3) ? 4 : 2);
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i13 = i12 | 48;
            interfaceC4280i4 = interfaceC4280i2;
        } else {
            interfaceC4280i4 = interfaceC4280i2;
            i13 = i12 | (c25613qMo31819i.mo31809O(interfaceC4280i4) ? 32 : 16);
        }
        int i17 = i13 | (c25613qMo31819i.mo31809O(config) ? 256 : 128) | (c25613qMo31819i.mo31809O(c5988x5) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(c5988x6) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        int i18 = i11 & 32;
        if (i18 != 0) {
            i14 = i17 | 196608;
            c5988x8 = c5988x7;
        } else {
            c5988x8 = c5988x7;
            i14 = i17 | (c25613qMo31819i.mo31809O(c5988x8) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        }
        int i19 = i14 | (c25613qMo31819i.mo31816f(j10) ? 1048576 : 524288) | (c25613qMo31819i.mo31813c(z10) ? 8388608 : 4194304);
        if ((4793491 & i19) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (i15 != 0) {
                interfaceC4280i3 = aVar;
            }
            if (i16 != 0) {
                interfaceC4280i4 = aVar;
            }
            C5988X5 c5988x9 = i18 != 0 ? null : c5988x8;
            if (config instanceof InterfaceC5835B5.a) {
                c25613qMo31819i.mo31810P(1399642906);
                int i20 = ((i19 >> 15) & 896) | (i19 & 112) | ((i19 >> 9) & 7168);
                int i21 = i19 << 3;
                m8377b(C5589f1.m8194e(interfaceC4280i3, 1.0f), interfaceC4280i4, z10, j10, c5988x5, c5988x6, false, c25613qMo31819i, (i21 & 458752) | i20 | (57344 & i21), 64);
                c25613qMo31819i.m31917Y(false);
                c5988x8 = c5988x9;
                interfaceC4280i5 = interfaceC4280i3;
            } else {
                if (!(config instanceof InterfaceC5835B5.c)) {
                    throw C2444A.m3845a(1399641122, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(439621595);
                int i22 = i19 << 3;
                c5988x8 = c5988x9;
                interfaceC4280i5 = interfaceC4280i3;
                m8381f(interfaceC4280i5, interfaceC4280i4, (InterfaceC5835B5.c) config, c5988x8, c5988x5, c5988x6, j10, z10, c25613qMo31819i, (i19 & 126) | ((i19 >> 6) & 7168) | (57344 & i22) | (i22 & 458752) | (3670016 & i19) | (i19 & 29360128));
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
            }
            interfaceC4280i3 = interfaceC4280i5;
        }
        final InterfaceC4280i interfaceC4280i6 = interfaceC4280i4;
        final C5988X5 c5988x10 = c5988x8;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i6, config, c5988x5, c5988x6, c5988x10, j10, z10, i10, i11) { // from class: Sb.R5

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f20015b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC5835B5 f20016c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C5988X5 f20017d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C5988X5 f20018e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C5988X5 f20019f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ long f20020g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ boolean f20021h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f20022j;

                {
                    this.f20022j = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C5988X5 c5988x11 = this.f20017d;
                    boolean z11 = this.f20021h;
                    int i23 = this.f20022j;
                    C5981W5.m8380e(this.f20014a, this.f20015b, this.f20016c, c5988x11, this.f20018e, this.f20019f, this.f20020g, z11, (InterfaceC25604n) obj, iM16738m, i23);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m8381f(final InterfaceC4280i interfaceC4280i, final InterfaceC4280i interfaceC4280i2, final InterfaceC5835B5.c cVar, C5988X5 c5988x5, final C5988X5 c5988x6, final C5988X5 c5988x7, final long j10, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z11;
        C5988X5 c5988x8;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1326932932);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(cVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5988x5) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5988x6) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5988x7) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            z11 = z10;
            i11 |= c25613qMo31819i.mo31813c(z11) ? 8388608 : 4194304;
        } else {
            z11 = z10;
        }
        if ((4793491 & i11) == 4793490 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c5988x8 = c5988x5;
        } else {
            boolean z16 = cVar.f19618e && c5988x5 != null;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            int i12 = i11;
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            float f10 = z16 ? 0.3f : 0.45f;
            float f11 = cVar.f19619f;
            InterfaceC4280i interfaceC4280iM8208s = C5589f1.m8208s(aVar2, f11 * f10);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8208s, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            int i13 = i12 >> 9;
            m8378c(interfaceC4280i2, c5988x6, c5988x6.f20210b, j10, z11, c25613qMo31819i, ((i12 >> 3) & 14) | (i13 & 112) | (i13 & 7168) | (i13 & 57344));
            c25613qMo31819i.m31917Y(true);
            float f12 = C5912M5.f19896a;
            C0953M.m1662c(C5589f1.m8208s(aVar2, f12), c25613qMo31819i);
            if (z16) {
                c25613qMo31819i.mo31810P(-1133555914);
                c25613qMo31819i.mo31810P(-175111284);
                if (c5988x7 == null) {
                    z14 = false;
                } else {
                    z14 = false;
                    m8379d(C5589f1.m8208s(aVar2, 0.25f * f11), c5988x7, c25613qMo31819i, 0, 0);
                }
                c25613qMo31819i.m31917Y(z14);
                C0953M.m1662c(C5589f1.m8208s(aVar2, f12), c25613qMo31819i);
                if (c5988x5 == null) {
                    c5988x8 = c5988x5;
                    z15 = false;
                } else {
                    if (1.0f <= 0.0d) {
                        C6218a.m8500a("invalid weight; must be greater than zero");
                    }
                    c5988x8 = c5988x5;
                    z15 = false;
                    m8379d(new C5642x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), c5988x8, c25613qMo31819i, 0, 0);
                    Unit unit = Unit.f64582a;
                }
                c25613qMo31819i.m31917Y(z15);
                z12 = true;
            } else {
                c5988x8 = c5988x5;
                c25613qMo31819i.mo31810P(-1133041469);
                if (c5988x7 == null) {
                    z12 = true;
                    z13 = false;
                } else {
                    if (1.0f <= 0.0d) {
                        C6218a.m8500a("invalid weight; must be greater than zero");
                    }
                    z12 = true;
                    z13 = false;
                    m8379d(new C5642x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), c5988x7, c25613qMo31819i, 0, 0);
                    Unit unit2 = Unit.f64582a;
                }
                c25613qMo31819i.m31917Y(z13);
            }
            c25613qMo31819i.m31917Y(z12);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C5988X5 c5988x9 = c5988x8;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.T5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C5988X5 c5988x10 = c5988x6;
                    long j11 = j10;
                    boolean z17 = z10;
                    C5981W5.m8381f(interfaceC4280i, interfaceC4280i2, cVar, c5988x9, c5988x10, c5988x7, j11, z17, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
