package com.apple.android.music.player.fragment;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.ViewSwitcher;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13793n0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f48128a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f48129b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f48130c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f48131d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f48132e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f48133f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f48134g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f48135h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f48136j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f48137k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ float f48138l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ PlayerMainFragment f48139x;

    public C13793n0(PlayerMainFragment playerMainFragment, boolean z10, float f10, float f11, float f12, float f13, int i10, int i11, int i12, int i13, float f14, float f15) {
        this.f48139x = playerMainFragment;
        this.f48128a = z10;
        this.f48129b = f10;
        this.f48130c = f11;
        this.f48131d = f12;
        this.f48132e = f13;
        this.f48133f = i10;
        this.f48134g = i11;
        this.f48135h = i12;
        this.f48136j = i13;
        this.f48137k = f14;
        this.f48138l = f15;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        PlayerMainFragment playerMainFragment = this.f48139x;
        ((PlayerMainFragment.AbstractC13743j) playerMainFragment.f47922d.f73401d0.getOutlineProvider()).f47957a = this.f48128a ? 1.0f - animatedFraction : animatedFraction;
        playerMainFragment.f47922d.f73401d0.invalidateOutline();
        ViewSwitcher viewSwitcher = playerMainFragment.f47922d.f73401d0;
        float f10 = this.f48130c;
        float f11 = this.f48129b;
        viewSwitcher.setX(((f10 - f11) * animatedFraction) + f11);
        ViewSwitcher viewSwitcher2 = playerMainFragment.f47922d.f73401d0;
        float f12 = this.f48132e;
        float f13 = this.f48131d;
        viewSwitcher2.setY(((f12 - f13) * animatedFraction) + f13);
        ViewGroup.LayoutParams layoutParams = playerMainFragment.f47922d.f73401d0.getLayoutParams();
        int i10 = this.f48133f;
        layoutParams.width = Math.round(((this.f48134g - i10) * animatedFraction) + i10);
        int i11 = this.f48135h;
        layoutParams.height = Math.round(((this.f48136j - i11) * animatedFraction) + i11);
        playerMainFragment.f47922d.f73401d0.setLayoutParams(layoutParams);
        ViewSwitcher viewSwitcher3 = playerMainFragment.f47922d.f73401d0;
        float f14 = this.f48138l;
        float f15 = this.f48137k;
        viewSwitcher3.setAlpha(((f14 - f15) * animatedFraction) + f15);
    }
}
