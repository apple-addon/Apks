package com.apple.android.music.player2;

import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p150H.C1793c;
import p151H0.C1853i;
import p195J3.C2505j;
import p212K.C2980U;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p920w0.C23882C3;
import p920w0.C23889D3;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13998w0 {
    /* JADX INFO: renamed from: a */
    public static final void m17560a(final int i10, final long j10, final InterfaceC4280i interfaceC4280i, final InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2062202098);
        if ((((c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | (c25613qMo31819i.mo31797C(onClick) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FullScreenVideoViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            C23889D3 c23889d3M30275a = C23882C3.m30275a(0.0f, 2, j10, false);
            c25613qMo31819i.mo31810P(450753709);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            c25613qMo31819i.m31917Y(false);
            C1793c.m3028b(Boolean.valueOf(fullScreenVideoViewModel.isMuteDisplayed()), C2980U.m4800b(interfaceC4280i, (InterfaceC4709k) objMo31795A, c23889d3M30275a, false, null, onClick, 28), null, InterfaceC4274c.a.f14524e, "volume_mute_switcher", null, C1853i.m3073c(-303937839, true, new C13996v0(j10, fullScreenVideoViewModel), c25613qMo31819i), c25613qMo31819i, 1600512, 36);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, j10, interfaceC4280i, onClick) { // from class: com.apple.android.music.player2.u0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4280i f48758a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f48759b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f48760c;

                {
                    this.f48758a = interfaceC4280i;
                    this.f48759b = j10;
                    this.f48760c = onClick;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    long j11 = this.f48759b;
                    InterfaceC21222a interfaceC21222a = this.f48760c;
                    C13998w0.m17560a(iM16738m, j11, this.f48758a, interfaceC21222a, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
