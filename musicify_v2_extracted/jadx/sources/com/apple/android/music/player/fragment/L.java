package com.apple.android.music.player.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.f1;
import com.apple.android.music.ttml.javanative.model.SongInfo;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46465a;

    public L(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46465a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(RecyclerView recyclerView, int i10) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46465a;
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 != 1) {
                return;
            }
            recyclerView.setVerticalScrollBarEnabled(true);
            playerLyricsViewFragment.f46570n0.Q(false);
            playerLyricsViewFragment.f46548T0 = false;
            return;
        }
        SongInfo.SongInfoPtr songInfoPtr = playerLyricsViewFragment.f46560f1;
        if (!((songInfoPtr == null || songInfoPtr.get() == null) ? true : f1.l(playerLyricsViewFragment.f46817b, playerLyricsViewFragment.f46560f1.get(), playerLyricsViewFragment.f46746Z)) && !PlayerLyricsViewFragment.e2(playerLyricsViewFragment, playerLyricsViewFragment.f46535G0) && !PlayerLyricsViewFragment.e2(playerLyricsViewFragment, playerLyricsViewFragment.f46536H0) && !playerLyricsViewFragment.i2()) {
            z10 = true;
        }
        playerLyricsViewFragment.A2(z10);
    }
}
