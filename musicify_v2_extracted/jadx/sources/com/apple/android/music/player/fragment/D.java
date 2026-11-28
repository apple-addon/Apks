package com.apple.android.music.player.fragment;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements RecyclerView.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46439a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            D.this.f46439a.f46549U0 = true;
        }
    }

    public D(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46439a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k.a
    public final void a() {
        this.f46439a.f46813V.post(new a());
    }
}
