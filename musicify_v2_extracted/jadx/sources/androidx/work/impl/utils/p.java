package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    static {
        kotlin.jvm.internal.l.f(M5.r.b("WakeLocks"), "tagWithPrefix(...)");
    }

    public static final PowerManager.WakeLock a(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("power");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String strConcat = "WorkManager: ".concat("ProcessorForegroundLck");
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, strConcat);
        synchronized (q.f34116a) {
            q.f34117b.put(wakeLockNewWakeLock, strConcat);
        }
        kotlin.jvm.internal.l.d(wakeLockNewWakeLock);
        return wakeLockNewWakeLock;
    }
}
