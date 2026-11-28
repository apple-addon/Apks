package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class O implements java.util.concurrent.Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.os.Handler f37434a;

    public O(android.os.Handler r1) {
            r0 = this;
            r0.<init>()
            r0.f37434a = r1
            return
    }

    @Override // java.util.concurrent.Executor
    public final void execute(java.lang.Runnable r3) {
            r2 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r2 = r2.f37434a
            android.os.Looper r1 = r2.getLooper()
            if (r0 != r1) goto L10
            r3.run()
            return
        L10:
            r2.post(r3)
            return
    }
}
