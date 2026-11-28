package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final void a(androidx.work.impl.WorkDatabase r5, androidx.work.a r6, N5.C r7) {
            java.lang.String r0 = "workDatabase"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "continuation"
            kotlin.jvm.internal.l.g(r7, r0)
            N5.C[] r7 = new N5.C[]{r7}
            java.util.ArrayList r7 = p042bi.o.v(r7)
            r0 = 0
            r1 = r0
        L19:
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L64
            java.lang.Object r2 = p042bi.s.M(r7)
            N5.C r2 = (N5.C) r2
            java.util.List<? extends M5.E> r2 = r2.f12980e
            java.lang.String r3 = "getWork(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r3 = r2 instanceof java.util.Collection
            if (r3 == 0) goto L3d
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L3d
            r3 = r0
            goto L62
        L3d:
            java.util.Iterator r2 = r2.iterator()
            r3 = r0
        L42:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L62
            java.lang.Object r4 = r2.next()
            M5.E r4 = (M5.E) r4
            U5.z r4 = r4.f12241b
            M5.e r4 = r4.f22178j
            boolean r4 = r4.a()
            if (r4 == 0) goto L42
            int r3 = r3 + 1
            if (r3 < 0) goto L5d
            goto L42
        L5d:
            p042bi.o.y()
            r5 = 0
            throw r5
        L62:
            int r1 = r1 + r3
            goto L19
        L64:
            if (r1 != 0) goto L67
            goto L75
        L67:
            U5.A r5 = r5.g()
            int r5 = r5.B()
            int r7 = r5 + r1
            int r6 = r6.f34059j
            if (r7 > r6) goto L76
        L75:
            return
        L76:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: "
            java.lang.String r2 = ";\nalready enqueued count: "
            java.lang.String r3 = ";\ncurrent enqueue operation count: "
            java.lang.StringBuilder r5 = A.e.d(r0, r6, r2, r5, r3)
            java.lang.String r6 = ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."
            java.lang.String r5 = G8.m.b(r1, r6, r5)
            r7.<init>(r5)
            throw r7
    }

    public static final U5.z b(java.util.List<? extends N5.r> r14, U5.z r15) {
            java.lang.String r1 = "schedulers"
            kotlin.jvm.internal.l.g(r14, r1)
            java.lang.String r1 = "workSpec"
            kotlin.jvm.internal.l.g(r15, r1)
            androidx.work.b r1 = r15.f22173e
            java.lang.String r2 = "androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME"
            boolean r1 = r1.a(r2)
            androidx.work.b r3 = r15.f22173e
            java.lang.String r4 = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME"
            boolean r3 = r3.a(r4)
            androidx.work.b r4 = r15.f22173e
            java.lang.String r5 = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME"
            boolean r4 = r4.a(r5)
            if (r1 != 0) goto L5d
            if (r3 == 0) goto L5d
            if (r4 == 0) goto L5d
            androidx.work.b$a r1 = new androidx.work.b$a
            r1.<init>()
            androidx.work.b r3 = r15.f22173e
            java.lang.String r4 = "data"
            kotlin.jvm.internal.l.g(r3, r4)
            java.util.HashMap r3 = r3.f34063a
            r1.b(r3)
            java.lang.String r3 = r15.f22171c
            java.util.LinkedHashMap r1 = r1.f34064a
            r1.put(r2, r3)
            androidx.work.b r4 = new androidx.work.b
            r4.<init>(r1)
            androidx.work.b.C0407b.c(r4)
            r12 = 0
            r13 = 33554411(0x1ffffeb, float:9.403943E-38)
            r1 = 0
            r2 = 0
            java.lang.String r3 = "androidx.work.multiprocess.RemoteListenableDelegatingWorker"
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0 = r15
            U5.z r0 = U5.z.b(r0, r1, r2, r3, r4, r5, r6, r8, r9, r10, r12, r13)
            return r0
        L5d:
            return r15
    }
}
