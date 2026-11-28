package androidx.car.app.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.os.Handler f29961a = null;

    static {
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            androidx.car.app.utils.j.f29961a = r0
            return
    }

    public static void a() {
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r0 != r1) goto Lb
            return
        Lb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Not running on main thread when it is required to"
            r0.<init>(r1)
            throw r0
    }

    public static void b(java.lang.Runnable r2) {
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r0 != r1) goto Le
            r2.run()
            return
        Le:
            android.os.Handler r0 = androidx.car.app.utils.j.f29961a
            r0.post(r2)
            return
    }
}
