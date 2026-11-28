package p296o6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.paging.PagedListEpoxyController.c f66861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.airbnb.epoxy.paging.PagedListEpoxyController.d f66862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Handler f66863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList<com.airbnb.epoxy.AbstractC3245w<?>> f66864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Integer f66865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @android.annotation.SuppressLint({"RestrictedApi"})
    public final p296o6.c f66867g;

    public e(com.airbnb.epoxy.paging.PagedListEpoxyController.c r3, com.airbnb.epoxy.paging.PagedListEpoxyController.d r4, androidx.recyclerview.widget.m.e r5, android.os.Handler r6) {
            r2 = this;
            r2.<init>()
            r2.f66861a = r3
            r2.f66862b = r4
            r2.f66863c = r6
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.f66864d = r3
            o6.d r3 = new o6.d
            r3.<init>(r2)
            o6.a r4 = new o6.a
            r4.<init>(r2)
            java.lang.Object r0 = androidx.recyclerview.widget.C2959c.a.f33386a
            monitor-enter(r0)
            java.util.concurrent.ExecutorService r1 = androidx.recyclerview.widget.C2959c.a.f33387b     // Catch: java.lang.Throwable -> L29
            if (r1 != 0) goto L2b
            r1 = 2
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newFixedThreadPool(r1)     // Catch: java.lang.Throwable -> L29
            androidx.recyclerview.widget.C2959c.a.f33387b = r1     // Catch: java.lang.Throwable -> L29
            goto L2b
        L29:
            r2 = move-exception
            goto L61
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.ExecutorService r0 = androidx.recyclerview.widget.C2959c.a.f33387b
            androidx.recyclerview.widget.c r1 = new androidx.recyclerview.widget.c
            r1.<init>(r4, r0, r5)
            o6.c r4 = new o6.c
            r4.<init>(r3, r1)
            android.os.Handler r3 = com.airbnb.epoxy.r.defaultModelBuildingHandler
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5e
            java.lang.Class<androidx.paging.a> r3 = androidx.paging.C2928a.class
            java.lang.String r5 = "mMainThreadExecutor"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r5)     // Catch: java.lang.Throwable -> L55
            r5 = 1
            r3.setAccessible(r5)     // Catch: java.lang.Throwable -> L55
            o6.b r5 = new o6.b     // Catch: java.lang.Throwable -> L55
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L55
            r3.set(r4, r5)     // Catch: java.lang.Throwable -> L55
            goto L5e
        L55:
            r2 = move-exception
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Failed to hijack update handler in AsyncPagedListDiffer.You can only build models on the main thread"
            r3.<init>(r4, r2)
            throw r3
        L5e:
            r2.f66867g = r4
            return
        L61:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
            throw r2
    }

    public static final void a(p296o6.e r1) {
            boolean r0 = r1.f66866f
            if (r0 != 0) goto L1d
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r1 = r1.f66863c
            android.os.Looper r1 = r1.getLooper()
            boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
            if (r1 == 0) goto L15
            goto L1d
        L15:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The notify executor for your PagedList must use the same thread as the model building handler set in PagedListEpoxyController.modelBuildingHandler"
            r1.<init>(r0)
            throw r1
        L1d:
            return
    }
}
