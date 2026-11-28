package Xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f26488a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f26489b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f26490c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f26491d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f26492e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Xj.e f26493f = null;

    static {
            java.lang.String r0 = "kotlinx.coroutines.scheduler.default.name"
            int r1 = Uj.z.f22965a
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> L9
            goto La
        L9:
            r0 = 0
        La:
            if (r0 != 0) goto Le
            java.lang.String r0 = "DefaultDispatcher"
        Le:
            Xj.i.f26488a = r0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = 1
            java.lang.String r1 = "kotlinx.coroutines.scheduler.resolution.ns"
            r2 = 100000(0x186a0, double:4.94066E-319)
            long r0 = Bh.b.h(r1, r2, r4, r6)
            Xj.i.f26489b = r0
            int r0 = Uj.z.f22965a
            r1 = 2
            if (r0 >= r1) goto L28
            r0 = r1
        L28:
            r1 = 8
            java.lang.String r2 = "kotlinx.coroutines.scheduler.core.pool.size"
            int r0 = Bh.b.i(r0, r1, r2)
            Xj.i.f26490c = r0
            java.lang.String r0 = "kotlinx.coroutines.scheduler.max.pool.size"
            r1 = 2097150(0x1ffffe, float:2.938733E-39)
            r2 = 4
            int r0 = Bh.b.i(r1, r2, r0)
            Xj.i.f26491d = r0
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = 1
            java.lang.String r1 = "kotlinx.coroutines.scheduler.keep.alive.sec"
            r2 = 60
            long r1 = Bh.b.h(r1, r2, r4, r6)
            long r0 = r0.toNanos(r1)
            Xj.i.f26492e = r0
            Xj.e r0 = Xj.e.f26483b
            Xj.i.f26493f = r0
            return
    }
}
