package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3540g implements J4.C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3542h f42585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42586b;

    public C3540g(com.apple.android.music.common.views.C3542h r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f42585a = r1
            r0.f42586b = r2
            return
    }

    @Override // J4.B.a
    public final void l(J4.B r2) {
            r1 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.views.h r2 = r1.f42585a
            com.apple.android.music.player.C3890e.G(r2)
            com.apple.android.music.player.C3890e.H(r1)
            Nj.l r1 = r1.f42586b
            boolean r2 = r1.isActive()
            if (r2 == 0) goto L1f
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "MediaController session disconnected while waiting for metadata change"
            r2.<init>(r0)
            r1.q(r2)
        L1f:
            return
    }
}
