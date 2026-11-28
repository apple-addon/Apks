package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3921n0 implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f46855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f46856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f46857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f46858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f46859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f46860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f46861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f46862h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f46863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f46864k;
    public final /* synthetic */ float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46865x;

    public C3921n0(com.apple.android.music.player.fragment.PlayerMainFragment r1, boolean r2, float r3, float r4, float r5, float r6, int r7, int r8, int r9, int r10, float r11, float r12) {
            r0 = this;
            r0.<init>()
            r0.f46865x = r1
            r0.f46855a = r2
            r0.f46856b = r3
            r0.f46857c = r4
            r0.f46858d = r5
            r0.f46859e = r6
            r0.f46860f = r7
            r0.f46861g = r8
            r0.f46862h = r9
            r0.f46863j = r10
            r0.f46864k = r11
            r0.l = r12
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r6) {
            r5 = this;
            float r6 = r6.getAnimatedFraction()
            com.apple.android.music.player.fragment.PlayerMainFragment r0 = r5.f46865x
            q8.Z4 r1 = r0.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            android.view.ViewOutlineProvider r1 = r1.getOutlineProvider()
            com.apple.android.music.player.fragment.PlayerMainFragment$j r1 = (com.apple.android.music.player.fragment.PlayerMainFragment.j) r1
            boolean r2 = r5.f46855a
            if (r2 == 0) goto L18
            r2 = 1065353216(0x3f800000, float:1.0)
            float r2 = r2 - r6
            goto L19
        L18:
            r2 = r6
        L19:
            r1.f46685a = r2
            q8.Z4 r1 = r0.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            r1.invalidateOutline()
            q8.Z4 r1 = r0.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            float r2 = r5.f46857c
            float r3 = r5.f46856b
            float r2 = r2 - r3
            float r2 = r2 * r6
            float r2 = r2 + r3
            r1.setX(r2)
            q8.Z4 r1 = r0.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            float r2 = r5.f46859e
            float r3 = r5.f46858d
            float r2 = r2 - r3
            float r2 = r2 * r6
            float r2 = r2 + r3
            r1.setY(r2)
            q8.Z4 r1 = r0.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            int r2 = r5.f46860f
            float r3 = (float) r2
            int r4 = r5.f46861g
            int r4 = r4 - r2
            float r2 = (float) r4
            float r2 = r2 * r6
            float r2 = r2 + r3
            int r2 = java.lang.Math.round(r2)
            r1.width = r2
            int r2 = r5.f46862h
            float r3 = (float) r2
            int r4 = r5.f46863j
            int r4 = r4 - r2
            float r2 = (float) r4
            float r2 = r2 * r6
            float r2 = r2 + r3
            int r2 = java.lang.Math.round(r2)
            r1.height = r2
            q8.Z4 r2 = r0.f46651d
            android.widget.ViewSwitcher r2 = r2.f71693d0
            r2.setLayoutParams(r1)
            q8.Z4 r0 = r0.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            float r1 = r5.l
            float r5 = r5.f46864k
            float r1 = r1 - r5
            float r1 = r1 * r6
            float r1 = r1 + r5
            r0.setAlpha(r1)
            return
    }
}
