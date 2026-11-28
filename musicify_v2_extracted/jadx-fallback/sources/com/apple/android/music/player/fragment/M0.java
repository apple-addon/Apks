package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f46468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p338q8.Xf f46470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f46471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.N0 f46472e;

    public M0(kotlin.jvm.internal.F r1, com.apple.android.music.player.fragment.PlayerSongViewFragment r2, p338q8.Xf r3, float r4, com.apple.android.music.player.fragment.N0 r5) {
            r0 = this;
            r0.<init>()
            r0.f46468a = r1
            r0.f46469b = r2
            r0.f46470c = r3
            r0.f46471d = r4
            r0.f46472e = r5
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            java.lang.String r1 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = r0.f46469b
            q8.Xf r2 = r0.f46470c
            com.apple.android.music.player.fragment.N0 r3 = r0.f46472e
            float r4 = r0.f46471d
            com.apple.android.music.player.fragment.z0 r1 = r1.U1(r2, r4, r3)
            kotlin.jvm.internal.F r0 = r0.f46468a
            r0.f62969a = r1
            return
    }
}
