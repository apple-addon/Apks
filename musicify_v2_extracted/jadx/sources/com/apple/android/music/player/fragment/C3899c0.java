package com.apple.android.music.player.fragment;

import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3899c0 implements RecyclerView.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46740a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3899c0 c3899c0 = C3899c0.this;
            int iF = c3899c0.f46740a.f46570n0.f(0);
            PlayerLyricsViewFragment playerLyricsViewFragment = c3899c0.f46740a;
            if (iF == 2) {
                playerLyricsViewFragment.f46566l0.f71504d0.u0(0);
                return;
            }
            if (playerLyricsViewFragment.f46561g1 > 1000) {
                playerLyricsViewFragment.f46570n0.P(new LinkedList(), -1, new Pair[0]);
            }
            playerLyricsViewFragment.f46574q0.u1(0, playerLyricsViewFragment.f46533E0.f30587a.f46626a);
        }
    }

    public C3899c0(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46740a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k.a
    public final void a() {
        this.f46740a.f46813V.post(new a());
    }
}
