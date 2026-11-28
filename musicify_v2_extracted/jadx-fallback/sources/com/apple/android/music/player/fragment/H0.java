package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class H0 implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46451a;

    public H0(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46451a = r1
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r3, int r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
            r2 = this;
            r3.removeOnLayoutChangeListener(r2)
            com.apple.android.music.player.fragment.PlayerSongViewFragment r2 = r2.f46451a
            q8.la r4 = r2.f46690b0
            java.lang.String r5 = "songViewBinding"
            r6 = 0
            if (r4 == 0) goto Lff
            q8.R0 r4 = r4.f72882c0
            com.google.android.material.card.MaterialCardView r4 = r4.f70969X
            java.lang.String r7 = "bubbleTipCard"
            kotlin.jvm.internal.l.f(r4, r7)
            Bf.j r7 = r4.getShapeAppearanceModel()
            Bf.f r7 = r7.f1358k
            java.lang.String r8 = "getBottomEdge(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            boolean r8 = r7 instanceof V7.a
            r9 = 0
            if (r8 == 0) goto L2b
            r10 = r7
            V7.a r10 = (V7.a) r10
            float r10 = r10.f23513b
            goto L36
        L2b:
            boolean r10 = r7 instanceof com.apple.android.music.profiles.C4010b
            if (r10 == 0) goto L35
            r10 = r7
            com.apple.android.music.profiles.b r10 = (com.apple.android.music.profiles.C4010b) r10
            float r10 = r10.f47699a
            goto L36
        L35:
            r10 = r9
        L36:
            java.lang.String r11 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            int r9 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r9 >= 0) goto Lfe
            android.content.res.Resources r9 = r3.getResources()
            r10 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r9 = r9.getBoolean(r10)
            int r10 = r3.getWidth()
            int r11 = r3.getPaddingStart()
            int r10 = r10 - r11
            int r11 = r3.getPaddingEnd()
            int r10 = r10 - r11
            float r10 = (float) r10
            r11 = 1073741824(0x40000000, float:2.0)
            float r10 = r10 / r11
            int r0 = r3.getPaddingEnd()
            float r0 = (float) r0
            float r10 = r10 + r0
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            boolean r1 = r0 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r1 == 0) goto L6e
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            int r0 = r0.getMarginEnd()
            goto L6f
        L6e:
            r0 = 0
        L6f:
            float r0 = (float) r0
            float r10 = r10 + r0
            if (r9 != 0) goto L8f
            q8.la r9 = r2.f46690b0
            if (r9 == 0) goto L8b
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f72890k0
            int r9 = r9.getWidth()
            float r9 = (float) r9
            float r0 = r3.getX()
            int r3 = r3.getWidth()
            float r3 = (float) r3
            float r0 = r0 + r3
            float r9 = r9 - r0
            float r9 = r9 + r10
            goto Lb3
        L8b:
            kotlin.jvm.internal.l.m(r5)
            throw r6
        L8f:
            float r9 = r3.getX()
            float r9 = r9 + r10
            android.view.ViewParent r3 = r3.getParent()
            boolean r10 = r3 instanceof android.view.View
            if (r10 == 0) goto L9f
            android.view.View r3 = (android.view.View) r3
            goto La0
        L9f:
            r3 = r6
        La0:
            if (r3 == 0) goto Lb3
            int r10 = r3.getWidth()
            int r0 = r3.getPaddingStart()
            int r10 = r10 - r0
            int r3 = r3.getPaddingEnd()
            int r10 = r10 - r3
            float r3 = (float) r10
            float r9 = r3 - r9
        Lb3:
            Bf.j r3 = r4.getShapeAppearanceModel()
            Bf.c r3 = r3.f1354g
            android.graphics.RectF r10 = new android.graphics.RectF
            r10.<init>()
            float r3 = r3.a(r10)
            q8.la r10 = r2.f46690b0
            if (r10 == 0) goto Lfa
            q8.R0 r10 = r10.f72882c0
            android.widget.FrameLayout r10 = r10.f70970Y
            int r10 = r10.getWidth()
            q8.la r2 = r2.f46690b0
            if (r2 == 0) goto Lf6
            q8.R0 r2 = r2.f72882c0
            com.google.android.material.card.MaterialCardView r2 = r2.f70969X
            int r2 = r2.getWidth()
            int r10 = r10 - r2
            float r2 = (float) r10
            float r2 = r2 / r11
            float r9 = r9 - r3
            float r9 = r9 - r2
            if (r8 == 0) goto Le6
            V7.a r7 = (V7.a) r7
            r7.f23513b = r9
            goto Lee
        Le6:
            boolean r2 = r7 instanceof com.apple.android.music.profiles.C4010b
            if (r2 == 0) goto Lee
            com.apple.android.music.profiles.b r7 = (com.apple.android.music.profiles.C4010b) r7
            r7.f47699a = r9
        Lee:
            Bf.j r2 = r4.getShapeAppearanceModel()
            r4.setShapeAppearanceModel(r2)
            return
        Lf6:
            kotlin.jvm.internal.l.m(r5)
            throw r6
        Lfa:
            kotlin.jvm.internal.l.m(r5)
            throw r6
        Lfe:
            return
        Lff:
            kotlin.jvm.internal.l.m(r5)
            throw r6
    }
}
