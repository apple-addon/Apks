package com.apple.android.music.player.fragment;

import android.view.View;
import kotlin.jvm.internal.C19964F;
import p829q8.AbstractC22275Xf;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC13684M0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F f47739a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlayerSongViewFragment f47740b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC22275Xf f47741c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f47742d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C13686N0 f47743e;

    public ViewOnLayoutChangeListenerC13684M0(C19964F c19964f, PlayerSongViewFragment playerSongViewFragment, AbstractC22275Xf abstractC22275Xf, float f10, C13686N0 c13686n0) {
        this.f47739a = c19964f;
        this.f47740b = playerSongViewFragment;
        this.f47741c = abstractC22275Xf;
        this.f47742d = f10;
        this.f47743e = c13686n0;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.apple.android.music.player.fragment.z0] */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        String str = PlayerSongViewFragment.f47959t0;
        this.f47739a.f64587a = this.f47740b.m17418U1(this.f47741c, this.f47742d, this.f47743e);
    }
}
