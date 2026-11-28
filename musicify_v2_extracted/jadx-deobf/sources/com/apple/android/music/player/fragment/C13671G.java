package com.apple.android.music.player.fragment;

import androidx.databinding.InterfaceC8879h;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import p196J4.C2806x;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13671G extends InterfaceC8879h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47719a;

    public C13671G(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47719a = playerLyricsViewFragment;
    }

    @Override // androidx.databinding.InterfaceC8879h.a
    /* JADX INFO: renamed from: a */
    public final void mo11701a(int i10, InterfaceC8879h interfaceC8879h) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47719a;
        C2806x mediaBrowser = playerLyricsViewFragment.getMediaBrowser();
        long currentPosition = mediaBrowser != null ? mediaBrowser.getCurrentPosition() : 0L;
        if (playerLyricsViewFragment.f47805F0.f31040a) {
            if (playerLyricsViewFragment.f47831f1 != null) {
                playerLyricsViewFragment.f47825Z0.m19228b().m19233b(playerLyricsViewFragment.f47831f1, currentPosition);
                String str = PlayerLyricsViewFragment.f47798o1;
                (playerLyricsViewFragment.f47831f1.get() != null ? Long.valueOf(playerLyricsViewFragment.f47831f1.get().getAdamId()) : "null").toString();
                return;
            }
            return;
        }
        SongInfo.SongInfoPtr songInfoPtr = playerLyricsViewFragment.f47831f1;
        if (songInfoPtr != null) {
            playerLyricsViewFragment.f47825Z0.m19228b().m19232a(currentPosition, songInfoPtr.get() == null || C13658f1.m17319l(playerLyricsViewFragment.f48089b, playerLyricsViewFragment.f47831f1.get(), playerLyricsViewFragment.f48018Z));
            String str2 = PlayerLyricsViewFragment.f47798o1;
            (playerLyricsViewFragment.f47831f1.get() != null ? Long.valueOf(playerLyricsViewFragment.f47831f1.get().getAdamId()) : "null").toString();
        }
    }
}
