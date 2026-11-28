package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3546j implements J4.C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.views.C3548k f42600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42601b;

    public C3546j(com.apple.android.music.common.views.C3548k r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f42600a = r1
            r0.f42601b = r2
            return
    }

    @Override // J4.B.a
    public final void l(J4.B r2) {
            r1 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.views.k r2 = r1.f42600a
            com.apple.android.music.player.C3890e.G(r2)
            com.apple.android.music.player.C3890e.H(r1)
            Nj.l r1 = r1.f42601b
            boolean r2 = r1.isActive()
            if (r2 == 0) goto L1f
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "MediaController session disconnected while waiting for queue change at index 1"
            r2.<init>(r0)
            r1.q(r2)
        L1f:
            return
    }
}
