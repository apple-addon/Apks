package androidx.car.app.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: androidx.car.app.utils.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8808j {

    /* JADX INFO: renamed from: a */
    public static final Handler f30398a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static void m11440a() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("Not running on main thread when it is required to");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m11441b(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            f30398a.post(runnable);
        }
    }
}
