package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements android.widget.SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46717a;

    public Q(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46717a = r1
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(android.widget.SeekBar r1, int r2, boolean r3) {
            r0 = this;
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(android.widget.SeekBar r1) {
            r0 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46717a
            r0.O1()
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(android.widget.SeekBar r1) {
            r0 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46717a
            com.apple.android.music.player.i1 r1 = r0.f46570n0
            r1.O()
            r1 = 1
            r0.f46548T0 = r1
            r0.a2()
            return
    }
}
