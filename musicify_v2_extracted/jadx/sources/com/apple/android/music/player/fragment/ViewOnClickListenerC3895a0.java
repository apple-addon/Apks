package com.apple.android.music.player.fragment;

import android.view.View;
import kotlin.Unit;
import p202ja.C5120i0;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3895a0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46727a;

    public ViewOnClickListenerC3895a0(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46727a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Boolean bool;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46727a;
        String str = PlayerLyricsViewFragment.f46527o1;
        playerLyricsViewFragment.C2(false);
        synchronized (C5120i0.f60834a) {
            bool = Boolean.TRUE;
            C5120i0.f60847o = bool;
            Unit unit = Unit.f62964a;
        }
        C5120i0.h().h(C5120i0.f60837d, bool);
    }
}
