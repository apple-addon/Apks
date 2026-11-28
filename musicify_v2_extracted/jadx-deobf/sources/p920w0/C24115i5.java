package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.EnumC15503K;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1356b;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5605l;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p757m1.C20464D;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p963y0.C25236O;
import p963y0.EnumC25257m;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.i5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24115i5 {

    /* JADX INFO: renamed from: d */
    public static final float f81062d;

    /* JADX INFO: renamed from: f */
    public static final float f81064f;

    /* JADX INFO: renamed from: a */
    public static final float f81059a = EnumC15503K.SMALLEST_WIDTH_TABLET;

    /* JADX INFO: renamed from: b */
    public static final float f81060b = 30;

    /* JADX INFO: renamed from: c */
    public static final float f81061c = 16;

    /* JADX INFO: renamed from: e */
    public static final float f81063e = 6;

    static {
        float f10 = 8;
        f81062d = f10;
        f81064f = f10;
    }

    /* JADX INFO: renamed from: a */
    public static final void m30376a(final C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C25665X c25665x, final long j10, long j11, InterfaceC25604n interfaceC25604n, final int i10) {
        C1852h c1852h4;
        long j12;
        C25665X c25665x2;
        C1852h c1852h5;
        boolean z10;
        int i11;
        boolean z11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-931325388);
        int i12 = i10 | (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | (c25613qMo31819i.mo31797C(c1852h2) ? 32 : 16) | (c25613qMo31819i.mo31797C(c1852h3) ? 256 : 128) | (c25613qMo31819i.mo31809O(c25665x) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31816f(j10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31816f(j11) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if (c25613qMo31819i.mo31829s(i12 & 1, (74899 & i12) != 74898)) {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, f81061c, 0.0f, c1852h3 == null ? f81062d : 0, 0.0f, 10);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C24067c5();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A;
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C20464D.m27011b(aVar, MimeTypes.BASE_TYPE_TEXT), 0.0f, f81063e, 1);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iM31805K2 = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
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
            C2044B0.m3393g(i12 & 14, c1852h, c25613qMo31819i, true);
            if (c1852h2 != null) {
                c25613qMo31819i.mo31810P(-1014168049);
                InterfaceC4280i interfaceC4280iM27011b = C20464D.m27011b(aVar, "action");
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
                int iM31805K3 = c25613qMo31819i.m31805K();
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM27011b, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                i11 = 8;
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
                c25665x2 = c25665x;
                c1852h4 = c1852h2;
                C25520F.m31682b(new C25545P0[]{C24215w0.f81714a.mo31680b(new C7017y(j10)), C23995S5.f80362a.mo31680b(c25665x2)}, c1852h4, c25613qMo31819i, 8 | (i12 & 112));
                c25613qMo31819i.m31917Y(true);
                z10 = false;
                c25613qMo31819i.m31917Y(false);
            } else {
                c1852h4 = c1852h2;
                c25665x2 = c25665x;
                z10 = false;
                i11 = 8;
                c25613qMo31819i.mo31810P(-1013852841);
                c25613qMo31819i.m31917Y(false);
            }
            if (c1852h3 != null) {
                c25613qMo31819i.mo31810P(-1013804481);
                InterfaceC4280i interfaceC4280iM27011b2 = C20464D.m27011b(aVar, "dismissAction");
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(c4276e, z10);
                int iM31805K4 = c25613qMo31819i.m31805K();
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM27011b2, c25613qMo31819i);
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
                j12 = j11;
                c1852h5 = c1852h3;
                C25520F.m31681a(C24215w0.f81714a.mo31680b(new C7017y(j12)), c1852h5, c25613qMo31819i, i11 | ((i12 >> 3) & 112));
                z11 = true;
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
            } else {
                c1852h5 = c1852h3;
                j12 = j11;
                z11 = true;
                c25613qMo31819i.mo31810P(-1013535401);
                c25613qMo31819i.m31917Y(z10);
            }
            c25613qMo31819i.m31917Y(z11);
        } else {
            c1852h4 = c1852h2;
            j12 = j11;
            c25665x2 = c25665x;
            c1852h5 = c1852h3;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C1852h c1852h6 = c1852h5;
            final C25665X c25665x3 = c25665x2;
            final long j13 = j12;
            final C1852h c1852h7 = c1852h4;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c1852h7, c1852h6, c25665x3, j10, j13, i10) { // from class: w0.a5

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C1852h f80694b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C1852h f80695c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C25665X f80696d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ long f80697e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ long f80698f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C1852h c1852h8 = this.f80693a;
                    long j14 = this.f80697e;
                    long j15 = this.f80698f;
                    C24115i5.m30376a(c1852h8, this.f80694b, this.f80695c, this.f80696d, j14, j15, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30377b(final InterfaceC4280i interfaceC4280i, final C1852h c1852h, final C1852h c1852h2, final InterfaceC6991f0 interfaceC6991f0, final long j10, final long j11, final long j12, final long j13, final C1852h c1852h3, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C1852h c1852h4;
        int i12;
        long j14;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1218779924);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            c1852h4 = c1852h;
            i11 |= c25613qMo31819i.mo31797C(c1852h4) ? 32 : 16;
        } else {
            c1852h4 = c1852h;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31813c(false) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC6991f0) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j11) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j12) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            int i13 = i11;
            j14 = j13;
            i12 = i13 | (c25613qMo31819i.mo31816f(j14) ? 67108864 : 33554432);
        } else {
            i12 = i11;
            j14 = j13;
        }
        if ((805306368 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h3) ? 536870912 : 268435456;
        }
        int i14 = i12;
        if (c25613qMo31819i.mo31829s(i14 & 1, (306783379 & i14) != 306783378)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            int i15 = i14 >> 9;
            C24147m5.m30401a(interfaceC4280i, interfaceC6991f0, j10, j11, 0.0f, C25236O.f86181d, null, C1853i.m3073c(-1343524879, true, new C24083e5(c1852h4, c1852h3, c1852h2, j12, j14), c25613qMo31819i), c25613qMo31819i, (i14 & 14) | 12779520 | (i15 & 112) | (i15 & 896) | (i15 & 7168), 80);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Z4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h5 = c1852h3;
                    C24115i5.m30377b(interfaceC4280i, c1852h, c1852h2, interfaceC6991f0, j10, j11, j12, j13, c1852h5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30378c(final InterfaceC23960N4 interfaceC23960N4, InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0, long j10, long j11, long j12, long j13, long j14, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        final InterfaceC4280i interfaceC4280i2;
        final InterfaceC6991f0 interfaceC6991f1;
        final long j15;
        final long j16;
        final long j17;
        final long j18;
        final long j19;
        long j20;
        long j21;
        long jM30426e;
        long jM30426e2;
        InterfaceC6991f0 interfaceC6991f2;
        int i12;
        long j22;
        C1852h c1852h;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(274621471);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC23960N4) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | C13449BR.textColorOverride;
        if ((i10 & 3072) == 0) {
            i13 = i11 | 1456;
        }
        if ((i10 & 24576) == 0) {
            i13 |= C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i13 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i13 |= 524288;
        }
        if ((12582912 & i10) == 0) {
            i13 |= 4194304;
        }
        if ((100663296 & i10) == 0) {
            i13 |= 33554432;
        }
        if (c25613qMo31819i.mo31829s(i13 & 1, (38347923 & i13) != 38347922)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                interfaceC4280i2 = InterfaceC4280i.a.f14547a;
                InterfaceC6991f0 interfaceC6991f0M30368b = C24074d4.m30368b(C25236O.f86182e, c25613qMo31819i);
                long jM30426e3 = C24173q0.m30426e(C25236O.f86180c, c25613qMo31819i);
                long jM30426e4 = C24173q0.m30426e(C25236O.f86184g, c25613qMo31819i);
                EnumC25257m enumC25257m = C25236O.f86178a;
                long jM30426e5 = C24173q0.m30426e(enumC25257m, c25613qMo31819i);
                j20 = jM30426e3;
                j21 = jM30426e4;
                jM30426e = C24173q0.m30426e(enumC25257m, c25613qMo31819i);
                jM30426e2 = C24173q0.m30426e(C25236O.f86183f, c25613qMo31819i);
                interfaceC6991f2 = interfaceC6991f0M30368b;
                i12 = i13 & (-268434433);
                j22 = jM30426e5;
            } else {
                c25613qMo31819i.mo31803I();
                int i14 = i13 & (-268434433);
                interfaceC6991f2 = interfaceC6991f0;
                j20 = j10;
                j21 = j11;
                j22 = j12;
                jM30426e = j13;
                jM30426e2 = j14;
                i12 = i14;
                interfaceC4280i2 = interfaceC4280i;
            }
            c25613qMo31819i.m31918Z();
            String strMo30352a = interfaceC23960N4.mo30309a().mo30352a();
            C1852h c1852hM3073c = null;
            if (strMo30352a != null) {
                c25613qMo31819i.mo31810P(-663815981);
                C1852h c1852hM3073c2 = C1853i.m3073c(-1378313599, true, new C24107h5(j22, interfaceC23960N4, strMo30352a), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
                c1852h = c1852hM3073c2;
            } else {
                c25613qMo31819i.mo31810P(-663517017);
                c25613qMo31819i.m31917Y(false);
                c1852h = null;
            }
            if (interfaceC23960N4.mo30309a().mo30353b()) {
                c25613qMo31819i.mo31810P(-663364652);
                c1852hM3073c = C1853i.m3073c(-1812633777, true, new C24011V0(interfaceC23960N4, 1), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-662974393);
                c25613qMo31819i.m31917Y(false);
            }
            c25613q = c25613qMo31819i;
            m30377b(C5550O0.m8148f(interfaceC4280i2, 12), c1852h, c1852hM3073c, interfaceC6991f2, j20, j21, jM30426e, jM30426e2, C1853i.m3073c(-1266389126, true, new C24091f5(interfaceC23960N4), c25613qMo31819i), c25613q, ((i12 << 3) & 7168) | C16311C.ENCODING_PCM_32BIT);
            j17 = j22;
            interfaceC6991f1 = interfaceC6991f2;
            j15 = j20;
            j16 = j21;
            j18 = jM30426e;
            j19 = jM30426e2;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            interfaceC6991f1 = interfaceC6991f0;
            j15 = j10;
            j16 = j11;
            j17 = j12;
            j18 = j13;
            j19 = j14;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.Y4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j23 = j18;
                    long j24 = j19;
                    C24115i5.m30378c(interfaceC23960N4, interfaceC4280i2, interfaceC6991f1, j15, j16, j17, j23, j24, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
