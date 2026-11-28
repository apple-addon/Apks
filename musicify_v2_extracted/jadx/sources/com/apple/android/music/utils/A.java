package com.apple.android.music.utils;

import android.net.ConnectivityManager;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4184y f51056a;

    public A(C4184y c4184y) {
        this.f51056a = c4184y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4184y c4184y = this.f51056a;
        ConnectivityManager connectivityManager = c4184y.f51472j;
        kotlin.jvm.internal.l.d(connectivityManager);
        connectivityManager.unregisterNetworkCallback(c4184y.f51474m);
        c4184y.f51477p = BR.sidePadding;
        c4184y.c();
        c4184y.f51468f.removeCallbacks(this);
    }
}
