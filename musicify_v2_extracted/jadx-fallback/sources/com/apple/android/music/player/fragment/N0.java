package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N0 implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f46475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f46476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p338q8.Xf f46478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f46479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.B f46480f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.apple.android.music.player.fragment.PlayerSongViewFragment.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.TextureView f46481a;

        public a(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
                r0 = this;
                r0.<init>()
                q8.Z4 r1 = r1.f46703o0
                if (r1 == 0) goto L10
                q8.Xf r1 = com.apple.android.music.player.fragment.PlayerSongViewFragment.P1(r1)
                if (r1 == 0) goto L10
                android.view.TextureView r1 = r1.f71592b0
                goto L11
            L10:
                r1 = 0
            L11:
                r0.f46481a = r1
                return
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(android.view.animation.Animation r1) {
                r0 = this;
                android.view.TextureView r0 = r0.f46481a
                com.apple.android.music.player.g1.b(r0)
                if (r1 == 0) goto Lb
                r0 = 0
                r1.setAnimationListener(r0)
            Lb:
                return
        }
    }

    public N0(boolean r1, com.apple.android.music.player.fragment.PlayerSongViewFragment r2, p338q8.Xf r3, float r4, kotlin.jvm.internal.B r5) {
            r0 = this;
            r0.<init>()
            r0.f46476b = r1
            r0.f46477c = r2
            r0.f46478d = r3
            r0.f46479e = r4
            r0.f46480f = r5
            return
    }

    public final void a() {
            r11 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r11.f46475a
            if (r2 == 0) goto L9
            java.lang.String r11 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            return
        L9:
            r11.f46475a = r1
            com.apple.android.music.player.fragment.PlayerSongViewFragment r2 = r11.f46477c
            r3 = 0
            boolean r4 = r11.f46476b
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            if (r4 == 0) goto L54
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            q8.Z4 r0 = r2.f46703o0
            if (r0 == 0) goto L2d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            if (r0 == 0) goto L2d
            android.view.animation.Animation r0 = r0.getOutAnimation()
            if (r0 == 0) goto L2d
            com.apple.android.music.player.fragment.N0$a r1 = new com.apple.android.music.player.fragment.N0$a
            r1.<init>(r2)
            r0.setAnimationListener(r1)
        L2d:
            q8.Z4 r0 = r2.f46703o0
            if (r0 == 0) goto L38
            android.widget.ViewSwitcher r0 = r0.f71693d0
            if (r0 == 0) goto L38
            r0.showNext()
        L38:
            q8.Xf r11 = r11.f46478d
            if (r11 == 0) goto L48
            android.view.View r0 = r11.f30564d
            if (r0 == 0) goto L48
            float r0 = r0.getAlpha()
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
        L48:
            boolean r0 = kotlin.jvm.internal.l.b(r3, r6)
            if (r0 == 0) goto L125
            android.view.View r11 = r11.f30564d
            r11.setAlpha(r5)
            return
        L54:
            com.apple.android.music.model.BaseContentItem r4 = r2.f46818c
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r7 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r7 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r7}
            float r8 = r11.f46479e
            java.lang.String r4 = com.apple.android.music.player.g1.d(r4, r8, r7)
            if (r4 == 0) goto L12a
            java.lang.String r4 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            kotlin.jvm.internal.B r11 = r11.f46480f
            boolean r11 = r11.f62965a
            android.animation.Animator r4 = r2.f46705q0
            if (r4 == 0) goto L71
            r4.cancel()
        L71:
            boolean r4 = r2.isHidden()
            java.lang.String r7 = "songViewBinding"
            if (r4 != 0) goto Lf7
            r4 = 3
            boolean r4 = r2.h1(r4)
            if (r4 == 0) goto Lf7
            q8.Z4 r4 = r2.f46703o0
            if (r4 == 0) goto L87
            android.widget.ViewSwitcher r4 = r4.f71693d0
            goto L88
        L87:
            r4 = r3
        L88:
            android.util.Property r8 = android.view.View.ALPHA
            float[] r9 = new float[r1]
            r9[r0] = r5
            android.animation.ObjectAnimator r4 = android.animation.ObjectAnimator.ofFloat(r4, r8, r9)
            android.content.res.Resources r5 = r2.getResources()
            r9 = 17694722(0x10e0002, float:2.6081287E-38)
            int r5 = r5.getInteger(r9)
            long r9 = (long) r5
            r4.setDuration(r9)
            android.view.animation.DecelerateInterpolator r5 = new android.view.animation.DecelerateInterpolator
            r5.<init>()
            r4.setInterpolator(r5)
            q8.la r5 = r2.f46690b0
            if (r5 == 0) goto Lf3
            com.google.android.material.card.MaterialCardView r3 = r5.f72886g0
            float[] r5 = new float[r1]
            r5[r0] = r6
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r3, r8, r5)
            android.content.res.Resources r5 = r2.getResources()
            r6 = 17694721(0x10e0001, float:2.6081284E-38)
            int r5 = r5.getInteger(r6)
            long r5 = (long) r5
            r3.setDuration(r5)
            android.view.animation.AccelerateInterpolator r5 = new android.view.animation.AccelerateInterpolator
            r5.<init>()
            r3.setInterpolator(r5)
            if (r11 == 0) goto Ld8
            com.apple.android.music.player.fragment.F0 r11 = new com.apple.android.music.player.fragment.F0
            r11.<init>(r2)
            r3.addListener(r11)
        Ld8:
            android.animation.AnimatorSet r11 = new android.animation.AnimatorSet
            r11.<init>()
            r5 = 2
            android.animation.Animator[] r5 = new android.animation.Animator[r5]
            r5[r0] = r4
            r5[r1] = r3
            r11.playTogether(r5)
            com.apple.android.music.player.fragment.E0 r0 = new com.apple.android.music.player.fragment.E0
            r0.<init>(r2)
            r11.addListener(r0)
            r11.start()
            return
        Lf3:
            kotlin.jvm.internal.l.m(r7)
            throw r3
        Lf7:
            boolean r0 = r2.isHidden()
            if (r0 != 0) goto L108
            q8.Z4 r0 = r2.f46703o0
            if (r0 == 0) goto L108
            android.widget.ViewSwitcher r0 = r0.f71693d0
            if (r0 == 0) goto L108
            r0.setAlpha(r5)
        L108:
            q8.la r0 = r2.f46690b0
            if (r0 == 0) goto L126
            com.google.android.material.card.MaterialCardView r0 = r0.f72886g0
            r0.setAlpha(r6)
            if (r11 == 0) goto L125
            com.apple.android.music.player.E0 r11 = r2.f46691c0
            q8.la r0 = r2.f46690b0
            if (r0 == 0) goto L121
            com.apple.android.music.model.BaseContentItem r1 = r2.f46818c
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f72878Y
            r2.F1(r11, r0, r1)
            return
        L121:
            kotlin.jvm.internal.l.m(r7)
            throw r3
        L125:
            return
        L126:
            kotlin.jvm.internal.l.m(r7)
            throw r3
        L12a:
            java.lang.String r11 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            return
    }

    @Override // p308oi.a
    public final /* bridge */ /* synthetic */ kotlin.Unit invoke() {
            r0 = this;
            r0.a()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
