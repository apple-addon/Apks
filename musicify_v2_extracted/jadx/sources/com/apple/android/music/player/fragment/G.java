package com.apple.android.music.player.fragment;

import J4.C1483x;
import com.apple.android.music.player.f1;
import com.apple.android.music.ttml.javanative.model.SongInfo;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G extends androidx.databinding.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46448a;

    public G(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46448a = playerLyricsViewFragment;
    }

    @Override // androidx.databinding.h.a
    public final void a(int i10, androidx.databinding.h hVar) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46448a;
        C1483x mediaBrowser = playerLyricsViewFragment.getMediaBrowser();
        long currentPosition = mediaBrowser != null ? mediaBrowser.getCurrentPosition() : 0L;
        if (playerLyricsViewFragment.f46534F0.f30586a) {
            if (playerLyricsViewFragment.f46560f1 != null) {
                playerLyricsViewFragment.f46554Z0.b().b(playerLyricsViewFragment.f46560f1, currentPosition);
                String str = PlayerLyricsViewFragment.f46527o1;
                (playerLyricsViewFragment.f46560f1.get() != null ? Long.valueOf(playerLyricsViewFragment.f46560f1.get().getAdamId()) : "null").toString();
                return;
            }
            return;
        }
        SongInfo.SongInfoPtr songInfoPtr = playerLyricsViewFragment.f46560f1;
        if (songInfoPtr != null) {
            playerLyricsViewFragment.f46554Z0.b().a(currentPosition, songInfoPtr.get() == null || f1.l(playerLyricsViewFragment.f46817b, playerLyricsViewFragment.f46560f1.get(), playerLyricsViewFragment.f46746Z));
            String str2 = PlayerLyricsViewFragment.f46527o1;
            (playerLyricsViewFragment.f46560f1.get() != null ? Long.valueOf(playerLyricsViewFragment.f46560f1.get().getAdamId()) : "null").toString();
        }
    }
}
