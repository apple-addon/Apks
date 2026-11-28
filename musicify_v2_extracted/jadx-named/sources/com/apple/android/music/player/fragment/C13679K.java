package com.apple.android.music.player.fragment;

import android.util.SparseArray;
import java.util.Collection;
import java.util.LinkedList;
import java.util.TreeSet;
import p196J4.C2806x;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13679K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47733a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C13679K c13679k = C13679K.this;
            C2806x mediaBrowser = c13679k.f47733a.getMediaBrowser();
            if (mediaBrowser != null) {
                c13679k.f47733a.mo17335X1(mediaBrowser.getPlaybackState());
            }
        }
    }

    public C13679K(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47733a = playerLyricsViewFragment;
    }

    /* JADX INFO: renamed from: a */
    public final void m17321a(int i10) {
        String str = PlayerLyricsViewFragment.f47798o1;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47733a;
        playerLyricsViewFragment.m17375n2();
        playerLyricsViewFragment.f48085V.post(new a());
        playerLyricsViewFragment.f47819T0 = true;
        Collection<Integer> collection = playerLyricsViewFragment.f47808I0;
        if (collection == null || !collection.contains(Integer.valueOf(i10))) {
            playerLyricsViewFragment.f47808I0 = new LinkedList();
            playerLyricsViewFragment.f47809J0 = new SparseArray<>(0);
            playerLyricsViewFragment.f47810K0 = new SparseArray<>(0);
        }
        TreeSet treeSetMo17197x = playerLyricsViewFragment.f47841n0.mo17197x();
        if (treeSetMo17197x.isEmpty()) {
            playerLyricsViewFragment.f47812M0 = false;
        } else if (i10 < ((Integer) treeSetMo17197x.first()).intValue() || (i10 > ((Integer) treeSetMo17197x.last()).intValue() && i10 - ((Integer) treeSetMo17197x.last()).intValue() > 1)) {
            playerLyricsViewFragment.f47812M0 = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17322b(int i10, int i11) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47733a;
        int i12 = playerLyricsViewFragment.f47806G0;
        playerLyricsViewFragment.f47806G0 = i10;
        playerLyricsViewFragment.f47807H0 = i11;
        boolean z10 = playerLyricsViewFragment.f47819T0;
        boolean z11 = playerLyricsViewFragment.f47837l0.f73212d0.getScrollState() == 0;
        if (z11) {
            playerLyricsViewFragment.f47837l0.f73212d0.setVerticalScrollBarEnabled(false);
        }
        boolean zM17355e2 = PlayerLyricsViewFragment.m17355e2(playerLyricsViewFragment, i10);
        if (playerLyricsViewFragment.f47819T0 || (z11 && !playerLyricsViewFragment.f47820U0 && (!playerLyricsViewFragment.f47841n0.mo17163D() || zM17355e2))) {
            if (i10 != -1 || i11 != -1) {
                playerLyricsViewFragment.f47819T0 = false;
            }
            playerLyricsViewFragment.f47841n0.mo17175Q(true);
            playerLyricsViewFragment.m17361A2(false);
            playerLyricsViewFragment.f47846r0.f67093u = i11;
            if (i10 != -1) {
                int i13 = playerLyricsViewFragment.f47804E0.f31041a.f47897a;
                if (!playerLyricsViewFragment.f47812M0) {
                    playerLyricsViewFragment.f47812M0 = true;
                } else if (i10 != i12 && playerLyricsViewFragment.f47811L0.size() != 0) {
                    i13 += playerLyricsViewFragment.f47811L0.get(i10 - 1);
                }
                playerLyricsViewFragment.f47845q0.mo13417u1(i10, i13);
            }
            if (!playerLyricsViewFragment.f47819T0 && z10 && !zM17355e2) {
                playerLyricsViewFragment.f47819T0 = true;
            }
        }
        playerLyricsViewFragment.f47840m1.setCurrentHighlightedLine(i10);
    }
}
