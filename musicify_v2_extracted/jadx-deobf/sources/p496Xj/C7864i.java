package p496Xj;

import java.util.concurrent.TimeUnit;
import p039Bh.C0404b;
import p436Uj.C6899z;

/* JADX INFO: renamed from: Xj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7864i {

    /* JADX INFO: renamed from: a */
    public static final String f26842a;

    /* JADX INFO: renamed from: b */
    public static final long f26843b;

    /* JADX INFO: renamed from: c */
    public static final int f26844c;

    /* JADX INFO: renamed from: d */
    public static final int f26845d;

    /* JADX INFO: renamed from: e */
    public static final long f26846e;

    /* JADX INFO: renamed from: f */
    public static final C7860e f26847f;

    static {
        String property;
        int i10 = C6899z.f23257a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f26842a = property;
        f26843b = C0404b.m727h("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i11 = C6899z.f23257a;
        if (i11 < 2) {
            i11 = 2;
        }
        f26844c = C0404b.m728i(i11, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f26845d = C0404b.m728i(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f26846e = TimeUnit.SECONDS.toNanos(C0404b.m727h("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f26847f = C7860e.f26837b;
    }
}
