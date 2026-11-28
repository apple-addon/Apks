package com.apple.android.music.player.fragment;

import android.widget.SeekBar;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13757Q implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47989a;

    public C13757Q(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47989a = playerLyricsViewFragment;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.f47989a.m17433O1();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47989a;
        playerLyricsViewFragment.f47841n0.mo17173O();
        playerLyricsViewFragment.f47819T0 = true;
        playerLyricsViewFragment.mo17336a2();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
    }
}
