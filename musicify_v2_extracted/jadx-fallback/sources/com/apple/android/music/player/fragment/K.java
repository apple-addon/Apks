package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46462a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.K f46463a;

        public a(com.apple.android.music.player.fragment.K r1) {
                r0 = this;
                r0.<init>()
                r0.f46463a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.apple.android.music.player.fragment.K r1 = r1.f46463a
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r1.f46462a
                J4.x r0 = r0.getMediaBrowser()
                if (r0 == 0) goto L13
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46462a
                int r0 = r0.getPlaybackState()
                r1.X1(r0)
            L13:
                return
        }
    }

    public K(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46462a = r1
            return
    }

    public final void a(int r5) {
            r4 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r4.f46462a
            r0.n2()
            android.os.Handler r1 = r0.f46813V
            com.apple.android.music.player.fragment.K$a r2 = new com.apple.android.music.player.fragment.K$a
            r2.<init>(r4)
            r1.post(r2)
            r4 = 1
            r0.f46548T0 = r4
            java.util.Collection<java.lang.Integer> r1 = r0.f46537I0
            r2 = 0
            if (r1 == 0) goto L23
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            boolean r1 = r1.contains(r3)
            if (r1 != 0) goto L38
        L23:
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r0.f46537I0 = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>(r2)
            r0.f46538J0 = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>(r2)
            r0.f46539K0 = r1
        L38:
            com.apple.android.music.player.i1 r1 = r0.f46570n0
            java.util.TreeSet r1 = r1.x()
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L6e
            java.lang.Object r3 = r1.first()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r5 < r3) goto L6b
            java.lang.Object r3 = r1.last()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r5 <= r3) goto L6a
            java.lang.Object r1 = r1.last()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r5 = r5 - r1
            if (r5 <= r4) goto L6a
            goto L6b
        L6a:
            return
        L6b:
            r0.f46541M0 = r2
            return
        L6e:
            r0.f46541M0 = r2
            return
    }

    public final void b(int r8, int r9) {
            r7 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r7 = r7.f46462a
            int r0 = r7.f46535G0
            r7.f46535G0 = r8
            r7.f46536H0 = r9
            boolean r1 = r7.f46548T0
            q8.X4 r2 = r7.f46566l0
            androidx.recyclerview.widget.RecyclerView r2 = r2.f71504d0
            int r2 = r2.getScrollState()
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L18
            r2 = r3
            goto L19
        L18:
            r2 = r4
        L19:
            if (r2 == 0) goto L22
            q8.X4 r5 = r7.f46566l0
            androidx.recyclerview.widget.RecyclerView r5 = r5.f71504d0
            r5.setVerticalScrollBarEnabled(r4)
        L22:
            boolean r5 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.e2(r7, r8)
            boolean r6 = r7.f46548T0
            if (r6 != 0) goto L3a
            if (r2 == 0) goto L7e
            boolean r2 = r7.f46549U0
            if (r2 != 0) goto L7e
            com.apple.android.music.player.i1 r2 = r7.f46570n0
            boolean r2 = r2.D()
            if (r2 == 0) goto L3a
            if (r5 == 0) goto L7e
        L3a:
            r2 = -1
            if (r8 != r2) goto L3f
            if (r9 == r2) goto L41
        L3f:
            r7.f46548T0 = r4
        L41:
            com.apple.android.music.player.i1 r6 = r7.f46570n0
            r6.Q(r3)
            r7.A2(r4)
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$u r4 = r7.f46575r0
            r4.f65437u = r9
            if (r8 == r2) goto L74
            androidx.databinding.j<com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x> r9 = r7.f46533E0
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x r9 = r9.f30587a
            int r9 = r9.f46626a
            boolean r2 = r7.f46541M0
            if (r2 != 0) goto L5c
            r7.f46541M0 = r3
            goto L6f
        L5c:
            if (r8 == r0) goto L6f
            android.util.SparseIntArray r0 = r7.f46540L0
            int r0 = r0.size()
            if (r0 == 0) goto L6f
            android.util.SparseIntArray r0 = r7.f46540L0
            int r2 = r8 + (-1)
            int r0 = r0.get(r2)
            int r9 = r9 + r0
        L6f:
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w r0 = r7.f46574q0
            r0.u1(r8, r9)
        L74:
            boolean r9 = r7.f46548T0
            if (r9 != 0) goto L7e
            if (r1 == 0) goto L7e
            if (r5 != 0) goto L7e
            r7.f46548T0 = r3
        L7e:
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r7 = r7.f46569m1
            r7.setCurrentHighlightedLine(r8)
            return
    }
}
