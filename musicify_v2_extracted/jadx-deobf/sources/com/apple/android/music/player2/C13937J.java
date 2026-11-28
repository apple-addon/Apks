package com.apple.android.music.player2;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13937J {
    /* JADX INFO: renamed from: a */
    public static final void m17545a(final int i10, final long j10, final InterfaceC4280i interfaceC4280i, final InterfaceC21222a onClick, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1899958046);
        int i11 = (c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(onClick) ? 32 : 16) | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            float f10 = C13935H.f48542a;
            C13934G.m17541a(interfaceC4280i, R.drawable.ic_video_player_exit, C13935H.m17544a(C13979n.f48728a, 0.0f, j10, 0L, c25613qMo31819i, 58), onClick, false, C4303q.m6520s(c25613qMo31819i, R.string.ax_video_player_exit), c25613qMo31819i, ((i11 >> 6) & 14) | 48 | ((i11 << 6) & 7168), 16);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, j10, interfaceC4280i, onClick) { // from class: com.apple.android.music.player2.I

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ long f48549a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f48550b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i f48551c;

                {
                    this.f48549a = j10;
                    this.f48550b = onClick;
                    this.f48551c = interfaceC4280i;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f48550b;
                    InterfaceC4280i interfaceC4280i2 = this.f48551c;
                    C13937J.m17545a(iM16738m, this.f48549a, interfaceC4280i2, interfaceC21222a, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
