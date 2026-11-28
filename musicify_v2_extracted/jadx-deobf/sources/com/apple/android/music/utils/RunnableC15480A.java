package com.apple.android.music.utils;

import android.net.ConnectivityManager;
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.utils.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC15480A implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15597y f52434a;

    public RunnableC15480A(C15597y c15597y) {
        this.f52434a = c15597y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15597y c15597y = this.f52434a;
        ConnectivityManager connectivityManager = c15597y.f52855j;
        C19981l.m26522d(connectivityManager);
        connectivityManager.unregisterNetworkCallback(c15597y.f52858m);
        c15597y.f52861p = C13449BR.sidePadding;
        c15597y.m19489c();
        c15597y.f52851f.removeCallbacks(this);
    }
}
