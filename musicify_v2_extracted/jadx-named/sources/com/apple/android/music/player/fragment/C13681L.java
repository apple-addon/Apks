package com.apple.android.music.player.fragment;

import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.ttml.javanative.model.SongInfo;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13681L extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47736a;

    public C13681L(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47736a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: a */
    public final void mo13322a(RecyclerView recyclerView, int i10) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47736a;
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 != 1) {
                return;
            }
            recyclerView.setVerticalScrollBarEnabled(true);
            playerLyricsViewFragment.f47841n0.mo17175Q(false);
            playerLyricsViewFragment.f47819T0 = false;
            return;
        }
        SongInfo.SongInfoPtr songInfoPtr = playerLyricsViewFragment.f47831f1;
        if (!((songInfoPtr == null || songInfoPtr.get() == null) ? true : C13658f1.m17319l(playerLyricsViewFragment.f48089b, playerLyricsViewFragment.f47831f1.get(), playerLyricsViewFragment.f48018Z)) && !PlayerLyricsViewFragment.m17355e2(playerLyricsViewFragment, playerLyricsViewFragment.f47806G0) && !PlayerLyricsViewFragment.m17355e2(playerLyricsViewFragment, playerLyricsViewFragment.f47807H0) && !playerLyricsViewFragment.m17370i2()) {
            z10 = true;
        }
        playerLyricsViewFragment.m17361A2(z10);
    }
}
