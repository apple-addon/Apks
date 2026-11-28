package com.apple.android.music.player.fragment;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13665D implements RecyclerView.AbstractC9410k.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47710a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C13665D.this.f47710a.f47820U0 = true;
        }
    }

    public C13665D(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47710a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
    /* JADX INFO: renamed from: a */
    public final void mo13557a() {
        this.f47710a.f48085V.post(new a());
    }
}
