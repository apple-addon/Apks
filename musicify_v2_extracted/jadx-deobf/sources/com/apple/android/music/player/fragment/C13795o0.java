package com.apple.android.music.player.fragment;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import p910v5.AbstractC23659p;
import p910v5.C23662s;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13795o0 extends C23662s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ValueAnimator f48142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f48143b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f48144c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f48145d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f48146e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f48147f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f48148g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ PlayerMainFragment f48149h;

    public C13795o0(PlayerMainFragment playerMainFragment, ValueAnimator valueAnimator, boolean z10, float f10, float f11, int i10, int i11, float f12) {
        this.f48149h = playerMainFragment;
        this.f48142a = valueAnimator;
        this.f48143b = z10;
        this.f48144c = f10;
        this.f48145d = f11;
        this.f48146e = i10;
        this.f48147f = i11;
        this.f48148g = f12;
    }

    @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: c */
    public final void mo17451c(AbstractC23659p abstractC23659p) {
        PlayerMainFragment playerMainFragment = this.f48149h;
        ((PlayerMainFragment.AbstractC13743j) playerMainFragment.f47922d.f73401d0.getOutlineProvider()).f47957a = this.f48143b ? 1.0f : 0.0f;
        playerMainFragment.f47922d.f73401d0.invalidateOutline();
        playerMainFragment.f47922d.f73401d0.setX(this.f48144c);
        playerMainFragment.f47922d.f73401d0.setY(this.f48145d);
        ViewGroup.LayoutParams layoutParams = playerMainFragment.f47922d.f73401d0.getLayoutParams();
        layoutParams.width = this.f48146e;
        layoutParams.height = this.f48147f;
        playerMainFragment.f47922d.f73401d0.setLayoutParams(layoutParams);
        playerMainFragment.f47922d.f73401d0.setAlpha(this.f48148g);
    }

    @Override // p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: e */
    public final void mo17323e(AbstractC23659p abstractC23659p) {
        abstractC23659p.mo30032y(this);
    }

    @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: f */
    public final void mo17324f(AbstractC23659p abstractC23659p) {
        this.f48142a.start();
    }
}
