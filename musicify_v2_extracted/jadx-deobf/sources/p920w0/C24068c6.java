package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p048C4.C0558f;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2046C0;
import p170I.C2072P0;
import p212K.C2974Q0;
import p294O0.InterfaceC4280i;
import p377S.C5559T0;
import p438V0.InterfaceC6991f0;
import p648g0.C18613s;
import p803oi.InterfaceC21237p;
import p941x0.C24784K;
import p941x0.C24847y;
import p963y0.C25227F;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w0.c6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24068c6 {

    /* JADX INFO: renamed from: a */
    public static final float f80819a;

    /* JADX INFO: renamed from: b */
    public static final float f80820b = 24;

    /* JADX INFO: renamed from: c */
    public static final float f80821c = 40;

    /* JADX INFO: renamed from: d */
    public static final C5559T0 f80822d;

    static {
        float f10 = 4;
        f80819a = f10;
        float f11 = 8;
        f80822d = new C5559T0(f11, f10, f11, f10);
    }

    /* JADX INFO: renamed from: a */
    public static final void m30364a(final InterfaceC24084e6 interfaceC24084e6, InterfaceC4280i.a aVar, float f10, InterfaceC6991f0 interfaceC6991f0, long j10, long j11, float f11, float f12, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        final InterfaceC4280i.a aVar2;
        final float f13;
        final InterfaceC6991f0 interfaceC6991f1;
        final long j12;
        final long j13;
        final float f14;
        final float f15;
        float f16;
        long jM30426e;
        int i12;
        float f17;
        float f18;
        long jM30426e2;
        InterfaceC4280i.a aVar3;
        InterfaceC6991f0 interfaceC6991f2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-343758958);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC24084e6) : c25613qMo31819i.mo31797C(interfaceC24084e6) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | 3504;
        if ((i10 & 24576) == 0) {
            i13 = i11 | 11696;
        }
        if ((196608 & i10) == 0) {
            i13 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i13 |= 524288;
        }
        int i14 = 113246208 | i13;
        if ((805306368 & i10) == 0) {
            i14 |= c25613qMo31819i.mo31797C(c1852h) ? 536870912 : 268435456;
        }
        if (c25613qMo31819i.mo31829s(i14 & 1, (306783379 & i14) != 306783378)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
                f16 = C24016V5.f80491a;
                InterfaceC6991f0 interfaceC6991f0M30368b = C24074d4.m30368b(C25227F.f86129b, c25613qMo31819i);
                jM30426e = C24173q0.m30426e(C25227F.f86130c, c25613qMo31819i);
                i12 = i14 & (-4186113);
                f17 = 0;
                f18 = 0;
                jM30426e2 = C24173q0.m30426e(C25227F.f86128a, c25613qMo31819i);
                aVar3 = aVar4;
                interfaceC6991f2 = interfaceC6991f0M30368b;
            } else {
                c25613qMo31819i.mo31803I();
                i12 = i14 & (-4186113);
                aVar3 = aVar;
                f16 = f10;
                interfaceC6991f2 = interfaceC6991f0;
                jM30426e = j10;
                jM30426e2 = j11;
                f17 = f11;
                f18 = f12;
            }
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(-1719831991);
            c25613qMo31819i.m31917Y(false);
            int i15 = i12 >> 9;
            c25613q = c25613qMo31819i;
            C24147m5.m30401a(aVar3, interfaceC6991f2, jM30426e2, 0L, f17, f18, null, C1853i.m3073c(-1573998995, true, new C24037Y5(f16, jM30426e, c1852h), c25613qMo31819i), c25613q, (57344 & i15) | 12582912 | (i15 & 458752), 72);
            f13 = f16;
            j12 = jM30426e;
            aVar2 = aVar3;
            interfaceC6991f1 = interfaceC6991f2;
            j13 = jM30426e2;
            f14 = f17;
            f15 = f18;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            aVar2 = aVar;
            f13 = f10;
            interfaceC6991f1 = interfaceC6991f0;
            j12 = j10;
            j13 = j11;
            f14 = f11;
            f15 = f12;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.W5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C24068c6.m30364a(interfaceC24084e6, aVar2, f13, interfaceC6991f1, j12, j13, f14, f15, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30365b(final C24076d6 c24076d6, final C1852h c1852h, final C24116i6 c24116i6, InterfaceC4280i.a aVar, boolean z10, final C1852h c1852h2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC4280i.a aVar2;
        final boolean z11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-293753984);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c24076d6) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= (i10 & 512) == 0 ? c25613qMo31819i.mo31809O(c24116i6) : c25613qMo31819i.mo31797C(c24116i6) ? 256 : 128;
        }
        int i12 = i11 | 14380032;
        if ((100663296 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h2) ? 67108864 : 33554432;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (38347923 & i12) != 38347922)) {
            aVar2 = InterfaceC4280i.a.f14547a;
            C2046C0 c2046c0M3421d = C2072P0.m3421d(c24116i6.f81066b, "tooltip transition", c25613qMo31819i, 48);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                new C18613s(interfaceC25623t0, 1);
                objMo31795A2 = new C24092f6();
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C24784K.m30860a(c24076d6, C1853i.m3073c(-527401546, true, new C24044Z5(c2046c0M3421d, c1852h, (C24092f6) objMo31795A2), c25613qMo31819i), c24116i6, C1853i.m3073c(-23901870, true, new C24052a6(interfaceC25623t0, c1852h2), c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 100663344 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128));
            z11 = true;
        } else {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            z11 = z10;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i.a aVar3 = aVar2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.X5
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    C1852h c1852h4 = c1852h2;
                    C24068c6.m30365b(c24076d6, c1852h3, c24116i6, aVar3, z11, c1852h4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C24116i6 m30366c(InterfaceC25604n interfaceC25604n) {
        C2974Q0 c2974q0 = C24847y.f84577a;
        boolean zMo31813c = interfaceC25604n.mo31813c(false) | interfaceC25604n.mo31809O(c2974q0);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C24116i6(c2974q0);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        return (C24116i6) objMo31795A;
    }
}
