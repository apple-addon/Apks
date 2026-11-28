package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.sheets.C16082g;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p118F9.C1356b;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2044B0;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5559T0;
import p379S1.C5684H;
import p438V0.InterfaceC6991f0;
import p581cb.C10172C0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24133l {

    /* JADX INFO: renamed from: a */
    public static final float f81137a = C13449BR.margin;

    /* JADX INFO: renamed from: b */
    public static final float f81138b = 560;

    /* JADX INFO: renamed from: c */
    public static final float f81139c = 8;

    /* JADX INFO: renamed from: d */
    public static final float f81140d = 12;

    /* JADX INFO: renamed from: e */
    public static final C5559T0 f81141e;

    /* JADX INFO: renamed from: f */
    public static final C5559T0 f81142f;

    /* JADX INFO: renamed from: g */
    public static final C5559T0 f81143g;

    /* JADX INFO: renamed from: h */
    public static final C25551T f81144h;

    static {
        float f10 = 24;
        f81141e = new C5559T0(f10, f10, f10, f10);
        float f11 = 16;
        C5550O0.m8144b(0.0f, 0.0f, 0.0f, f11, 7);
        f81142f = C5550O0.m8144b(0.0f, 0.0f, 0.0f, f11, 7);
        f81143g = C5550O0.m8144b(0.0f, 0.0f, 0.0f, f10, 7);
        f81144h = new C25551T(new C0324k0(6));
    }

    /* JADX INFO: renamed from: a */
    public static final void m30389a(final C1852h c1852h, InterfaceC4280i.a aVar, final InterfaceC21237p interfaceC21237p, final C1852h c1852h2, final InterfaceC6991f0 interfaceC6991f0, final long j10, final float f10, final long j11, final long j12, final long j13, final long j14, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC4280i.a aVar2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1378716401);
        int i11 = i10 | 48 | (c25613qMo31819i.mo31797C(null) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21237p) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(interfaceC6991f0) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31816f(j10) ? 1048576 : 524288) | (c25613qMo31819i.mo31814d(f10) ? 8388608 : 4194304) | (c25613qMo31819i.mo31816f(j11) ? 67108864 : 33554432) | (c25613qMo31819i.mo31816f(j12) ? 536870912 : 268435456);
        if (c25613qMo31819i.mo31829s(i11 & 1, ((i11 & 306783379) == 306783378 && (((c25613qMo31819i.mo31816f(j13) ? (char) 4 : (char) 2) | (c25613qMo31819i.mo31816f(j14) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            int i12 = i11 >> 12;
            C24147m5.m30401a(aVar3, interfaceC6991f0, j10, 0L, f10, 0.0f, null, C1853i.m3073c(-652798794, true, new C24085f(interfaceC21237p, c1852h2, j12, j13, j14, j11, c1852h), c25613qMo31819i), c25613qMo31819i, (i12 & 896) | (i12 & 112) | 12582918 | ((i11 >> 9) & 57344), 104);
            aVar2 = aVar3;
        } else {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(aVar2, interfaceC21237p, c1852h2, interfaceC6991f0, j10, f10, j11, j12, j13, j14, i10) { // from class: w0.c

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i.a f80763b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21237p f80764c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C1852h f80765d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC6991f0 f80766e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ long f80767f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ float f80768g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ long f80769h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ long f80770j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ long f80771k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ long f80772l;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(7);
                    C1852h c1852h3 = this.f80762a;
                    long j15 = this.f80771k;
                    long j16 = this.f80772l;
                    C24133l.m30389a(c1852h3, this.f80763b, this.f80764c, this.f80765d, this.f80766e, this.f80767f, this.f80768g, this.f80769h, this.f80770j, j15, j16, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30390b(C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-917637668);
        if (c25613qMo31819i.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C24101h();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C2044B0.m3393g(6, c1852h, c25613qMo31819i, true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10172C0(c1852h, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m30391c(final InterfaceC21222a interfaceC21222a, final C1852h c1852h, final InterfaceC4280i interfaceC4280i, final InterfaceC21237p interfaceC21237p, final InterfaceC21237p interfaceC21237p2, final C1852h c1852h2, final InterfaceC6991f0 interfaceC6991f0, final long j10, final long j11, final long j12, final long j13, final float f10, final C5684H c5684h, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C1852h c1852h3;
        InterfaceC21237p interfaceC21237p3;
        int i13;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-867616355);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            c1852h3 = c1852h;
            i12 |= c25613qMo31819i.mo31797C(c1852h3) ? 32 : 16;
        } else {
            c1852h3 = c1852h;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            interfaceC21237p3 = interfaceC21237p;
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            interfaceC21237p3 = interfaceC21237p;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(null) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h2) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC6991f0) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c25613qMo31819i.mo31816f(j10) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c25613qMo31819i.mo31816f(j11) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c25613qMo31819i.mo31816f(j12) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31816f(j13) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c5684h) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i14 = i13;
        if (c25613qMo31819i.mo31829s(i12 & 1, ((i12 & 306783379) == 306783378 && (i14 & 1171) == 1170) ? false : true)) {
            m30392d(interfaceC21222a, interfaceC4280i, c5684h, C1853i.m3073c(527420759, true, new C24125k(interfaceC21237p2, c1852h2, interfaceC6991f0, j10, f10, j11, j12, j13, interfaceC21237p3, c1852h3), c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 3072 | ((i12 >> 3) & 112) | ((i14 >> 3) & 896), 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C1852h c1852h4 = c1852h;
                    float f11 = f10;
                    C5684H c5684h2 = c5684h;
                    C24133l.m30391c(interfaceC21222a, c1852h4, interfaceC4280i, interfaceC21237p, interfaceC21237p2, c1852h2, interfaceC6991f0, j10, j11, j12, j13, f11, c5684h2, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m30392d(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, C5684H c5684h, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(24925658);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= C13449BR.showDescription;
        } else if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c5684h) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & 1171) != 1170)) {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            if (i14 != 0) {
                c5684h = new C5684H(7, false, false);
            }
            ((InterfaceC24214w) c25613qMo31819i.mo31835y(f81144h)).mo30432a(new C24221x(interfaceC21222a, interfaceC4280i, c5684h, c1852h), c25613qMo31819i, 0);
        } else {
            c25613qMo31819i.mo31803I();
        }
        InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
        C5684H c5684h2 = c5684h;
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C16082g(interfaceC21222a, interfaceC4280i2, c5684h2, c1852h, i10, i11);
        }
    }
}
