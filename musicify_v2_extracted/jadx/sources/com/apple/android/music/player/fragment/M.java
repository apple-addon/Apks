package com.apple.android.music.player.fragment;

import android.os.Handler;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46467a;

    public M(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46467a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46467a;
        if (playerLyricsViewFragment.f46533E0.f30587a != playerLyricsViewFragment.f46532D0) {
            int action = motionEvent.getAction();
            if (action == 0) {
                Handler handler = playerLyricsViewFragment.f46813V;
                handler.sendMessage(handler.obtainMessage(R.id.message_initialize_possible_lyrics_share));
                return false;
            }
            if (action == 1 || action == 3) {
                if (!playerLyricsViewFragment.f46565k1) {
                    playerLyricsViewFragment.s2();
                }
                playerLyricsViewFragment.f46565k1 = false;
                return false;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void e(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
    }
}
