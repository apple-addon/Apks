package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B implements J4.C1483x.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f42201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f42202b;

    public B(java.lang.String r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f42201a = r1
            r0.f42202b = r2
            return
    }

    @Override // J4.B.a
    public final Zf.q<J4.v4> i(J4.B r2, J4.r4 r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "args"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = r3.f8990b
            java.lang.String r3 = r1.f42201a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L24
            com.apple.android.music.player.C3890e.H(r1)
            Nj.l r1 = r1.f42202b
            boolean r2 = r1.isActive()
            if (r2 == 0) goto L24
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r1.resumeWith(r2)
        L24:
            r1 = 0
            Zf.o r1 = F9.i.e(r1)
            return r1
    }

    @Override // J4.B.a
    public final void l(J4.B r2) {
            r1 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.player.C3890e.H(r1)
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "MediaController session disconnected. Cancel coroutine"
            r2.<init>(r0)
            Nj.l r1 = r1.f42202b
            r1.q(r2)
            return
    }
}
