package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.A f45962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p338q8.AbstractC6045o9 f45963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f45964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f45965d;

    public I(com.apple.android.music.player.A r1, p338q8.AbstractC6045o9 r2, boolean r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f45962a = r1
            r0.f45963b = r2
            r0.f45964c = r3
            r0.f45965d = r4
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            q8.o9 r1 = r0.f45963b
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r2 = r1.f73129Y
            java.lang.String r3 = "karaokeLineFlexbox"
            kotlin.jvm.internal.l.f(r2, r3)
            boolean r3 = r0.f45964c
            com.apple.android.music.player.A r4 = r0.f45962a
            com.apple.android.music.player.A.U(r4, r2, r3)
            int r0 = r0.f45965d
            com.apple.android.music.player.A.T(r4, r0, r1)
            return
    }
}
