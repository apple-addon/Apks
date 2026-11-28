package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.animation.ValueAnimator f46868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f46869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f46870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f46871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f46872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f46873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f46874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46875h;

    public o0(com.apple.android.music.player.fragment.PlayerMainFragment r1, android.animation.ValueAnimator r2, boolean r3, float r4, float r5, int r6, int r7, float r8) {
            r0 = this;
            r0.<init>()
            r0.f46875h = r1
            r0.f46868a = r2
            r0.f46869b = r3
            r0.f46870c = r4
            r0.f46871d = r5
            r0.f46872e = r6
            r0.f46873f = r7
            r0.f46874g = r8
            return
    }

    @Override // p433v5.s, v5.p.d
    public final void c(p433v5.p r3) {
            r2 = this;
            com.apple.android.music.player.fragment.PlayerMainFragment r3 = r2.f46875h
            q8.Z4 r0 = r3.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            android.view.ViewOutlineProvider r0 = r0.getOutlineProvider()
            com.apple.android.music.player.fragment.PlayerMainFragment$j r0 = (com.apple.android.music.player.fragment.PlayerMainFragment.j) r0
            boolean r1 = r2.f46869b
            if (r1 == 0) goto L13
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L14
        L13:
            r1 = 0
        L14:
            r0.f46685a = r1
            q8.Z4 r0 = r3.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            r0.invalidateOutline()
            q8.Z4 r0 = r3.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            float r1 = r2.f46870c
            r0.setX(r1)
            q8.Z4 r0 = r3.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            float r1 = r2.f46871d
            r0.setY(r1)
            q8.Z4 r0 = r3.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            int r1 = r2.f46872e
            r0.width = r1
            int r1 = r2.f46873f
            r0.height = r1
            q8.Z4 r1 = r3.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            r1.setLayoutParams(r0)
            q8.Z4 r3 = r3.f46651d
            android.widget.ViewSwitcher r3 = r3.f71693d0
            float r2 = r2.f46874g
            r3.setAlpha(r2)
            return
    }

    @Override // v5.p.d
    public final void e(p433v5.p r1) {
            r0 = this;
            r1.y(r0)
            return
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p r1) {
            r0 = this;
            android.animation.ValueAnimator r0 = r0.f46868a
            r0.start()
            return
    }
}
