package com.apple.android.music.player.fragment;

import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import p282N8.C3933e;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13760U implements VocalAttenuationControl.InterfaceC12108c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47992a;

    public C13760U(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47992a = playerLyricsViewFragment;
    }

    /* JADX INFO: renamed from: a */
    public final void m17428a(VocalAttenuationControl.EnumC12109d enumC12109d) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47992a;
        C3933e c3933eMo17347q1 = playerLyricsViewFragment.mo17347q1();
        int i10 = PlayerLyricsViewFragment.C13723q.f47889a[enumC12109d.ordinal()];
        if (i10 == 1) {
            PlayerLyricsViewFragment.m17358h2(playerLyricsViewFragment, VocalAttenuationControl.EnumC12109d.f43717ON);
            playerLyricsViewFragment.f47837l0.f73224p0.f72853Y.performClick();
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.TOGGLE;
            boolean z10 = playerLyricsViewFragment.f48089b.f47573Z;
            C13332c.m16936g(c3933eMo17347q1, clickTargetType, clickActionType, "enableVocalAttenuation", null, null, null, null, "vocalAttenuation", C3933e.m6041a("NowPlaying", c3933eMo17347q1.f13427d));
            return;
        }
        if (i10 != 2) {
            return;
        }
        PlayerLyricsViewFragment.m17358h2(playerLyricsViewFragment, VocalAttenuationControl.EnumC12109d.OFF);
        ClickEvent.ClickTargetType clickTargetType2 = ClickEvent.ClickTargetType.button;
        ClickEvent.ClickActionType clickActionType2 = ClickEvent.ClickActionType.TOGGLE;
        boolean z11 = playerLyricsViewFragment.f48089b.f47573Z;
        C13332c.m16936g(c3933eMo17347q1, clickTargetType2, clickActionType2, "disableVocalAttenuation", null, null, null, null, "vocalAttenuation", C3933e.m6041a("NowPlaying", c3933eMo17347q1.f13427d));
    }

    /* JADX INFO: renamed from: b */
    public final void m17429b(VocalAttenuationControl.EnumC12109d enumC12109d) {
        if (enumC12109d == VocalAttenuationControl.EnumC12109d.DRAGGING) {
            PlayerLyricsViewFragment playerLyricsViewFragment = this.f47992a;
            C3933e c3933eMo17347q1 = playerLyricsViewFragment.mo17347q1();
            String string = Integer.toString(Math.round(playerLyricsViewFragment.f47837l0.f73226r0.getSliderFraction() * 100.0f));
            String str = PlayerLyricsViewFragment.f47798o1;
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.slider;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.ADJUST;
            boolean z10 = playerLyricsViewFragment.f48089b.f47573Z;
            C13332c.m16936g(c3933eMo17347q1, clickTargetType, clickActionType, string, null, null, null, null, "vocalAttenuation", C3933e.m6041a("NowPlaying", c3933eMo17347q1.f13427d));
        }
    }
}
