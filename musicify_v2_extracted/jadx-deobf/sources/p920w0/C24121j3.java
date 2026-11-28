package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p089E1.C0952L;
import p089E1.InterfaceC0965Z;
import p118F9.C1356b;
import p134G4.C1516L;
import p134G4.C1521c;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2505j;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p298O4.C4346C;
import p335Q.InterfaceC4709k;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5605l;
import p438V0.InterfaceC6991f0;
import p558b0.C9635S0;
import p558b0.C9638T0;
import p757m1.C20464D;
import p757m1.C20486O;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21298B0;
import p808p1.C21471o0;
import p941x0.C24777G0;
import p941x0.C24828o0;
import p963y0.C25225D;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.j3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24121j3 {

    /* JADX INFO: renamed from: a */
    public static final float f81087a = 4;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30384a(final C0952L c0952l, final InterfaceC21233l interfaceC21233l, final InterfaceC4280i interfaceC4280i, boolean z10, C25665X c25665x, final C1852h c1852h, final C1852h c1852h2, final C1852h c1852h3, final boolean z11, final InterfaceC0965Z interfaceC0965Z, final C9638T0 c9638t0, C9635S0 c9635s0, final boolean z12, int i10, int i11, InterfaceC6991f0 interfaceC6991f0, final C24206u5 c24206u5, InterfaceC25604n interfaceC25604n, final int i12) {
        C0952L c0952l2;
        int i13;
        InterfaceC21233l interfaceC21233l2;
        InterfaceC4280i interfaceC4280i2;
        C1852h c1852h4;
        final boolean z13;
        final C25665X c25665x2;
        final C9635S0 c9635s1;
        final int i14;
        final int i15;
        final InterfaceC6991f0 interfaceC6991f1;
        int i16;
        InterfaceC6991f0 interfaceC6991f0M30368b;
        int i17;
        C9635S0 c9635s2;
        C25665X c25665x3;
        boolean z14;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2057288437);
        if ((i12 & 6) == 0) {
            c0952l2 = c0952l;
            i13 = (c25613qMo31819i.mo31809O(c0952l2) ? 4 : 2) | i12;
        } else {
            c0952l2 = c0952l;
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            interfaceC21233l2 = interfaceC21233l;
            i13 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 32 : 16;
        } else {
            interfaceC21233l2 = interfaceC21233l;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i13 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
        } else {
            interfaceC4280i2 = interfaceC4280i;
        }
        int i18 = i13 | 27648;
        if ((196608 & i12) == 0) {
            i18 = 93184 | i13;
        }
        if ((1572864 & i12) == 0) {
            c1852h4 = c1852h;
            i18 |= c25613qMo31819i.mo31797C(c1852h4) ? 1048576 : 524288;
        } else {
            c1852h4 = c1852h;
        }
        if ((12582912 & i12) == 0) {
            i18 |= c25613qMo31819i.mo31797C(c1852h2) ? 8388608 : 4194304;
        }
        int i19 = i18 | 905969664;
        if (c25613qMo31819i.mo31829s(i19 & 1, ((i19 & 306783379) == 306783378 && (((((c25613qMo31819i.mo31813c(z11) ? (char) 2048 : (char) 1024) | 438) | (c25613qMo31819i.mo31809O(interfaceC0965Z) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ)) | 840433664) & 306783379) == 306783378 && (((c25613qMo31819i.mo31809O(c24206u5) ? (char) 256 : (char) 128) | 22) & C13449BR.forceLyricsButtonEnabled) == 146) ? false : true)) {
            c25613qMo31819i.m31941z0();
            if ((i12 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                C25665X c25665x4 = (C25665X) c25613qMo31819i.mo31835y(C23995S5.f80362a);
                C9635S0 c9635s3 = C9635S0.f34882f;
                int i20 = z12 ? 1 : Log.LOG_LEVEL_OFF;
                C24034Y2 c24034y2 = C24034Y2.f80582a;
                i16 = i20;
                interfaceC6991f0M30368b = C24074d4.m30368b(C25225D.f86053b, c25613qMo31819i);
                i17 = 1;
                c9635s2 = c9635s3;
                c25665x3 = c25665x4;
                z14 = true;
            } else {
                c25613qMo31819i.mo31803I();
                z14 = z10;
                c25665x3 = c25665x;
                c9635s2 = c9635s0;
                i16 = i10;
                i17 = i11;
                interfaceC6991f0M30368b = interfaceC6991f0;
            }
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(-502250010);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1369277167);
            long jM31996b = c25665x3.m31996b();
            if (jM31996b == 16) {
                jM31996b = c24206u5.m30438d(z14, z11, ((Boolean) C1516L.m2614c(interfaceC4709k, c25613qMo31819i, 0).getValue()).booleanValue());
            }
            long j10 = jM31996b;
            c25613qMo31819i.m31917Y(false);
            boolean z15 = z14;
            C9635S0 c9635s4 = c9635s2;
            c25613qMo31819i = c25613qMo31819i;
            C25520F.m31681a(C21298B0.f69175a.mo31680b(c24206u5.f81662k), C1853i.m3073c(-2094276683, true, new C24113i3(interfaceC4280i2, c1852h4, z11, c24206u5, c0952l2, interfaceC21233l2, z15, c25665x3.m31998d(new C25665X(j10, 0L, null, null, null, null, 0L, 0, 0, 0L, 16777214)), c9638t0, c9635s4, z12, i16, i17, interfaceC0965Z, interfaceC4709k, c1852h2, c1852h3, interfaceC6991f0M30368b), c25613qMo31819i), c25613qMo31819i, 56);
            i14 = i16;
            i15 = i17;
            z13 = z15;
            interfaceC6991f1 = interfaceC6991f0M30368b;
            c25665x2 = c25665x3;
            c9635s1 = c9635s4;
        } else {
            c25613qMo31819i.mo31803I();
            z13 = z10;
            c25665x2 = c25665x;
            c9635s1 = c9635s0;
            i14 = i10;
            i15 = i11;
            interfaceC6991f1 = interfaceC6991f0;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Z2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    InterfaceC0965Z interfaceC0965Z2 = interfaceC0965Z;
                    C9638T0 c9638t1 = c9638t0;
                    InterfaceC6991f0 interfaceC6991f2 = interfaceC6991f1;
                    C24206u5 c24206u6 = c24206u5;
                    C24121j3.m30384a(c0952l, interfaceC21233l, interfaceC4280i, z13, c25665x2, c1852h, c1852h2, c1852h3, z11, interfaceC0965Z2, c9638t1, c9635s1, z12, i14, i15, interfaceC6991f2, c24206u6, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:72:0x0106  */
    /* JADX WARN: Code duplicated, block: B:75:0x010c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0129  */
    /* JADX WARN: Code duplicated, block: B:83:0x0145  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m30385b(final String str, final InterfaceC21233l interfaceC21233l, final InterfaceC4280i interfaceC4280i, boolean z10, final C25665X c25665x, final C1852h c1852h, C0002c c0002c, C9638T0 c9638t0, C9635S0 c9635s0, int i10, int i11, final InterfaceC6991f0 interfaceC6991f0, final C24206u5 c24206u5, InterfaceC25604n interfaceC25604n, final int i12, final int i13, final int i14) {
        C1852h c1852h2;
        C9638T0 c9638t1;
        int i15;
        int i16;
        char c10;
        boolean z11;
        final C0002c c0002c2;
        final C9635S0 c9635s1;
        final int i17;
        final C9638T0 c9638t2;
        final int i18;
        final boolean z12;
        C25550S0 c25550s0M31919a0;
        C0002c c0002c3;
        C9635S0 c9635s2;
        int i19;
        boolean z13;
        Object objMo31795A;
        InterfaceC4709k interfaceC4709k;
        long jM31996b;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1901501544);
        int i20 = i12 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16) | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128) | 27648;
        boolean zMo31809O = c25613qMo31819i.mo31809O(c25665x);
        int i21 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i22 = i20 | (zMo31809O ? 131072 : 65536) | 1572864;
        if ((i12 & 12582912) == 0) {
            c1852h2 = c1852h;
            i22 |= c25613qMo31819i.mo31797C(c1852h2) ? 8388608 : 4194304;
        } else {
            c1852h2 = c1852h;
        }
        int i23 = i22 | 905969664;
        int i24 = i13 | 28086;
        int i25 = i14 & 32768;
        if (i25 != 0) {
            i15 = 224694 | i13;
            c9638t1 = c9638t0;
        } else {
            c9638t1 = c9638t0;
            if (c25613qMo31819i.mo31809O(c9638t1)) {
                i21 = 131072;
            }
            i15 = i21 | i24;
        }
        int i26 = 47710208 | i15;
        int i27 = i14 & 524288;
        if (i27 == 0) {
            if ((805306368 & i13) == 0) {
                i16 = i11;
                i26 |= c25613qMo31819i.mo31815e(i16) ? 536870912 : 268435456;
            }
            if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
                c10 = ' ';
            } else {
                c10 = 16;
            }
            int i28 = 6 | c10 | (c25613qMo31819i.mo31809O(c24206u5) ? (char) 256 : (char) 128);
            if ((i23 & 306783379) != 306783378 && (i26 & 306783379) == 306783378 && (i28 & C13449BR.forceLyricsButtonEnabled) == 146) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (c25613qMo31819i.mo31829s(i23 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i12 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    C0002c c0002c4 = InterfaceC0965Z.a.f3110a;
                    if (i25 != 0) {
                        c9638t1 = C9638T0.f34896g;
                    }
                    C9635S0 c9635s3 = C9635S0.f34882f;
                    if (i27 != 0) {
                        i16 = 1;
                    }
                    c0002c3 = c0002c4;
                    c9635s2 = c9635s3;
                    i19 = Integer.MAX_VALUE;
                    z13 = true;
                } else {
                    c25613qMo31819i.mo31803I();
                    z13 = z10;
                    c0002c3 = c0002c;
                    c9635s2 = c9635s0;
                    i19 = i10;
                }
                int i29 = i16;
                C9638T0 c9638t3 = c9638t1;
                c25613qMo31819i.m31918Z();
                c25613qMo31819i.mo31810P(1310051731);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = C2505j.m3997c(c25613qMo31819i);
                }
                interfaceC4709k = (InterfaceC4709k) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.mo31810P(1981927842);
                jM31996b = c25665x.m31996b();
                if (jM31996b == 16) {
                    jM31996b = c24206u5.m30438d(z13, false, ((Boolean) C1516L.m2614c(interfaceC4709k, c25613qMo31819i, 0).getValue()).booleanValue());
                }
                long j10 = jM31996b;
                c25613qMo31819i.m31917Y(false);
                C25520F.m31681a(C21298B0.f69175a.mo31680b(c24206u5.f81662k), C1853i.m3073c(1874034984, true, new C24089f3(interfaceC4280i, c24206u5, str, interfaceC21233l, z13, c25665x.m31998d(new C25665X(j10, 0L, null, null, null, null, 0L, 0, 0, 0L, 16777214)), c9638t3, c9635s2, i19, i29, c0002c3, interfaceC4709k, c1852h2, interfaceC6991f0), c25613qMo31819i), c25613qMo31819i, 56);
                z12 = z13;
                c9638t2 = c9638t3;
                c9635s1 = c9635s2;
                i17 = i19;
                i18 = i29;
                c0002c2 = c0002c3;
            } else {
                c25613qMo31819i.mo31803I();
                c0002c2 = c0002c;
                c9635s1 = c9635s0;
                i17 = i10;
                c9638t2 = c9638t1;
                i18 = i16;
                z12 = z10;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.a3
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i12 | 1);
                        int iM16738m2 = C13017o.m16738m(i13);
                        C25665X c25665x2 = c25665x;
                        C24206u5 c24206u6 = c24206u5;
                        int i30 = i14;
                        C24121j3.m30385b(str, interfaceC21233l, interfaceC4280i, z12, c25665x2, c1852h, c0002c2, c9638t2, c9635s1, i17, i18, interfaceC6991f0, c24206u6, (InterfaceC25604n) obj, iM16738m, iM16738m2, i30);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i26 = 853016576 | i15;
        i16 = i11;
        if (c25613qMo31819i.mo31809O(interfaceC6991f0)) {
            c10 = ' ';
        } else {
            c10 = 16;
        }
        int i210 = 6 | c10 | (c25613qMo31819i.mo31809O(c24206u5) ? (char) 256 : (char) 128);
        if ((i23 & 306783379) != 306783378) {
            z11 = true;
        } else {
            z11 = true;
        }
        if (c25613qMo31819i.mo31829s(i23 & 1, z11)) {
            c25613qMo31819i.m31941z0();
            if ((i12 & 1) != 0) {
                C0002c c0002c5 = InterfaceC0965Z.a.f3110a;
                if (i25 != 0) {
                    c9638t1 = C9638T0.f34896g;
                }
                C9635S0 c9635s4 = C9635S0.f34882f;
                if (i27 != 0) {
                    i16 = 1;
                }
                c0002c3 = c0002c5;
                c9635s2 = c9635s4;
                i19 = Integer.MAX_VALUE;
                z13 = true;
            } else {
                C0002c c0002c6 = InterfaceC0965Z.a.f3110a;
                if (i25 != 0) {
                    c9638t1 = C9638T0.f34896g;
                }
                C9635S0 c9635s5 = C9635S0.f34882f;
                if (i27 != 0) {
                    i16 = 1;
                }
                c0002c3 = c0002c6;
                c9635s2 = c9635s5;
                i19 = Integer.MAX_VALUE;
                z13 = true;
            }
            int i211 = i16;
            C9638T0 c9638t4 = c9638t1;
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(1310051731);
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1981927842);
            jM31996b = c25665x.m31996b();
            if (jM31996b == 16) {
                jM31996b = c24206u5.m30438d(z13, false, ((Boolean) C1516L.m2614c(interfaceC4709k, c25613qMo31819i, 0).getValue()).booleanValue());
            }
            long j11 = jM31996b;
            c25613qMo31819i.m31917Y(false);
            C25520F.m31681a(C21298B0.f69175a.mo31680b(c24206u5.f81662k), C1853i.m3073c(1874034984, true, new C24089f3(interfaceC4280i, c24206u5, str, interfaceC21233l, z13, c25665x.m31998d(new C25665X(j11, 0L, null, null, null, null, 0L, 0, 0, 0L, 16777214)), c9638t4, c9635s2, i19, i211, c0002c3, interfaceC4709k, c1852h2, interfaceC6991f0), c25613qMo31819i), c25613qMo31819i, 56);
            z12 = z13;
            c9638t2 = c9638t4;
            c9635s1 = c9635s2;
            i17 = i19;
            i18 = i211;
            c0002c2 = c0002c3;
        } else {
            c25613qMo31819i.mo31803I();
            c0002c2 = c0002c;
            c9635s1 = c9635s0;
            i17 = i10;
            c9638t2 = c9638t1;
            i18 = i16;
            z12 = z10;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.a3
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i12 | 1);
                    int iM16738m2 = C13017o.m16738m(i13);
                    C25665X c25665x2 = c25665x;
                    C24206u5 c24206u6 = c24206u5;
                    int i30 = i14;
                    C24121j3.m30385b(str, interfaceC21233l, interfaceC4280i, z12, c25665x2, c1852h, c0002c2, c9638t2, c9635s1, i17, i18, interfaceC6991f0, c24206u6, (InterfaceC25604n) obj, iM16738m, iM16738m2, i30);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:254:0x050b  */
    /* JADX WARN: Code duplicated, block: B:256:0x050f  */
    /* JADX WARN: Code duplicated, block: B:259:0x054b  */
    /* JADX WARN: Code duplicated, block: B:260:0x054f  */
    /* JADX WARN: Code duplicated, block: B:263:0x055c  */
    /* JADX WARN: Code duplicated, block: B:265:0x056a  */
    /* JADX INFO: renamed from: c */
    public static final void m30386c(final InterfaceC21237p interfaceC21237p, C1852h c1852h, C1852h c1852h2, final C1852h c1852h3, final C1852h c1852h4, final C1852h c1852h5, C1852h c1852h6, final boolean z10, final AbstractC23933J5.b bVar, final C24777G0.b bVar2, final InterfaceC21233l interfaceC21233l, final C1852h c1852h7, C1852h c1852h8, final C5559T0 c5559t0, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        int i13;
        C1852h c1852h9;
        C1852h c1852h10;
        C1852h c1852h11;
        C25613q c25613q;
        int i14;
        C1852h c1852h12;
        int i15;
        boolean z11;
        Object obj;
        boolean z12;
        Object objMo31795A;
        int iM31805K;
        final C1852h c1852h13 = c1852h6;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(753699262);
        if ((i10 & 6) == 0) {
            i12 = i10 | (c25613qMo31819i.mo31809O(aVar) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h2) ? 2048 : 1024;
        }
        int i16 = i10 & 24576;
        int i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
        if (i16 == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h3) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : 8192;
        }
        if ((i10 & 196608) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h5) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h13) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c25613qMo31819i.mo31809O(bVar) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | ((i11 & 8) == 0 ? c25613qMo31819i.mo31809O(bVar2) : c25613qMo31819i.mo31797C(bVar2) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h7) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31797C(c1852h8) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c25613qMo31819i.mo31809O(c5559t0)) {
                i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            i13 |= i17;
        }
        int i18 = i13;
        if (c25613qMo31819i.mo31829s(i12 & 1, ((i12 & 306783379) == 306783378 && (i18 & 9363) == 9362) ? false : true)) {
            float fM30857h = C24777G0.m30857h(c25613qMo31819i);
            int i19 = i18 & 14;
            boolean zMo31814d = ((i18 & 57344) == 16384) | ((i18 & 112) == 32) | ((i12 & 234881024) == 67108864) | ((i12 & 1879048192) == 536870912) | (i19 == 4 || ((i18 & 8) != 0 && c25613qMo31819i.mo31809O(bVar2))) | c25613qMo31819i.mo31814d(fM30857h);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31814d || objMo31795A2 == c26305a) {
                c25613q = c25613qMo31819i;
                C24145m3 c24145m3 = new C24145m3(interfaceC21233l, z10, bVar, bVar2, c5559t0, fM30857h);
                c25613q.mo31830t(c24145m3);
                objMo31795A2 = c24145m3;
            } else {
                c25613q = c25613qMo31819i;
            }
            C24145m3 c24145m4 = (C24145m3) objMo31795A2;
            EnumC4300n enumC4300n = (EnumC4300n) c25613q.mo31835y(C21471o0.f69657n);
            int iM31805K2 = c25613q.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(r19, c25613q);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar2);
            } else {
                c25613q.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c24145m4, cVar, c25613q);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613q);
            InterfaceC21000g.a.b bVar3 = InterfaceC21000g.a.f68446g;
            if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K2))) {
                C1356b.m2281b(iM31805K2, c25613q, iM31805K2, bVar3);
            }
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613q);
            c1852h7.invoke(c25613q, Integer.valueOf((i18 >> 6) & 14));
            C4276e c4276e = InterfaceC4274c.a.f14524e;
            if (c1852h3 != null) {
                c25613q.mo31810P(2145628269);
                InterfaceC4280i interfaceC4280iMo6436d1 = C20464D.m27011b(aVar, "Leading").mo6436d1(C24128k2.f81118a);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                int iM31805K3 = c25613q.m31805K();
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar2);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q);
                if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K3))) {
                    C1356b.m2281b(iM31805K3, c25613q, iM31805K3, bVar3);
                }
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q);
                C1521c.m2625e((i12 >> 12) & 14, c1852h3, c25613q, true, false);
            } else {
                c25613q.mo31810P(2145874285);
                c25613q.m31917Y(false);
            }
            if (c1852h4 != null) {
                c25613q.mo31810P(2145917003);
                InterfaceC4280i interfaceC4280iMo6436d2 = C20464D.m27011b(r19, "Trailing").mo6436d1(C24128k2.f81118a);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
                int iM31805K4 = c25613q.m31805K();
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iMo6436d2, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar2);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q);
                if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K4))) {
                    C1356b.m2281b(iM31805K4, c25613q, iM31805K4, bVar3);
                }
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q);
                i14 = 0;
                C1521c.m2625e((i12 >> 15) & 14, c1852h4, c25613q, true, false);
            } else {
                i14 = 0;
                c25613q.mo31810P(2146164941);
                c25613q.m31917Y(false);
            }
            float fM8146d = C5550O0.m8146d(c5559t0, enumC4300n);
            float fM8145c = C5550O0.m8145c(c5559t0, enumC4300n);
            if (c1852h3 != null) {
                fM8146d -= fM30857h;
                float f10 = i14;
                if (fM8146d < f10) {
                    fM8146d = f10;
                }
            }
            float f11 = fM8146d;
            if (c1852h4 != null) {
                fM8145c -= fM30857h;
                float f12 = i14;
                if (fM8145c < f12) {
                    fM8145c = f12;
                }
            }
            C4276e c4276e2 = InterfaceC4274c.a.f14520a;
            if (c1852h5 != null) {
                c25613q.mo31810P(2146868920);
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8211v(C5589f1.m8197h(C20464D.m27011b(r19, "Prefix"), C24777G0.f84361f, 0.0f, 2), null, 3), f11, 0.0f, C24777G0.f84360e, 0.0f, 10);
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(c4276e2, false);
                int iM31805K5 = c25613q.m31805K();
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8152j, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar2);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613q);
                if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K5))) {
                    C1356b.m2281b(iM31805K5, c25613q, iM31805K5, bVar3);
                }
                C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613q);
                c1852h12 = c1852h5;
                C1521c.m2625e((i12 >> 18) & 14, c1852h12, c25613q, true, false);
            } else {
                c1852h12 = c1852h5;
                c25613q.mo31810P(2147196621);
                c25613q.m31917Y(false);
            }
            if (c1852h6 != null) {
                c25613q.mo31810P(2147239866);
                InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(C5589f1.m8211v(C5589f1.m8197h(C20464D.m27011b(r19, "Suffix"), C24777G0.f84361f, 0.0f, 2), null, 3), C24777G0.f84360e, 0.0f, fM8145c, 0.0f, 10);
                InterfaceC20508a0 interfaceC20508a0M8225d4 = C5605l.m8225d(c4276e2, false);
                int iM31805K6 = c25613q.m31805K();
                InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM8152j2, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar2);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d4, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T5, eVar, c25613q);
                if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K6))) {
                    C1356b.m2281b(iM31805K6, c25613q, iM31805K6, bVar3);
                }
                C25528H1.m31692c(interfaceC4280iM6435c5, dVar, c25613q);
                c1852h13 = c1852h6;
                i15 = 0;
                C1521c.m2625e((i12 >> 21) & 14, c1852h13, c25613q, true, false);
            } else {
                c1852h13 = c1852h6;
                i15 = 0;
                c25613q.mo31810P(-2147401651);
                c25613q.m31917Y(false);
            }
            InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(C5589f1.m8211v(C5589f1.m8197h(r19, C24777G0.f84361f, 0.0f, 2), null, 3), c1852h12 == null ? f11 : i15, 0.0f, c1852h13 == null ? fM8145c : i15, 0.0f, 10);
            if (c1852h != null) {
                c25613q.mo31810P(-2147031666);
                c1852h10 = c1852h;
                c1852h10.invoke(C20464D.m27011b(r19, "Hint").mo6436d1(interfaceC4280iM8152j3), c25613q, Integer.valueOf((i12 >> 3) & 112));
                c25613q.m31917Y(false);
            } else {
                c1852h10 = c1852h;
                c25613q.mo31810P(-2146940371);
                c25613q.m31917Y(false);
            }
            InterfaceC4280i interfaceC4280iMo6436d3 = C20464D.m27011b(r19, "TextField").mo6436d1(interfaceC4280iM8152j3);
            InterfaceC20508a0 interfaceC20508a0M8225d5 = C5605l.m8225d(c4276e2, true);
            int iM31805K7 = c25613q.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iMo6436d3, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar2);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d5, cVar, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T6, eVar, c25613q);
            if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K7))) {
                C1356b.m2281b(iM31805K7, c25613q, iM31805K7, bVar3);
            }
            C25528H1.m31692c(interfaceC4280iM6435c6, dVar, c25613q);
            interfaceC21237p.invoke(c25613q, Integer.valueOf((i12 >> 3) & 14));
            c25613q.m31917Y(true);
            if (c1852h2 != null) {
                c25613q.mo31810P(-2146287790);
                if (i19 != 4) {
                    if ((i18 & 8) != 0) {
                        obj = bVar2;
                        if (c25613q.mo31797C(obj)) {
                        }
                        objMo31795A = c25613q.mo31795A();
                        if (z12 || objMo31795A == c26305a) {
                            objMo31795A = new C4346C(obj, 7);
                            c25613q.mo31830t(objMo31795A);
                        }
                        InterfaceC4280i interfaceC4280iMo6436d4 = C20464D.m27011b(C5589f1.m8211v(C20486O.m27037a(r19, new C24828o0((InterfaceC21222a) objMo31795A)), null, 3), "Label").mo6436d1(r19);
                        InterfaceC20508a0 interfaceC20508a0M8225d6 = C5605l.m8225d(c4276e2, false);
                        iM31805K = c25613q.m31805K();
                        InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613q.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280iMo6436d4, c25613q);
                        c25613q.mo31801G();
                        if (c25613q.f88052S) {
                            c25613q.mo31802H(aVar2);
                        } else {
                            c25613q.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d6, cVar, c25613q);
                        C25528H1.m31692c(interfaceC25533J0M31912T7, eVar, c25613q);
                        if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K))) {
                            C1356b.m2281b(iM31805K, c25613q, iM31805K, bVar3);
                        }
                        C25528H1.m31692c(interfaceC4280iM6435c7, dVar, c25613q);
                        c1852h11 = c1852h2;
                        C1521c.m2625e((i12 >> 9) & 14, c1852h11, c25613q, true, false);
                    } else {
                        obj = bVar2;
                    }
                    z12 = false;
                    objMo31795A = c25613q.mo31795A();
                    if (z12) {
                        objMo31795A = new C4346C(obj, 7);
                        c25613q.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C4346C(obj, 7);
                        c25613q.mo31830t(objMo31795A);
                    }
                    InterfaceC4280i interfaceC4280iMo6436d5 = C20464D.m27011b(C5589f1.m8211v(C20486O.m27037a(r19, new C24828o0((InterfaceC21222a) objMo31795A)), null, 3), "Label").mo6436d1(r19);
                    InterfaceC20508a0 interfaceC20508a0M8225d7 = C5605l.m8225d(c4276e2, false);
                    iM31805K = c25613q.m31805K();
                    InterfaceC25533J0 interfaceC25533J0M31912T8 = c25613q.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c8 = C4279h.m6435c(interfaceC4280iMo6436d5, c25613q);
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar2);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d7, cVar, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T8, eVar, c25613q);
                    if (c25613q.f88052S) {
                        C1356b.m2281b(iM31805K, c25613q, iM31805K, bVar3);
                    } else {
                        C1356b.m2281b(iM31805K, c25613q, iM31805K, bVar3);
                    }
                    C25528H1.m31692c(interfaceC4280iM6435c8, dVar, c25613q);
                    c1852h11 = c1852h2;
                    C1521c.m2625e((i12 >> 9) & 14, c1852h11, c25613q, true, false);
                } else {
                    obj = bVar2;
                }
                z12 = true;
                objMo31795A = c25613q.mo31795A();
                if (z12) {
                    objMo31795A = new C4346C(obj, 7);
                    c25613q.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C4346C(obj, 7);
                    c25613q.mo31830t(objMo31795A);
                }
                InterfaceC4280i interfaceC4280iMo6436d6 = C20464D.m27011b(C5589f1.m8211v(C20486O.m27037a(r19, new C24828o0((InterfaceC21222a) objMo31795A)), null, 3), "Label").mo6436d1(r19);
                InterfaceC20508a0 interfaceC20508a0M8225d8 = C5605l.m8225d(c4276e2, false);
                iM31805K = c25613q.m31805K();
                InterfaceC25533J0 interfaceC25533J0M31912T9 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c9 = C4279h.m6435c(interfaceC4280iMo6436d6, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar2);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d8, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T9, eVar, c25613q);
                if (c25613q.f88052S) {
                    C1356b.m2281b(iM31805K, c25613q, iM31805K, bVar3);
                } else {
                    C1356b.m2281b(iM31805K, c25613q, iM31805K, bVar3);
                }
                C25528H1.m31692c(interfaceC4280iM6435c9, dVar, c25613q);
                c1852h11 = c1852h2;
                C1521c.m2625e((i12 >> 9) & 14, c1852h11, c25613q, true, false);
            } else {
                c1852h11 = c1852h2;
                c25613q.mo31810P(-2145892819);
                c25613q.m31917Y(false);
            }
            if (c1852h8 != null) {
                c25613q.mo31810P(-2145844304);
                InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(C5589f1.m8211v(C5589f1.m8197h(C20464D.m27011b(r19, "Supporting"), C24777G0.f84363h, 0.0f, 2), null, 3), C23877B5.m30267g());
                InterfaceC20508a0 interfaceC20508a0M8225d9 = C5605l.m8225d(c4276e2, false);
                int iM31805K8 = c25613q.m31805K();
                InterfaceC25533J0 interfaceC25533J0M31912T10 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c10 = C4279h.m6435c(interfaceC4280iM8147e, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar2);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d9, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T10, eVar, c25613q);
                if (c25613q.f88052S || !C19981l.m26521c(c25613q.mo31795A(), Integer.valueOf(iM31805K8))) {
                    C1356b.m2281b(iM31805K8, c25613q, iM31805K8, bVar3);
                }
                C25528H1.m31692c(interfaceC4280iM6435c10, dVar, c25613q);
                c1852h9 = c1852h8;
                z11 = true;
                C1521c.m2625e((i18 >> 9) & 14, c1852h9, c25613q, true, false);
            } else {
                c1852h9 = c1852h8;
                z11 = true;
                c25613q.mo31810P(-2145508915);
                c25613q.m31917Y(false);
            }
            c25613q.m31917Y(z11);
        } else {
            c1852h9 = c1852h8;
            c1852h10 = c1852h;
            c1852h11 = c1852h2;
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C1852h c1852h14 = c1852h11;
            final C1852h c1852h15 = c1852h10;
            final C1852h c1852h16 = c1852h9;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.c3
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C24777G0.b bVar4 = bVar2;
                    C1852h c1852h17 = c1852h7;
                    C1852h c1852h18 = c1852h16;
                    C5559T0 c5559t1 = c5559t0;
                    C24121j3.m30386c(interfaceC21237p, c1852h15, c1852h14, c1852h3, c1852h4, c1852h5, c1852h13, z10, bVar, bVar4, interfaceC21233l, c1852h17, c1852h18, c5559t1, (InterfaceC25604n) obj2, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }
}
