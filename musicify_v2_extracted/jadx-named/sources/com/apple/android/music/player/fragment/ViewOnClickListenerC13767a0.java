package com.apple.android.music.player.fragment;

import android.view.View;
import kotlin.Unit;
import p712ja.C19441i0;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC13767a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47999a;

    public ViewOnClickListenerC13767a0(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47999a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Boolean bool;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47999a;
        String str = PlayerLyricsViewFragment.f47798o1;
        playerLyricsViewFragment.m17363C2(false);
        synchronized (C19441i0.f62417a) {
            bool = Boolean.TRUE;
            C19441i0.f62431o = bool;
            Unit unit = Unit.f64582a;
        }
        C19441i0.m25796h().m25683h(C19441i0.f62420d, bool);
    }
}
