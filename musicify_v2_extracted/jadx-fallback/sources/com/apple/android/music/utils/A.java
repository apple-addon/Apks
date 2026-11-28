package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4184y f51056a;

    public A(com.apple.android.music.utils.C4184y r1) {
            r0 = this;
            r0.<init>()
            r0.f51056a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            com.apple.android.music.utils.y r0 = r3.f51056a
            android.net.ConnectivityManager r1 = r0.f51472j
            kotlin.jvm.internal.l.d(r1)
            com.apple.android.music.utils.y$e r2 = r0.f51474m
            r1.unregisterNetworkCallback(r2)
            r1 = 400(0x190, float:5.6E-43)
            r0.f51477p = r1
            r0.c()
            android.os.Handler r0 = r0.f51468f
            r0.removeCallbacks(r3)
            return
    }
}
