package com.airbnb.epoxy;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: renamed from: com.airbnb.epoxy.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3240q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f37519a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Handler f37520b = Handler.createAsync(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Handler f37521c;

    public static Handler a() {
        if (f37521c == null) {
            HandlerThread handlerThread = new HandlerThread("epoxy");
            handlerThread.start();
            f37521c = Handler.createAsync(handlerThread.getLooper());
        }
        return f37521c;
    }
}
