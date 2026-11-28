package androidx.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private android.content.Context mAppContext;
    private final java.util.concurrent.atomic.AtomicInteger mStopReason;
    private boolean mUsed;
    private androidx.work.WorkerParameters mWorkerParams;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0408a extends androidx.work.c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.b f34065a;

            public C0408a() {
                    r1 = this;
                    androidx.work.b r0 = androidx.work.b.f34062b
                    r1.<init>()
                    r1.f34065a = r0
                    return
            }

            public final boolean equals(java.lang.Object r3) {
                    r2 = this;
                    if (r2 != r3) goto L4
                    r2 = 1
                    return r2
                L4:
                    if (r3 == 0) goto L1a
                    java.lang.Class r0 = r3.getClass()
                    java.lang.Class<androidx.work.c$a$a> r1 = androidx.work.c.a.C0408a.class
                    if (r1 == r0) goto Lf
                    goto L1a
                Lf:
                    androidx.work.c$a$a r3 = (androidx.work.c.a.C0408a) r3
                    androidx.work.b r2 = r2.f34065a
                    androidx.work.b r3 = r3.f34065a
                    boolean r2 = r2.equals(r3)
                    return r2
                L1a:
                    r2 = 0
                    return r2
            }

            public final int hashCode() {
                    r1 = this;
                    java.lang.Class<androidx.work.c$a$a> r0 = androidx.work.c.a.C0408a.class
                    java.lang.String r0 = r0.getName()
                    int r0 = r0.hashCode()
                    int r0 = r0 * 31
                    androidx.work.b r1 = r1.f34065a
                    int r1 = r1.hashCode()
                    int r1 = r1 + r0
                    return r1
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Failure {mOutputData="
                    r0.<init>(r1)
                    androidx.work.b r2 = r2.f34065a
                    r0.append(r2)
                    r2 = 125(0x7d, float:1.75E-43)
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends androidx.work.c.a {
            public b() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    if (r2 == 0) goto Lf
                    java.lang.Class r1 = r2.getClass()
                    java.lang.Class<androidx.work.c$a$b> r2 = androidx.work.c.a.b.class
                    if (r2 != r1) goto Lf
                    return r0
                Lf:
                    r1 = 0
                    return r1
            }

            public final int hashCode() {
                    r0 = this;
                    java.lang.Class<androidx.work.c$a$b> r0 = androidx.work.c.a.b.class
                    java.lang.String r0 = r0.getName()
                    int r0 = r0.hashCode()
                    return r0
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Retry"
                    return r0
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0409c extends androidx.work.c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final androidx.work.b f34066a;

            public C0409c() {
                    r1 = this;
                    androidx.work.b r0 = androidx.work.b.f34062b
                    r1.<init>(r0)
                    return
            }

            public C0409c(androidx.work.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f34066a = r1
                    return
            }

            public final boolean equals(java.lang.Object r3) {
                    r2 = this;
                    if (r2 != r3) goto L4
                    r2 = 1
                    return r2
                L4:
                    if (r3 == 0) goto L1a
                    java.lang.Class r0 = r3.getClass()
                    java.lang.Class<androidx.work.c$a$c> r1 = androidx.work.c.a.C0409c.class
                    if (r1 == r0) goto Lf
                    goto L1a
                Lf:
                    androidx.work.c$a$c r3 = (androidx.work.c.a.C0409c) r3
                    androidx.work.b r2 = r2.f34066a
                    androidx.work.b r3 = r3.f34066a
                    boolean r2 = r2.equals(r3)
                    return r2
                L1a:
                    r2 = 0
                    return r2
            }

            public final int hashCode() {
                    r1 = this;
                    java.lang.Class<androidx.work.c$a$c> r0 = androidx.work.c.a.C0409c.class
                    java.lang.String r0 = r0.getName()
                    int r0 = r0.hashCode()
                    int r0 = r0 * 31
                    androidx.work.b r1 = r1.f34066a
                    int r1 = r1.hashCode()
                    int r1 = r1 + r0
                    return r1
            }

            public final java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Success {mOutputData="
                    r0.<init>(r1)
                    androidx.work.b r2 = r2.f34066a
                    r0.append(r2)
                    r2 = 125(0x7d, float:1.75E-43)
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public c(android.content.Context r3, androidx.work.WorkerParameters r4) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = -256(0xffffffffffffff00, float:NaN)
            r0.<init>(r1)
            r2.mStopReason = r0
            if (r3 == 0) goto L1d
            if (r4 == 0) goto L15
            r2.mAppContext = r3
            r2.mWorkerParams = r4
            return
        L15:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "WorkerParameters is null"
            r2.<init>(r3)
            throw r2
        L1d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Application Context is null"
            r2.<init>(r3)
            throw r2
    }

    public static /* synthetic */ java.lang.Object d(T1.c.a r0) {
            java.lang.Object r0 = lambda$getForegroundInfoAsync$0(r0)
            return r0
    }

    private static /* synthetic */ java.lang.Object lambda$getForegroundInfoAsync$0(T1.c.a r2) throws java.lang.Exception {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"
            r0.<init>(r1)
            r2.c(r0)
            java.lang.String r2 = "default failing getForegroundInfoAsync"
            return r2
    }

    public final android.content.Context getApplicationContext() {
            r0 = this;
            android.content.Context r0 = r0.mAppContext
            return r0
    }

    public java.util.concurrent.Executor getBackgroundExecutor() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            java.util.concurrent.ExecutorService r0 = r0.f34041f
            return r0
    }

    public Zf.q<M5.k> getForegroundInfoAsync() {
            r0 = this;
            J3.x r0 = new J3.x
            r0.<init>()
            T1.c$d r0 = T1.c.a(r0)
            return r0
    }

    public final java.util.UUID getId() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            java.util.UUID r0 = r0.f34036a
            return r0
    }

    public final androidx.work.b getInputData() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            androidx.work.b r0 = r0.f34037b
            return r0
    }

    public final android.net.Network getNetwork() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            androidx.work.WorkerParameters$a r0 = r0.f34039d
            android.net.Network r0 = r0.f34049c
            return r0
    }

    public final int getRunAttemptCount() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            int r0 = r0.f34040e
            return r0
    }

    public final int getStopReason() {
            r0 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r0.mStopReason
            int r0 = r0.get()
            return r0
    }

    public final java.util.Set<java.lang.String> getTags() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            java.util.HashSet r0 = r0.f34038c
            return r0
    }

    public V5.b getTaskExecutor() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            V5.c r0 = r0.f34043h
            return r0
    }

    public final java.util.List<java.lang.String> getTriggeredContentAuthorities() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            androidx.work.WorkerParameters$a r0 = r0.f34039d
            java.util.List<java.lang.String> r0 = r0.f34047a
            return r0
    }

    public final java.util.List<android.net.Uri> getTriggeredContentUris() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            androidx.work.WorkerParameters$a r0 = r0.f34039d
            java.util.List<android.net.Uri> r0 = r0.f34048b
            return r0
    }

    public M5.F getWorkerFactory() {
            r0 = this;
            androidx.work.WorkerParameters r0 = r0.mWorkerParams
            M5.g r0 = r0.f34044i
            return r0
    }

    public final boolean isStopped() {
            r1 = this;
            java.util.concurrent.atomic.AtomicInteger r1 = r1.mStopReason
            int r1 = r1.get()
            r0 = -256(0xffffffffffffff00, float:NaN)
            if (r1 == r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public final boolean isUsed() {
            r0 = this;
            boolean r0 = r0.mUsed
            return r0
    }

    public void onStopped() {
            r0 = this;
            return
    }

    public final Zf.q<java.lang.Void> setForegroundAsync(M5.k r3) {
            r2 = this;
            androidx.work.WorkerParameters r0 = r2.mWorkerParams
            androidx.work.impl.utils.u r0 = r0.f34046k
            android.content.Context r1 = r2.getApplicationContext()
            java.util.UUID r2 = r2.getId()
            T1.c$d r2 = r0.a(r1, r2, r3)
            return r2
    }

    public Zf.q<java.lang.Void> setProgressAsync(androidx.work.b r5) {
            r4 = this;
            androidx.work.WorkerParameters r0 = r4.mWorkerParams
            androidx.work.impl.utils.w r0 = r0.f34045j
            r4.getApplicationContext()
            java.util.UUID r4 = r4.getId()
            V5.c r1 = r0.f34136b
            androidx.work.impl.utils.v r2 = new androidx.work.impl.utils.v
            r3 = 0
            r2.<init>(r0, r4, r5, r3)
            java.lang.String r4 = "updateProgress"
            androidx.work.impl.utils.m r5 = r1.f23499a
            T1.c$d r4 = M5.q.a(r5, r4, r2)
            return r4
    }

    public final void setUsed() {
            r1 = this;
            r0 = 1
            r1.mUsed = r0
            return
    }

    public abstract Zf.q<androidx.work.c.a> startWork();

    public final void stop(int r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r2.mStopReason
            r1 = -256(0xffffffffffffff00, float:NaN)
            boolean r3 = r0.compareAndSet(r1, r3)
            if (r3 == 0) goto Ld
            r2.onStopped()
        Ld:
            return
    }
}
