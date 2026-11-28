package com.airbnb.epoxy;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class O implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f37434a;

    public O(Handler handler) {
        this.f37434a = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.f37434a;
        if (looperMyLooper == handler.getLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
