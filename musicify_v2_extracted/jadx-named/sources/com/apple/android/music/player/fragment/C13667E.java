package com.apple.android.music.player.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.C13658f1;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13667E implements RecyclerView.AbstractC9410k.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47714a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C13667E c13667e = C13667E.this;
            int currentHighlightedLine = c13667e.f47714a.f47840m1.getCurrentHighlightedLine();
            if (currentHighlightedLine != -1) {
                PlayerLyricsViewFragment playerLyricsViewFragment = c13667e.f47714a;
                PlayerLyricsViewFragment.C13729w c13729w = playerLyricsViewFragment.f47845q0;
                View viewM13403h1 = c13729w.m13403h1(0, c13729w.m13579J(), true, false);
                int iM13566V = viewM13403h1 == null ? -1 : RecyclerView.AbstractC9413n.m13566V(viewM13403h1);
                PlayerLyricsViewFragment.C13729w c13729w2 = playerLyricsViewFragment.f47845q0;
                View viewM13403h2 = c13729w2.m13403h1(c13729w2.m13579J() - 1, -1, true, false);
                int iM13566V2 = viewM13403h2 != null ? RecyclerView.AbstractC9413n.m13566V(viewM13403h2) : -1;
                if (iM13566V > currentHighlightedLine || currentHighlightedLine > iM13566V2) {
                    return;
                }
                String str = PlayerLyricsViewFragment.f47798o1;
                View viewMo13383E = playerLyricsViewFragment.f47845q0.mo13383E(currentHighlightedLine);
                Bundle bundleM17313f = C13658f1.m17313f(viewMo13383E);
                bundleM17313f.putAll(playerLyricsViewFragment.m17377p2(viewMo13383E));
                playerLyricsViewFragment.f47840m1.describeHighlightedLine(bundleM17313f);
            }
        }
    }

    public C13667E(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47714a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
    /* JADX INFO: renamed from: a */
    public final void mo13557a() {
        this.f47714a.f48085V.post(new a());
    }
}
