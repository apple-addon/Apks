package androidx.work.impl.utils;

import android.content.Context;
import android.os.PowerManager;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: androidx.work.impl.utils.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9572p {
    static {
        C19981l.m26524f(AbstractC3639r.m5644b("WakeLocks"), "tagWithPrefix(...)");
    }

    /* JADX INFO: renamed from: a */
    public static final PowerManager.WakeLock m13957a(Context context) {
        C19981l.m26525g(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("power");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String strConcat = "WorkManager: ".concat("ProcessorForegroundLck");
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(1, strConcat);
        synchronized (C9573q.f34637a) {
            C9573q.f34638b.put(wakeLockNewWakeLock, strConcat);
        }
        C19981l.m26522d(wakeLockNewWakeLock);
        return wakeLockNewWakeLock;
    }
}
