package p558b0;

import bb.C9907a;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p648g0.C18615u;
import p662h0.C18852i;
import p662h0.C18856m;
import p756m0.C20448q;
import p803oi.InterfaceC21237p;
import p807p0.C21337h0;
import p807p0.C21339i0;
import p807p0.C21341j0;
import p807p0.C21353p0;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9655Z {
    /* JADX INFO: renamed from: a */
    public static final void m14009a(final C20448q c20448q, final boolean z10, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC4280i interfaceC4280iM25091a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1442752422);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c20448q) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            c25613qMo31819i.mo31810P(-1299459355);
            if (z10) {
                c25613qMo31819i.mo31810P(-1299415211);
                boolean zMo31797C = c25613qMo31819i.mo31797C(c20448q);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C9652Y(c20448q, null);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC4280iM25091a = C18852i.m25091a((InterfaceC21237p) objMo31795A);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1298836224);
                c25613qMo31819i.m31917Y(false);
                interfaceC4280iM25091a = InterfaceC4280i.a.f14547a;
            }
            C18615u.m24741b(interfaceC4280iM25091a, c1852h, c25613qMo31819i, (i11 >> 3) & 112);
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.W
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C9655Z.m14009a(c20448q, z10, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14010b(C21353p0 c21353p0, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1533506138);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c21353p0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            c25613qMo31819i.mo31810P(-885604480);
            C18615u.m24741b(!c21353p0.m28118k() ? InterfaceC4280i.a.f14547a : C18856m.m25094a(C18852i.m25091a(new C21337h0(c21353p0, null)), c21353p0.f69364z, new C21339i0(c21353p0, null), new C21341j0(c21353p0, null), new C9907a(c21353p0, 5)), c1852h, c25613qMo31819i, i11 & 112);
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C9649X(c21353p0, c1852h, i10);
        }
    }
}
