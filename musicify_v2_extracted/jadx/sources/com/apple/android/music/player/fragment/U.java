package com.apple.android.music.player.fragment;

import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.figarometrics.events.ClickEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U implements VocalAttenuationControl.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46720a;

    public U(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46720a = playerLyricsViewFragment;
    }

    public final void a(VocalAttenuationControl.d dVar) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46720a;
        N8.e eVarQ1 = playerLyricsViewFragment.q1();
        int i10 = PlayerLyricsViewFragment.q.f46618a[dVar.ordinal()];
        if (i10 == 1) {
            PlayerLyricsViewFragment.h2(playerLyricsViewFragment, VocalAttenuationControl.d.ON);
            playerLyricsViewFragment.f46566l0.f71516p0.f71145Y.performClick();
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.TOGGLE;
            boolean z10 = playerLyricsViewFragment.f46817b.f46303Z;
            com.apple.android.music.metrics.c.g(eVarQ1, clickTargetType, clickActionType, "enableVocalAttenuation", null, null, null, null, "vocalAttenuation", N8.e.a("NowPlaying", eVarQ1.f13258d));
            return;
        }
        if (i10 != 2) {
            return;
        }
        PlayerLyricsViewFragment.h2(playerLyricsViewFragment, VocalAttenuationControl.d.OFF);
        ClickEvent.ClickTargetType clickTargetType2 = ClickEvent.ClickTargetType.button;
        ClickEvent.ClickActionType clickActionType2 = ClickEvent.ClickActionType.TOGGLE;
        boolean z11 = playerLyricsViewFragment.f46817b.f46303Z;
        com.apple.android.music.metrics.c.g(eVarQ1, clickTargetType2, clickActionType2, "disableVocalAttenuation", null, null, null, null, "vocalAttenuation", N8.e.a("NowPlaying", eVarQ1.f13258d));
    }

    public final void b(VocalAttenuationControl.d dVar) {
        if (dVar == VocalAttenuationControl.d.DRAGGING) {
            PlayerLyricsViewFragment playerLyricsViewFragment = this.f46720a;
            N8.e eVarQ1 = playerLyricsViewFragment.q1();
            String string = Integer.toString(Math.round(playerLyricsViewFragment.f46566l0.f71518r0.getSliderFraction() * 100.0f));
            String str = PlayerLyricsViewFragment.f46527o1;
            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.slider;
            ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.ADJUST;
            boolean z10 = playerLyricsViewFragment.f46817b.f46303Z;
            com.apple.android.music.metrics.c.g(eVarQ1, clickTargetType, clickActionType, string, null, null, null, null, "vocalAttenuation", N8.e.a("NowPlaying", eVarQ1.f13258d));
        }
    }
}
