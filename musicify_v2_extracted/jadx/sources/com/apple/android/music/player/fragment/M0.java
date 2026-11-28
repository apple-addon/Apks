package com.apple.android.music.player.fragment;

import android.view.View;
import p338q8.Xf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f46468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlayerSongViewFragment f46469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Xf f46470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f46471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N0 f46472e;

    public M0(kotlin.jvm.internal.F f10, PlayerSongViewFragment playerSongViewFragment, Xf xf2, float f11, N0 n10) {
        this.f46468a = f10;
        this.f46469b = playerSongViewFragment;
        this.f46470c = xf2;
        this.f46471d = f11;
        this.f46472e = n10;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [T, com.apple.android.music.player.fragment.z0] */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        String str = PlayerSongViewFragment.f46687t0;
        this.f46468a.f62969a = this.f46469b.U1(this.f46470c, this.f46471d, this.f46472e);
    }
}
