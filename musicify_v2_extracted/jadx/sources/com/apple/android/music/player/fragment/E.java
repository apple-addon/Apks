package com.apple.android.music.player.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.player.f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements RecyclerView.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46443a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            E e10 = E.this;
            int currentHighlightedLine = e10.f46443a.f46569m1.getCurrentHighlightedLine();
            if (currentHighlightedLine != -1) {
                PlayerLyricsViewFragment playerLyricsViewFragment = e10.f46443a;
                PlayerLyricsViewFragment.w wVar = playerLyricsViewFragment.f46574q0;
                View viewH1 = wVar.h1(0, wVar.J(), true, false);
                int iV = viewH1 == null ? -1 : RecyclerView.n.V(viewH1);
                PlayerLyricsViewFragment.w wVar2 = playerLyricsViewFragment.f46574q0;
                View viewH2 = wVar2.h1(wVar2.J() - 1, -1, true, false);
                int iV2 = viewH2 != null ? RecyclerView.n.V(viewH2) : -1;
                if (iV > currentHighlightedLine || currentHighlightedLine > iV2) {
                    return;
                }
                String str = PlayerLyricsViewFragment.f46527o1;
                View viewE = playerLyricsViewFragment.f46574q0.E(currentHighlightedLine);
                Bundle bundleF = f1.f(viewE);
                bundleF.putAll(playerLyricsViewFragment.p2(viewE));
                playerLyricsViewFragment.f46569m1.describeHighlightedLine(bundleF);
            }
        }
    }

    public E(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46443a = playerLyricsViewFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k.a
    public final void a() {
        this.f46443a.f46813V.post(new a());
    }
}
