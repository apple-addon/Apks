package com.airbnb.epoxy;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.airbnb.epoxy.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC10397O implements Executor {

    /* JADX INFO: renamed from: a */
    public final Handler f38022a;

    public ExecutorC10397O(Handler handler) {
        this.f38022a = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.f38022a;
        if (looperMyLooper == handler.getLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
