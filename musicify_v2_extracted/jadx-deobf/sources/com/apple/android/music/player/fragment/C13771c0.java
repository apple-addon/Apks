package com.apple.android.music.player.fragment;

import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13771c0 implements RecyclerView.AbstractC9410k.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f48012a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C13771c0 c13771c0 = C13771c0.this;
            int iMo10768f = c13771c0.f48012a.f47841n0.mo10768f(0);
            PlayerLyricsViewFragment playerLyricsViewFragment = c13771c0.f48012a;
            if (iMo10768f == 2) {
                playerLyricsViewFragment.f47837l0.f73212d0.m13499u0(0);
                return;
            }
            if (playerLyricsViewFragment.f47832g1 > 1000) {
                playerLyricsViewFragment.f47841n0.mo17174P(new LinkedList(), -1, new Pair[0]);
            }
            playerLyricsViewFragment.f47845q0.mo13417u1(0, playerLyricsViewFragment.f47804E0.f31041a.f47897a);
        }
    }

    public C13771c0(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f48012a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
    /* JADX INFO: renamed from: a */
    public final void mo13557a() {
        this.f48012a.f48085V.post(new a());
    }
}
