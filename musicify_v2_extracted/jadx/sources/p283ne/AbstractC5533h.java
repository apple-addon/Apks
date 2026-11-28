package p283ne;

import android.content.Context;
import android.os.HandlerThread;

/* JADX INFO: renamed from: ne.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5533h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f66017a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static f0 f66018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static HandlerThread f66019c;

    public static f0 a(Context context) {
        synchronized (f66017a) {
            try {
                if (f66018b == null) {
                    f66018b = new f0(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f66018b;
    }
}
