package com.airbnb.epoxy;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: renamed from: com.airbnb.epoxy.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10447q {

    /* JADX INFO: renamed from: a */
    public static final Handler f38107a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    public static final Handler f38108b = Handler.createAsync(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public static Handler f38109c;

    /* JADX INFO: renamed from: a */
    public static Handler m14964a() {
        if (f38109c == null) {
            HandlerThread handlerThread = new HandlerThread("epoxy");
            handlerThread.start();
            f38109c = Handler.createAsync(handlerThread.getLooper());
        }
        return f38109c;
    }
}
