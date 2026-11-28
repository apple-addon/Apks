package p920w0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p118F9.C1356b;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2046C0;
import p170I.C2072P0;
import p170I.C2079T0;
import p170I.C2096b0;
import p170I.C2118i1;
import p170I.InterfaceC2049E;
import p212K.C2965M;
import p212K.C2980U;
import p212K.C3039p1;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p438V0.C6966L;
import p438V0.C7003l0;
import p438V0.InterfaceC6967M;
import p438V0.InterfaceC6991f0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21392H0;
import p963y0.EnumC25222A;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w0.j2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24120j2 {

    /* JADX INFO: renamed from: a */
    public static final float f81081a;

    /* JADX INFO: renamed from: b */
    public static final float f81082b;

    /* JADX INFO: renamed from: c */
    public static final float f81083c = 12;

    /* JADX INFO: renamed from: d */
    public static final float f81084d = 8;

    /* JADX INFO: renamed from: e */
    public static final float f81085e = 112;

    /* JADX INFO: renamed from: f */
    public static final float f81086f = C13449BR.margin;

    static {
        float f10 = 48;
        f81081a = f10;
        f81082b = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30382a(final InterfaceC4280i interfaceC4280i, final C2096b0 c2096b0, final InterfaceC25623t0 interfaceC25623t0, final C3039p1 c3039p1, final InterfaceC6991f0 interfaceC6991f0, final long j10, final float f10, final float f11, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        Object obj;
        C2965M c2965m;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(848986741);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31809O(c2096b0) ? 32 : 16) | (c25613qMo31819i.mo31809O(c3039p1) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(interfaceC6991f0) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31816f(j10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31814d(f10) ? 1048576 : 524288) | (c25613qMo31819i.mo31814d(f11) ? 8388608 : 4194304) | (c25613qMo31819i.mo31809O(null) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(c1852h) ? 536870912 : 268435456);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 306783379) != 306783378)) {
            C2046C0 c2046c0M3421d = C2072P0.m3421d(c2096b0, "DropDownMenu", c25613qMo31819i, (((i11 >> 3) & 14) | 48) & 126);
            InterfaceC2049E interfaceC2049EM30346b = C24006U2.m30346b(EnumC25222A.FastSpatial, c25613qMo31819i);
            InterfaceC2049E interfaceC2049EM30346b2 = C24006U2.m30346b(EnumC25222A.FastEffects, c25613qMo31819i);
            C2079T0 c2079t0 = C2118i1.f6833a;
            C2096b0 c2096b1 = c2046c0M3421d.f6622a;
            boolean zBooleanValue = ((Boolean) c2096b1.f6777b.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(143964305);
            float f12 = zBooleanValue ? 1.0f : 0.8f;
            c25613qMo31819i.m31917Y(false);
            Float fValueOf = Float.valueOf(f12);
            C25512C0 c25512c0 = c2046c0M3421d.f6625d;
            boolean zBooleanValue2 = ((Boolean) c25512c0.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(143964305);
            float f13 = zBooleanValue2 ? 1.0f : 0.8f;
            c25613qMo31819i.m31917Y(false);
            Float fValueOf2 = Float.valueOf(f13);
            c2046c0M3421d.m3398e();
            c25613qMo31819i.mo31810P(-745957716);
            c25613qMo31819i.m31917Y(false);
            final C2046C0.d dVarM3420c = C2072P0.m3420c(c2046c0M3421d, fValueOf, fValueOf2, interfaceC2049EM30346b, c2079t0, c25613qMo31819i, 0);
            boolean zBooleanValue3 = ((Boolean) c2096b1.f6777b.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(892761509);
            float f14 = zBooleanValue3 ? 1.0f : 0.0f;
            c25613qMo31819i.m31917Y(false);
            Float fValueOf3 = Float.valueOf(f14);
            boolean zBooleanValue4 = ((Boolean) c25512c0.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(892761509);
            float f15 = zBooleanValue4 ? 1.0f : 0.0f;
            c25613qMo31819i.m31917Y(false);
            Float fValueOf4 = Float.valueOf(f15);
            c2046c0M3421d.m3398e();
            c25613qMo31819i.mo31810P(2839488);
            c25613qMo31819i.m31917Y(false);
            final C2046C0.d dVarM3420c2 = C2072P0.m3420c(c2046c0M3421d, fValueOf3, fValueOf4, interfaceC2049EM30346b2, c2079t0, c25613qMo31819i, 0);
            final boolean zBooleanValue5 = ((Boolean) c25613qMo31819i.mo31835y(C21392H0.f69487a)).booleanValue();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            boolean zMo31813c = c25613qMo31819i.mo31813c(zBooleanValue5) | c25613qMo31819i.mo31809O(dVarM3420c) | ((i11 & 112) == 32) | c25613qMo31819i.mo31809O(dVarM3420c2);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31813c || objMo31795A == InterfaceC25604n.a.f87992a) {
                c2965m = null;
                obj = new InterfaceC21233l() { // from class: w0.d2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj2) {
                        float fFloatValue;
                        InterfaceC6967M interfaceC6967M = (InterfaceC6967M) obj2;
                        C2096b0 c2096b2 = c2096b0;
                        boolean z10 = zBooleanValue5;
                        C25512C0 c25512c1 = c2096b2.f6778c;
                        C2046C0.d dVar = dVarM3420c;
                        float fFloatValue2 = 0.8f;
                        float fFloatValue3 = 1.0f;
                        if (z10) {
                            fFloatValue = ((Boolean) c25512c1.getValue()).booleanValue() ? 1.0f : 0.8f;
                        } else {
                            fFloatValue = ((Number) dVar.f6649h.getValue()).floatValue();
                        }
                        interfaceC6967M.mo9355r0(fFloatValue);
                        if (!z10) {
                            fFloatValue2 = ((Number) dVar.f6649h.getValue()).floatValue();
                        } else if (((Boolean) c25512c1.getValue()).booleanValue()) {
                            fFloatValue2 = 1.0f;
                        }
                        interfaceC6967M.mo9351f1(fFloatValue2);
                        if (!z10) {
                            fFloatValue3 = ((Number) dVarM3420c2.f6649h.getValue()).floatValue();
                        } else if (!((Boolean) c25512c1.getValue()).booleanValue()) {
                            fFloatValue3 = 0.0f;
                        }
                        interfaceC6967M.mo9354r(fFloatValue3);
                        interfaceC6967M.mo9357y0(((C7003l0) interfaceC25623t0.getValue()).f23591a);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(obj);
            } else {
                obj = objMo31795A;
                c2965m = null;
            }
            int i12 = i11 >> 9;
            int i13 = i11 >> 6;
            C24147m5.m30401a(C6966L.m9336a(aVar, (InterfaceC21233l) obj), interfaceC6991f0, j10, 0L, f10, f11, c2965m, C1853i.m3073c(-1463404422, true, new C24088f2(interfaceC4280i, c3039p1, c1852h), c25613qMo31819i), c25613qMo31819i, (i12 & 896) | (i12 & 112) | 12582912 | (57344 & i13) | (458752 & i13) | (i13 & 3670016), 8);
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c2096b0, interfaceC25623t0, c3039p1, interfaceC6991f0, j10, f10, f11, c1852h, i10) { // from class: w0.e2

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C2096b0 f80888b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC25623t0 f80889c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C3039p1 f80890d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC6991f0 f80891e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ long f80892f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ float f80893g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ float f80894h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C1852h f80895j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(385);
                    C2096b0 c2096b2 = this.f80888b;
                    C1852h c1852h2 = this.f80895j;
                    C24120j2.m30382a(this.f80887a, c2096b2, this.f80889c, this.f80890d, this.f80891e, this.f80892f, this.f80893g, this.f80894h, c1852h2, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30383b(final C1852h c1852h, final InterfaceC21222a interfaceC21222a, final InterfaceC4280i.a aVar, final C1852h c1852h2, final boolean z10, final C24056b2 c24056b2, final C5559T0 c5559t0, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1325192924);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(aVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31797C(null) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c24056b2) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5559t0) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(null) ? 67108864 : 33554432;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (38347923 & i11) != 38347922)) {
            InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(C5589f1.m8207r(C5589f1.m8194e(C2980U.m4800b(aVar, null, C23882C3.m30275a(0.0f, 6, 0L, true), z10, null, interfaceC21222a, 24), 1.0f), f81085e, f81082b, f81086f, 8), c5559t0);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8147e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23995S5.m30324a(((C24156n6) c25613qMo31819i.mo31835y(C24164o6.f81381a)).f81265m, C1853i.m3073c(865999929, true, new C24112i2(c1852h2, c24056b2, z10, c1852h), c25613qMo31819i), c25613qMo31819i, 48);
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w0.c2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h3 = c1852h;
                    C24056b2 c24056b3 = c24056b2;
                    C5559T0 c5559t1 = c5559t0;
                    C24120j2.m30383b(c1852h3, interfaceC21222a, aVar, c1852h2, z10, c24056b3, c5559t1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
