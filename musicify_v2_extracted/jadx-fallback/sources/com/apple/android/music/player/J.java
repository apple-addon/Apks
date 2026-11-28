package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J implements android.view.View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.A f45966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p338q8.AbstractC6045o9 f45967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f45968c;

    public J(com.apple.android.music.player.A r1, p338q8.AbstractC6045o9 r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f45966a = r1
            r0.f45967b = r2
            r0.f45968c = r3
            return
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r1.removeOnLayoutChangeListener(r0)
            q8.o9 r1 = r0.f45967b
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r1 = r1.f73128X
            java.lang.String r2 = "bgLineFlexbox"
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r2 = r0.f45968c
            com.apple.android.music.player.A r0 = r0.f45966a
            com.apple.android.music.player.A.U(r0, r1, r2)
            return
    }
}
