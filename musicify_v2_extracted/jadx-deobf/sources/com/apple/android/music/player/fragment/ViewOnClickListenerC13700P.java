package com.apple.android.music.player.fragment;

import android.content.Context;
import android.view.View;
import com.apple.android.music.player.C13655e1;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC13700P implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47797a;

    public ViewOnClickListenerC13700P(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47797a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C13655e1 c13655e1 = this.f47797a.f48088a;
        Context context = view.getContext();
        c13655e1.getClass();
        C13655e1.m17293L0(context);
    }
}
