package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46719a;

    public T(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46719a = r1
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46719a
            if (r7 != r3) goto La
            if (r9 != r5) goto La
            if (r6 != r2) goto La
            if (r8 == r4) goto Lc4
        La:
            r2 = 2
            int[] r2 = new int[r2]
            q8.X4 r3 = r0.f46566l0
            com.apple.android.music.common.views.VocalAttenuationControl r3 = r3.f71518r0
            r3.getLocationOnScreen(r2)
            r3 = 0
            r4 = r2[r3]
            r5 = 1
            r6 = r2[r5]
            q8.X4 r7 = r0.f46566l0
            androidx.recyclerview.widget.RecyclerView r7 = r7.f71504d0
            r7.getLocationOnScreen(r2)
            r7 = r2[r3]
            r8 = r2[r5]
            int r4 = r4 - r7
            r2[r3] = r4
            int r6 = r6 - r8
            r2[r5] = r6
            android.content.res.Resources r4 = r1.getResources()
            r6 = 2131165747(0x7f070233, float:1.794572E38)
            int r4 = r4.getDimensionPixelSize(r6)
            r6 = r2[r5]
            int r7 = r1.getPaddingTop()
            int r7 = r7 + r6
            int r7 = r7 - r4
            r5 = r2[r5]
            q8.X4 r6 = r0.f46566l0
            com.apple.android.music.common.views.VocalAttenuationControl r6 = r6.f71518r0
            int r6 = r6.getHeight()
            int r6 = r6 + r5
            int r5 = r1.getPaddingBottom()
            int r6 = r6 - r5
            int r6 = r6 + r4
            r5 = r2[r3]
            int r8 = r1.getPaddingLeft()
            int r8 = r8 + r5
            int r8 = r8 - r4
            r2 = r2[r3]
            q8.X4 r3 = r0.f46566l0
            com.apple.android.music.common.views.VocalAttenuationControl r3 = r3.f71518r0
            int r3 = r3.getWidth()
            int r3 = r3 + r2
            int r1 = r1.getPaddingRight()
            int r3 = r3 - r1
            int r3 = r3 + r4
            q8.X4 r1 = r0.f46566l0
            com.apple.android.music.common.views.AlphaGradientFrameLayout r1 = r1.f71510j0
            android.content.res.Resources r2 = r1.getResources()
            r4 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r2 = r2.getBoolean(r4)
            if (r2 == 0) goto L9f
            int r2 = r1.f42186j
            if (r2 != r7) goto L89
            int r2 = r1.f42188k
            if (r2 != r6) goto L89
            int r2 = r1.l
            if (r2 != r8) goto L89
            int r2 = r1.f42194x
            if (r2 == r3) goto L97
        L89:
            r1.f42186j = r7
            r1.f42188k = r6
            r1.l = r8
            r1.f42194x = r3
            int r2 = r1.f42192n0
            r2 = r2 | 4
            r1.f42192n0 = r2
        L97:
            int r2 = r1.f42192n0
            if (r2 == 0) goto Lc4
            r1.invalidate()
            goto Lc4
        L9f:
            int r2 = r1.f42195y
            if (r2 != r7) goto Laf
            int r2 = r1.f42161H
            if (r2 != r6) goto Laf
            int r2 = r1.f42162L
            if (r2 != r8) goto Laf
            int r2 = r1.f42163M
            if (r2 == r3) goto Lbd
        Laf:
            r1.f42195y = r7
            r1.f42161H = r6
            r1.f42162L = r8
            r1.f42163M = r3
            int r2 = r1.f42192n0
            r2 = r2 | 8
            r1.f42192n0 = r2
        Lbd:
            int r2 = r1.f42192n0
            if (r2 == 0) goto Lc4
            r1.invalidate()
        Lc4:
            q8.X4 r0 = r0.f46566l0
            com.apple.android.music.common.views.AlphaGradientFrameLayout r1 = r0.f71510j0
            com.apple.android.music.common.views.VocalAttenuationControl r0 = r0.f71518r0
            float r0 = r0.getRadius()
            r1.setEndGradientCornerRadius(r0)
            return
    }
}
