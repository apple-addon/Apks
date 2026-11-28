package com.apple.android.music.player.fragment;

import android.os.Handler;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13683M implements RecyclerView.InterfaceC9417r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47738a;

    public C13683M(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47738a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: c */
    public final boolean mo13606c(RecyclerView recyclerView, MotionEvent motionEvent) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47738a;
        if (playerLyricsViewFragment.f47804E0.f31041a != playerLyricsViewFragment.f47803D0) {
            int action = motionEvent.getAction();
            if (action == 0) {
                Handler handler = playerLyricsViewFragment.f48085V;
                handler.sendMessage(handler.obtainMessage(R.id.message_initialize_possible_lyrics_share));
                return false;
            }
            if (action == 1 || action == 3) {
                if (!playerLyricsViewFragment.f47836k1) {
                    playerLyricsViewFragment.m17381s2();
                }
                playerLyricsViewFragment.f47836k1 = false;
                return false;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: e */
    public final void mo13607e(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9417r
    /* JADX INFO: renamed from: a */
    public final void mo13605a(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
