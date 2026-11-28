package com.apple.android.music.player.fragment;

import android.widget.SeekBar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46717a;

    public Q(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46717a = playerLyricsViewFragment;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.f46717a.O1();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46717a;
        playerLyricsViewFragment.f46570n0.O();
        playerLyricsViewFragment.f46548T0 = true;
        playerLyricsViewFragment.a2();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
    }
}
