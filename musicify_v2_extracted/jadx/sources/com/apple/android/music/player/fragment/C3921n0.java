package com.apple.android.music.player.fragment;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.ViewSwitcher;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3921n0 implements ValueAnimator.AnimatorUpdateListener {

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
    public final /* synthetic */ PlayerMainFragment f46865x;

    public C3921n0(PlayerMainFragment playerMainFragment, boolean z10, float f10, float f11, float f12, float f13, int i10, int i11, int i12, int i13, float f14, float f15) {
        this.f46865x = playerMainFragment;
        this.f46855a = z10;
        this.f46856b = f10;
        this.f46857c = f11;
        this.f46858d = f12;
        this.f46859e = f13;
        this.f46860f = i10;
        this.f46861g = i11;
        this.f46862h = i12;
        this.f46863j = i13;
        this.f46864k = f14;
        this.l = f15;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        PlayerMainFragment playerMainFragment = this.f46865x;
        ((PlayerMainFragment.j) playerMainFragment.f46651d.f71693d0.getOutlineProvider()).f46685a = this.f46855a ? 1.0f - animatedFraction : animatedFraction;
        playerMainFragment.f46651d.f71693d0.invalidateOutline();
        ViewSwitcher viewSwitcher = playerMainFragment.f46651d.f71693d0;
        float f10 = this.f46857c;
        float f11 = this.f46856b;
        viewSwitcher.setX(((f10 - f11) * animatedFraction) + f11);
        ViewSwitcher viewSwitcher2 = playerMainFragment.f46651d.f71693d0;
        float f12 = this.f46859e;
        float f13 = this.f46858d;
        viewSwitcher2.setY(((f12 - f13) * animatedFraction) + f13);
        ViewGroup.LayoutParams layoutParams = playerMainFragment.f46651d.f71693d0.getLayoutParams();
        int i10 = this.f46860f;
        layoutParams.width = Math.round(((this.f46861g - i10) * animatedFraction) + i10);
        int i11 = this.f46862h;
        layoutParams.height = Math.round(((this.f46863j - i11) * animatedFraction) + i11);
        playerMainFragment.f46651d.f71693d0.setLayoutParams(layoutParams);
        ViewSwitcher viewSwitcher3 = playerMainFragment.f46651d.f71693d0;
        float f14 = this.l;
        float f15 = this.f46864k;
        viewSwitcher3.setAlpha(((f14 - f15) * animatedFraction) + f15);
    }
}
