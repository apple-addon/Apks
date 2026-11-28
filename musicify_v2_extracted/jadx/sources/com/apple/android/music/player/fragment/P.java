package com.apple.android.music.player.fragment;

import android.content.Context;
import android.view.View;
import com.apple.android.music.player.e1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46526a;

    public P(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46526a = playerLyricsViewFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        e1 e1Var = this.f46526a.f46816a;
        Context context = view.getContext();
        e1Var.getClass();
        e1.L0(context);
    }
}
