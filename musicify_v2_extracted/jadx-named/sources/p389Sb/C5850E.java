package p389Sb;

import android.view.View;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5517B1;
import p377S.C5550O0;
import p377S.C5604k1;
import p377S.C5640w1;
import p377S.C5648z0;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9927l;
import p757m1.C20542r0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C24132k6;
import p920w0.C24207v;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5850E {
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x0126  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m8323a(final C1852h c1852h, final List buttons, boolean z10, final InterfaceC21222a interfaceC21222a, final InterfaceC21233l getToolbarHeight, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objMo31795A;
        final boolean z14;
        C25550S0 c25550s0M31919a0;
        int i13;
        int i14;
        int i15 = 0;
        C19981l.m26525g(buttons, "buttons");
        C19981l.m26525g(getToolbarHeight, "getToolbarHeight");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-805030472);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(buttons) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z11 = z10;
                i12 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21222a)) {
                    i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31797C(getToolbarHeight)) {
                    i13 = 16384;
                } else {
                    i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i13;
            }
            if ((i12 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                float f10 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36389u;
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(InterfaceC4280i.a.f14547a, f10, 0.0f, f10, 0.0f, 10);
                c25613qMo31819i.mo31810P(-1578316575);
                if ((57344 & i12) == 16384) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z13 || objMo31795A == c26305a) {
                    objMo31795A = new C6164w(getToolbarHeight, i15);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM27077a = C20542r0.m27077a(interfaceC4280iM8152j, (InterfaceC21233l) objMo31795A);
                float f11 = C24132k6.f81136a;
                WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
                C24207v.m30440b(c1852h, interfaceC4280iM27077a, C1853i.m3073c(1613504126, true, new C5829B(interfaceC21222a, z12), c25613qMo31819i), C1853i.m3073c(-1382065241, true, new C5836C(buttons), c25613qMo31819i), 0.0f, new C5648z0(new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b), C5517B1.f18797e | 16), C24132k6.m30388a(C7017y.f23611h, c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 3456, 144);
                z14 = z12;
            } else {
                c25613qMo31819i.mo31803I();
                z14 = z11;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.x
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        InterfaceC21233l interfaceC21233l = getToolbarHeight;
                        C5850E.m8323a(c1852h2, buttons, z14, interfaceC21222a, interfaceC21233l, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        z11 = z10;
        if ((i10 & 3072) == 0) {
            if (c25613qMo31819i.mo31797C(interfaceC21222a)) {
                i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i10 & 24576) == 0) {
            if (c25613qMo31819i.mo31797C(getToolbarHeight)) {
                i13 = 16384;
            } else {
                i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i13;
        }
        if ((i12 & 9363) == 9362) {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            float f12 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36389u;
            InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(InterfaceC4280i.a.f14547a, f12, 0.0f, f12, 0.0f, 10);
            c25613qMo31819i.mo31810P(-1578316575);
            if ((57344 & i12) == 16384) {
                z13 = true;
            } else {
                z13 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A = new C6164w(getToolbarHeight, i15);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C6164w(getToolbarHeight, i15);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27077a2 = C20542r0.m27077a(interfaceC4280iM8152j2, (InterfaceC21233l) objMo31795A);
            float f13 = C24132k6.f81136a;
            WeakHashMap<View, C5640w1> weakHashMap2 = C5640w1.f19107x;
            C24207v.m30440b(c1852h, interfaceC4280iM27077a2, C1853i.m3073c(1613504126, true, new C5829B(interfaceC21222a, z12), c25613qMo31819i), C1853i.m3073c(-1382065241, true, new C5836C(buttons), c25613qMo31819i), 0.0f, new C5648z0(new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b), C5517B1.f18797e | 16), C24132k6.m30388a(C7017y.f23611h, c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 3456, 144);
            z14 = z12;
        } else {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
            float f14 = ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36389u;
            InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(InterfaceC4280i.a.f14547a, f14, 0.0f, f14, 0.0f, 10);
            c25613qMo31819i.mo31810P(-1578316575);
            if ((57344 & i12) == 16384) {
                z13 = true;
            } else {
                z13 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A = new C6164w(getToolbarHeight, i15);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C6164w(getToolbarHeight, i15);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27077a3 = C20542r0.m27077a(interfaceC4280iM8152j3, (InterfaceC21233l) objMo31795A);
            float f15 = C24132k6.f81136a;
            WeakHashMap<View, C5640w1> weakHashMap3 = C5640w1.f19107x;
            C24207v.m30440b(c1852h, interfaceC4280iM27077a3, C1853i.m3073c(1613504126, true, new C5829B(interfaceC21222a, z12), c25613qMo31819i), C1853i.m3073c(-1382065241, true, new C5836C(buttons), c25613qMo31819i), 0.0f, new C5648z0(new C5604k1(C5640w1.a.m8242c(c25613qMo31819i).f19114g, C5640w1.a.m8242c(c25613qMo31819i).f19109b), C5517B1.f18797e | 16), C24132k6.m30388a(C7017y.f23611h, c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 3456, 144);
            z14 = z12;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.x
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    InterfaceC21233l interfaceC21233l = getToolbarHeight;
                    C5850E.m8323a(c1852h2, buttons, z14, interfaceC21222a, interfaceC21233l, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8324b(final boolean z10, long j10, final InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        long j11;
        final long j12;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1695533588);
        int i12 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | 16 | (c25613qMo31819i.mo31797C(onClick) ? 256 : 128);
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            j12 = j10;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i11 = i12 & (-113);
                j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l;
            } else {
                c25613qMo31819i.mo31803I();
                i11 = i12 & (-113);
                j11 = j10;
            }
            c25613qMo31819i.m31918Z();
            C6066i.m8408a(C1853i.m3073c(2146708054, true, new C5843D(j11, z10), c25613qMo31819i), onClick, false, 0L, c25613qMo31819i, ((i11 >> 3) & 112) | 6, 12);
            j12 = j11;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, j12, onClick, i10) { // from class: Sb.y

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f20825a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20826b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f20827c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    long j13 = this.f20826b;
                    InterfaceC21222a interfaceC21222a = this.f20827c;
                    C5850E.m8324b(this.f20825a, j13, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
