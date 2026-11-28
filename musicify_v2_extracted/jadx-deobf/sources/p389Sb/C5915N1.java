package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p295O1.C4290d;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5915N1 {
    /* JADX INFO: renamed from: a */
    public static final void m8346a(final float f10, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1120059151);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31814d(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(aVar) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25519E1 c25519e1 = C21471o0.f69651h;
            C25520F.m31681a(c25519e1.mo31680b(new C4290d(((InterfaceC4289c) c25613qMo31819i.mo31835y(c25519e1)).getDensity(), 1.0f)), C1853i.m3073c(1576707023, true, new C5901L1(f10, c1852h), c25613qMo31819i), c25613qMo31819i, 56);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.I1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C5915N1.m8346a(f10, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8347b(final String initials, final float f10, final InterfaceC4280i.a aVar, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C19981l.m26525g(initials, "initials");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1677824784);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(initials) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        int i12 = i11 | C13449BR.showDescription;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            int i13 = i12 >> 3;
            m8346a(f10, C1853i.m3073c(-513853169, true, new C5908M1(initials), c25613qMo31819i), c25613qMo31819i, (i13 & 112) | (i13 & 14) | C13449BR.showDescription);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.H1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f11 = f10;
                    InterfaceC4280i.a aVar2 = aVar;
                    C5915N1.m8347b(initials, f11, aVar2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
