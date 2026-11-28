package com.apple.android.music.player2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.C1793c;
import p151H0.C1853i;
import p212K.C2980U;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13909B {
    /* JADX INFO: renamed from: a */
    public static final void m17530a(final InterfaceC4280i interfaceC4280i, final boolean z10, final C13935H.a aVar, final InterfaceC21222a onClick, final boolean z11, InterfaceC25604n interfaceC25604n, final int i10) {
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(841271352);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31809O(aVar) ? 256 : 128) | (c25613qMo31819i.mo31797C(onClick) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C1793c.m3028b(Boolean.valueOf(z10), C2980U.m4800b(interfaceC4280i, null, null, z11, null, onClick, 24), null, InterfaceC4274c.a.f14524e, "play_pause_switcher", null, C1853i.m3073c(-1318572997, true, new C13907A(aVar), c25613qMo31819i), c25613qMo31819i, ((i11 >> 3) & 14) | 1600512, 36);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, aVar, onClick, z11, i10) { // from class: com.apple.android.music.player2.z

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f48786b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C13935H.a f48787c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f48788d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f48789e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C13935H.a aVar2 = this.f48787c;
                    InterfaceC21222a interfaceC21222a = this.f48788d;
                    boolean z12 = this.f48789e;
                    C13909B.m17530a(this.f48785a, this.f48786b, aVar2, interfaceC21222a, z12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
