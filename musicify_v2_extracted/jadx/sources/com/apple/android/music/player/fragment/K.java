package com.apple.android.music.player.fragment;

import J4.C1483x;
import android.util.SparseArray;
import java.util.Collection;
import java.util.LinkedList;
import java.util.TreeSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerLyricsViewFragment f46462a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            K k10 = K.this;
            C1483x mediaBrowser = k10.f46462a.getMediaBrowser();
            if (mediaBrowser != null) {
                k10.f46462a.X1(mediaBrowser.getPlaybackState());
            }
        }
    }

    public K(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f46462a = playerLyricsViewFragment;
    }

    public final void a(int i10) {
        String str = PlayerLyricsViewFragment.f46527o1;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46462a;
        playerLyricsViewFragment.n2();
        playerLyricsViewFragment.f46813V.post(new a());
        playerLyricsViewFragment.f46548T0 = true;
        Collection<Integer> collection = playerLyricsViewFragment.f46537I0;
        if (collection == null || !collection.contains(Integer.valueOf(i10))) {
            playerLyricsViewFragment.f46537I0 = new LinkedList();
            playerLyricsViewFragment.f46538J0 = new SparseArray<>(0);
            playerLyricsViewFragment.f46539K0 = new SparseArray<>(0);
        }
        TreeSet treeSetX = playerLyricsViewFragment.f46570n0.x();
        if (treeSetX.isEmpty()) {
            playerLyricsViewFragment.f46541M0 = false;
        } else if (i10 < ((Integer) treeSetX.first()).intValue() || (i10 > ((Integer) treeSetX.last()).intValue() && i10 - ((Integer) treeSetX.last()).intValue() > 1)) {
            playerLyricsViewFragment.f46541M0 = false;
        }
    }

    public final void b(int i10, int i11) {
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f46462a;
        int i12 = playerLyricsViewFragment.f46535G0;
        playerLyricsViewFragment.f46535G0 = i10;
        playerLyricsViewFragment.f46536H0 = i11;
        boolean z10 = playerLyricsViewFragment.f46548T0;
        boolean z11 = playerLyricsViewFragment.f46566l0.f71504d0.getScrollState() == 0;
        if (z11) {
            playerLyricsViewFragment.f46566l0.f71504d0.setVerticalScrollBarEnabled(false);
        }
        boolean zE2 = PlayerLyricsViewFragment.e2(playerLyricsViewFragment, i10);
        if (playerLyricsViewFragment.f46548T0 || (z11 && !playerLyricsViewFragment.f46549U0 && (!playerLyricsViewFragment.f46570n0.D() || zE2))) {
            if (i10 != -1 || i11 != -1) {
                playerLyricsViewFragment.f46548T0 = false;
            }
            playerLyricsViewFragment.f46570n0.Q(true);
            playerLyricsViewFragment.A2(false);
            playerLyricsViewFragment.f46575r0.f65437u = i11;
            if (i10 != -1) {
                int i13 = playerLyricsViewFragment.f46533E0.f30587a.f46626a;
                if (!playerLyricsViewFragment.f46541M0) {
                    playerLyricsViewFragment.f46541M0 = true;
                } else if (i10 != i12 && playerLyricsViewFragment.f46540L0.size() != 0) {
                    i13 += playerLyricsViewFragment.f46540L0.get(i10 - 1);
                }
                playerLyricsViewFragment.f46574q0.u1(i10, i13);
            }
            if (!playerLyricsViewFragment.f46548T0 && z10 && !zE2) {
                playerLyricsViewFragment.f46548T0 = true;
            }
        }
        playerLyricsViewFragment.f46569m1.setCurrentHighlightedLine(i10);
    }
}
