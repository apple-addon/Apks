package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AsyncEpoxyController extends com.airbnb.epoxy.r {
    public AsyncEpoxyController() {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            return
    }

    public AsyncEpoxyController(boolean r1) {
            r0 = this;
            r0.<init>(r1, r1)
            return
    }

    public AsyncEpoxyController(boolean r1, boolean r2) {
            r0 = this;
            android.os.Handler r1 = getHandler(r1)
            android.os.Handler r2 = getHandler(r2)
            r0.<init>(r1, r2)
            return
    }

    private static android.os.Handler getHandler(boolean r0) {
            if (r0 == 0) goto L7
            android.os.Handler r0 = com.airbnb.epoxy.C3240q.a()
            return r0
        L7:
            android.os.Handler r0 = com.airbnb.epoxy.C3240q.f37519a
            return r0
    }
}
