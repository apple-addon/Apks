package p920w0;

import android.view.View;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1356b;
import p151H0.C1852h;
import p170I.C2158w;
import p212K.C2996b0;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p346Qa.C4775a;
import p349Qd.C4787b;
import p368Rb.C5067m;
import p377S.C5517B1;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5604k1;
import p377S.C5605l;
import p377S.C5640w1;
import p377S.C5648z0;
import p438V0.C6966L;
import p438V0.C7017y;
import p757m1.C20464D;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p941x0.InterfaceC24800a0;
import p963y0.C25249e;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25590i0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24207v {

    /* JADX INFO: renamed from: a */
    public static final C25551T f81678a = new C25551T(new C5067m(5));

    /* JADX INFO: renamed from: b */
    public static final float f81679b;

    /* JADX INFO: renamed from: c */
    public static final float f81680c;

    static {
        new C25590i0(new C4775a(6));
        new C2158w(0.8f, 0.0f, 0.8f, 0.15f);
        float f10 = 4;
        f81679b = f10;
        f81680c = 16 - f10;
    }

    /* JADX INFO: renamed from: a */
    public static final void m30439a(final InterfaceC4280i interfaceC4280i, final C1852h c1852h, final C25665X c25665x, final C25665X c25665x2, final C1852h c1852h2, final InterfaceC21238q interfaceC21238q, final float f10, final C5648z0 c5648z0, final C24124j6 c24124j6, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC21238q interfaceC21238q2;
        float f11;
        int i13;
        C4276e.a aVar = InterfaceC4274c.a.f14532m;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2033800111);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c25665x) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(null) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c25665x2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31809O(aVar) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h2) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            interfaceC21238q2 = interfaceC21238q;
            i12 |= c25613qMo31819i.mo31797C(interfaceC21238q2) ? 8388608 : 4194304;
        } else {
            interfaceC21238q2 = interfaceC21238q;
        }
        if ((100663296 & i10) == 0) {
            f11 = f10;
            i12 |= c25613qMo31819i.mo31814d(f11) ? 67108864 : 33554432;
        } else {
            f11 = f10;
        }
        if ((805306368 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c5648z0) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c25613qMo31819i.mo31809O(c24124j6) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(null) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, ((306783379 & i12) == 306783378 && (i13 & 19) == 18) ? false : true)) {
            ((InterfaceC24170p4) c25613qMo31819i.mo31835y(f81678a)).mo30421a(new C24177q4(interfaceC4280i, c1852h, c25665x, c25665x2, c1852h2, interfaceC21238q2, f11, c5648z0, c24124j6), c25613qMo31819i, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.t
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    C24124j6 c24124j7 = c24124j6;
                    C24207v.m30439a(interfaceC4280i, c1852h3, c25665x, c25665x2, c1852h4, interfaceC21238q, f10, c5648z0, c24124j7, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f  */
    /* JADX WARN: Code duplicated, block: B:83:0x013f  */
    /* JADX WARN: Code duplicated, block: B:86:0x014e  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m30440b(final C1852h c1852h, InterfaceC4280i interfaceC4280i, final C1852h c1852h2, final InterfaceC21238q interfaceC21238q, float f10, C5648z0 c5648z0, final C24124j6 c24124j6, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        C5648z0 c5648z1;
        C24124j6 c24124j7;
        int i14;
        boolean z10;
        C25613q c25613q;
        final float f11;
        final InterfaceC4280i interfaceC4280i3;
        final C5648z0 c5648z2;
        C25550S0 c25550s0M31919a0;
        float f12;
        float f13;
        int i15;
        int i16;
        int i17;
        int i18;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1784421840);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31797C(c1852h2)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i12 |= i18;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21238q)) {
                    i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i12 |= i17;
            }
            i13 = i12 | 24576;
            if ((196608 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    c5648z1 = c5648z0;
                    if (c25613qMo31819i.mo31809O(c5648z1)) {
                        i16 = 131072;
                    }
                    i13 |= i16;
                } else {
                    c5648z1 = c5648z0;
                }
                i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                i13 |= i16;
            } else {
                c5648z1 = c5648z0;
            }
            if ((1572864 & i10) == 0) {
                c24124j7 = c24124j6;
                if (c25613qMo31819i.mo31809O(c24124j7)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            } else {
                c24124j7 = c24124j6;
            }
            i14 = i13 | 12582912;
            if ((4793491 & i14) != 4793490) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i14 & 1, z10)) {
                c25613qMo31819i.m31941z0();
                if ((1 & i10) != 0 || c25613qMo31819i.m31925g0()) {
                    if (i19 != 0) {
                        interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                    }
                    f12 = C24132k6.f81136a;
                    if ((i11 & 32) != 0) {
                        WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
                        i14 &= -458753;
                        c5648z1 = new C5648z0(new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b), C5517B1.f18797e | 16);
                    }
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 32) != 0) {
                        i14 &= -458753;
                    }
                    f12 = f10;
                }
                C5648z0 c5648z3 = c5648z1;
                c25613qMo31819i.m31918Z();
                C25665X c25665xM30413a = C24164o6.m30413a(C25249e.f86410b, c25613qMo31819i);
                C25665X c25665x = C25665X.f88248d;
                if (!C4292f.m6472e(f12, Float.NaN) || C4292f.m6472e(f12, Float.POSITIVE_INFINITY)) {
                    f13 = C24132k6.f81136a;
                } else {
                    f13 = f12;
                }
                int i20 = i14 << 12;
                c25613q = c25613qMo31819i;
                C24124j6 c24124j8 = c24124j7;
                InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                m30439a(interfaceC4280i4, c1852h, c25665xM30413a, c25665x, c1852h2, interfaceC21238q, f13, c5648z3, c24124j8, c25613q, ((i14 >> 3) & 14) | 224256 | ((i14 << 3) & 112) | (3670016 & i20) | (29360128 & i20) | (i20 & 1879048192), (i14 >> 18) & 126);
                f11 = f12;
                interfaceC4280i3 = interfaceC4280i4;
                c5648z2 = c5648z3;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                f11 = f10;
                interfaceC4280i3 = interfaceC4280i2;
                c5648z2 = c5648z1;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.s
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h3 = c1852h;
                        C1852h c1852h4 = c1852h2;
                        C24124j6 c24124j9 = c24124j6;
                        C24207v.m30440b(c1852h3, interfaceC4280i3, c1852h4, interfaceC21238q, f11, c5648z2, c24124j9, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31797C(c1852h2)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i12 |= i18;
        }
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(interfaceC21238q)) {
                i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i12 |= i17;
        }
        i13 = i12 | 24576;
        if ((196608 & i10) == 0) {
            if ((i11 & 32) == 0) {
                c5648z1 = c5648z0;
                if (c25613qMo31819i.mo31809O(c5648z1)) {
                    i16 = 131072;
                }
                i13 |= i16;
            } else {
                c5648z1 = c5648z0;
            }
            i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i13 |= i16;
        } else {
            c5648z1 = c5648z0;
        }
        if ((1572864 & i10) == 0) {
            c24124j7 = c24124j6;
            if (c25613qMo31819i.mo31809O(c24124j7)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i13 |= i15;
        } else {
            c24124j7 = c24124j6;
        }
        i14 = i13 | 12582912;
        if ((4793491 & i14) != 4793490) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i14 & 1, z10)) {
            c25613qMo31819i.m31941z0();
            if ((1 & i10) != 0) {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                f12 = C24132k6.f81136a;
                if ((i11 & 32) != 0) {
                    WeakHashMap<View, C5640w1> weakHashMap2 = C5640w1.f19107x;
                    i14 &= -458753;
                    c5648z1 = new C5648z0(new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b), C5517B1.f18797e | 16);
                }
            } else {
                if (i19 != 0) {
                    interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                }
                f12 = C24132k6.f81136a;
                if ((i11 & 32) != 0) {
                    WeakHashMap<View, C5640w1> weakHashMap3 = C5640w1.f19107x;
                    i14 &= -458753;
                    c5648z1 = new C5648z0(new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b), C5517B1.f18797e | 16);
                }
            }
            C5648z0 c5648z4 = c5648z1;
            c25613qMo31819i.m31918Z();
            C25665X c25665xM30413a2 = C24164o6.m30413a(C25249e.f86410b, c25613qMo31819i);
            C25665X c25665x2 = C25665X.f88248d;
            if (C4292f.m6472e(f12, Float.NaN)) {
                f13 = C24132k6.f81136a;
            } else {
                f13 = C24132k6.f81136a;
            }
            int i21 = i14 << 12;
            c25613q = c25613qMo31819i;
            C24124j6 c24124j9 = c24124j7;
            InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
            m30439a(interfaceC4280i5, c1852h, c25665xM30413a2, c25665x2, c1852h2, interfaceC21238q, f13, c5648z4, c24124j9, c25613q, ((i14 >> 3) & 14) | 224256 | ((i14 << 3) & 112) | (3670016 & i21) | (29360128 & i21) | (i21 & 1879048192), (i14 >> 18) & 126);
            f11 = f12;
            interfaceC4280i3 = interfaceC4280i5;
            c5648z2 = c5648z4;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            f11 = f10;
            interfaceC4280i3 = interfaceC4280i2;
            c5648z2 = c5648z1;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.s
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    C24124j6 c24124j10 = c24124j6;
                    C24207v.m30440b(c1852h3, interfaceC4280i3, c1852h4, interfaceC21238q, f11, c5648z2, c24124j10, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30441c(final InterfaceC4280i interfaceC4280i, final InterfaceC24800a0 interfaceC24800a0, final long j10, final long j11, final long j12, long j13, final C1852h c1852h, final C25665X c25665x, final C25665X c25665x2, final InterfaceC21222a interfaceC21222a, final C5584e.f fVar, final C4276e.a aVar, final C1852h c1852h2, C1852h c1852h3, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        final long j14;
        C1852h c1852h4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(126395868);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(interfaceC24800a0) ? 32 : 16) | (c25613qMo31819i.mo31816f(j10) ? 256 : 128) | (c25613qMo31819i.mo31816f(j11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31816f(j12) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        boolean zMo31816f = c25613qMo31819i.mo31816f(j13);
        int i12 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        int i13 = i11 | (zMo31816f ? 131072 : 65536) | (c25613qMo31819i.mo31797C(c1852h) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(c25665x) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(null) ? 67108864 : 33554432) | (c25613qMo31819i.mo31809O(c25665x2) ? 536870912 : 268435456);
        int i14 = 1600566 | (c25613qMo31819i.mo31809O(aVar) ? 256 : 128);
        if (c25613qMo31819i.mo31797C(c1852h2)) {
            i12 = 131072;
        }
        int i15 = i14 | i12 | (c25613qMo31819i.mo31814d(f10) ? 8388608 : 4194304);
        if (c25613qMo31819i.mo31829s(i13 & 1, ((i13 & 306783379) == 306783378 && (4793491 & i15) == 4793490) ? false : true)) {
            boolean z10 = ((i13 & 112) == 32) | ((i15 & 896) == 256) | ((29360128 & i15) == 8388608);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new C24148m6(interfaceC24800a0, fVar, aVar, f10);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C24148m6 c24148m6 = (C24148m6) objMo31795A;
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c24148m6, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM27011b = C20464D.m27011b(aVar3, "navigationIcon");
            float f11 = f81679b;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM27011b, f11, 0.0f, 0.0f, 0.0f, 14);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iM31805K2 = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K2))) {
                C1356b.m2281b(iM31805K2, c25613qMo31819i, iM31805K2, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C25551T c25551t = C24215w0.f81714a;
            C25520F.m31681a(c25551t.mo31680b(new C7017y(j10)), c1852h2, c25613qMo31819i, ((i15 >> 12) & 112) | 8);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(-1359701523);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C20464D.m27011b(aVar3, "title"), f11, 0.0f, 2);
            c25613qMo31819i.mo31810P(510340109);
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8150h.mo6436d1(aVar3);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C2996b0(interfaceC21222a, 10);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iMo6436d1, (InterfaceC21233l) objMo31795A2);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iM31805K3 = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM9336a, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K3))) {
                C1356b.m2281b(iM31805K3, c25613qMo31819i, iM31805K3, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            C4787b.m7060d(j11, c25665x, c1852h, c25613qMo31819i, ((i13 >> 9) & 14) | ((i13 >> 18) & 112) | ((i13 >> 12) & 896));
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(C20464D.m27011b(aVar3, "actionIcons"), 0.0f, 0.0f, f11, 0.0f, 11);
            InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(c4276e, false);
            int iM31805K4 = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8152j2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K4))) {
                C1356b.m2281b(iM31805K4, c25613qMo31819i, iM31805K4, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
            j14 = j13;
            c1852h4 = c1852h3;
            C25520F.m31681a(c25551t.mo31680b(new C7017y(j14)), c1852h4, c25613qMo31819i, 56);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(true);
        } else {
            j14 = j13;
            c1852h4 = c1852h3;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C1852h c1852h5 = c1852h4;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC24800a0, j10, j11, j12, j14, c1852h, c25665x, c25665x2, interfaceC21222a, fVar, aVar, c1852h2, c1852h5, f10, i10) { // from class: w0.u

                /* JADX INFO: renamed from: H */
                public final /* synthetic */ C1852h f81592H;

                /* JADX INFO: renamed from: L */
                public final /* synthetic */ float f81593L;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC24800a0 f81595b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f81596c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f81597d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ long f81598e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ long f81599f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1852h f81600g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ C25665X f81601h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C25665X f81602j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21222a f81603k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ C5584e.f f81604l;

                /* JADX INFO: renamed from: x */
                public final /* synthetic */ C4276e.a f81605x;

                /* JADX INFO: renamed from: y */
                public final /* synthetic */ C1852h f81606y;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C1852h c1852h6 = this.f81592H;
                    float f12 = this.f81593L;
                    C24207v.m30441c(this.f81594a, this.f81595b, this.f81596c, this.f81597d, this.f81598e, this.f81599f, this.f81600g, this.f81601h, this.f81602j, this.f81603k, this.f81604l, this.f81605x, this.f81606y, c1852h6, f12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
