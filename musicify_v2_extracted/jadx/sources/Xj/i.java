package Xj;

import Uj.z;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f26488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f26489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f26490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f26491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f26492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f26493f;

    static {
        String property;
        int i10 = z.f22965a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f26488a = property;
        f26489b = Bh.b.h("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i11 = z.f22965a;
        if (i11 < 2) {
            i11 = 2;
        }
        f26490c = Bh.b.i(i11, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f26491d = Bh.b.i(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f26492e = TimeUnit.SECONDS.toNanos(Bh.b.h("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f26493f = e.f26483b;
    }
}
