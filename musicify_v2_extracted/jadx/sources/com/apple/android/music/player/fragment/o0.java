package com.apple.android.music.player.fragment;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends p433v5.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f46868a;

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
    public final /* synthetic */ PlayerMainFragment f46875h;

    public o0(PlayerMainFragment playerMainFragment, ValueAnimator valueAnimator, boolean z10, float f10, float f11, int i10, int i11, float f12) {
        this.f46875h = playerMainFragment;
        this.f46868a = valueAnimator;
        this.f46869b = z10;
        this.f46870c = f10;
        this.f46871d = f11;
        this.f46872e = i10;
        this.f46873f = i11;
        this.f46874g = f12;
    }

    @Override // p433v5.s, v5.p.d
    public final void c(p433v5.p pVar) {
        PlayerMainFragment playerMainFragment = this.f46875h;
        ((PlayerMainFragment.j) playerMainFragment.f46651d.f71693d0.getOutlineProvider()).f46685a = this.f46869b ? 1.0f : 0.0f;
        playerMainFragment.f46651d.f71693d0.invalidateOutline();
        playerMainFragment.f46651d.f71693d0.setX(this.f46870c);
        playerMainFragment.f46651d.f71693d0.setY(this.f46871d);
        ViewGroup.LayoutParams layoutParams = playerMainFragment.f46651d.f71693d0.getLayoutParams();
        layoutParams.width = this.f46872e;
        layoutParams.height = this.f46873f;
        playerMainFragment.f46651d.f71693d0.setLayoutParams(layoutParams);
        playerMainFragment.f46651d.f71693d0.setAlpha(this.f46874g);
    }

    @Override // v5.p.d
    public final void e(p433v5.p pVar) {
        pVar.y(this);
    }

    @Override // p433v5.s, v5.p.d
    public final void f(p433v5.p pVar) {
        this.f46868a.start();
    }
}
