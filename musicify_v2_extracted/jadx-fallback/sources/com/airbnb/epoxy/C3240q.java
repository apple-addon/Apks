package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3240q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.os.Handler f37519a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final android.os.Handler f37520b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static android.os.Handler f37521c;

    static {
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Handler r1 = new android.os.Handler
            r1.<init>(r0)
            com.airbnb.epoxy.C3240q.f37519a = r1
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Handler r0 = android.os.Handler.createAsync(r0)
            com.airbnb.epoxy.C3240q.f37520b = r0
            return
    }

    public static android.os.Handler a() {
            android.os.Handler r0 = com.airbnb.epoxy.C3240q.f37521c
            if (r0 != 0) goto L18
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "epoxy"
            r0.<init>(r1)
            r0.start()
            android.os.Looper r0 = r0.getLooper()
            android.os.Handler r0 = android.os.Handler.createAsync(r0)
            com.airbnb.epoxy.C3240q.f37521c = r0
        L18:
            android.os.Handler r0 = com.airbnb.epoxy.C3240q.f37521c
            return r0
    }
}
