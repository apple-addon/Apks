package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p438V0.C7017y;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p822q0.C21817o;
import p822q0.C21819p;
import p822q0.C21833w;
import p822q0.C21835x;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6004a0 {
    /* JADX INFO: renamed from: a */
    public static final void m8387a(final InterfaceC4280i interfaceC4280i, final String title, final boolean z10, final boolean z11, final boolean z12, final String str, final C1852h c1852h, final C1852h c1852h2, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z13;
        C1852h c1852h3;
        InterfaceC21233l interfaceC21233l2;
        float f10;
        C19981l.m26525g(title, "title");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(546391400);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(title) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            z13 = z11;
            i11 |= c25613qMo31819i.mo31813c(z13) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            z13 = z11;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z12) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            c1852h3 = c1852h2;
            i11 |= c25613qMo31819i.mo31797C(c1852h3) ? 8388608 : 4194304;
        } else {
            c1852h3 = c1852h2;
        }
        if ((100663296 & i10) == 0) {
            interfaceC21233l2 = interfaceC21233l;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 67108864 : 33554432;
        } else {
            interfaceC21233l2 = interfaceC21233l;
        }
        if ((i11 & 38347923) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25551T c25551t = C21833w.f71025a;
            if (z12) {
                c25613qMo31819i.mo31810P(-1434630012);
                long j10 = ((C7017y) c25613qMo31819i.mo31835y(C21835x.f71034a)).f23614a;
                f10 = (!((C21817o) c25613qMo31819i.mo31835y(C21819p.f70954a)).m28497d() ? ((double) C1255m.m2179D(j10)) < 0.5d : ((double) C1255m.m2179D(j10)) > 0.5d) ? 0.87f : 1.0f;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1434629272);
                long j11 = ((C7017y) c25613qMo31819i.mo31835y(C21835x.f71034a)).f23614a;
                if (((C21817o) c25613qMo31819i.mo31835y(C21819p.f70954a)).m28497d()) {
                    C1255m.m2179D(j11);
                } else {
                    C1255m.m2179D(j11);
                }
                c25613qMo31819i.m31917Y(false);
                f10 = 0.38f;
            }
            C25520F.m31681a(c25551t.mo31680b(Float.valueOf(f10)), C1853i.m3073c(-1483315032, true, new C5996Z(z10, z13, z12, interfaceC4280i, interfaceC21233l2, c1852h, c1852h3, title, str), c25613qMo31819i), c25613qMo31819i, 56);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.W
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h4 = c1852h2;
                    InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                    C6004a0.m8387a(interfaceC4280i, title, z10, z11, z12, str, c1852h, c1852h4, interfaceC21233l3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
